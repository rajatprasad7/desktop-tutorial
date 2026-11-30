package Testcase;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

/**
 * SecurityTest runs basic, safe security checks on the target website.
 * It checks HTTPS usage, HTTP security headers, form safety, cookie flags,
 * and mixed content (insecure HTTP scripts or stylesheets on an HTTPS page).
 */
public class SecurityTest extends Baseclass {

	/**
	 * What it does: Checks that the site uses HTTPS and redirects plain HTTP to HTTPS.
	 * How it works:
	 * 1. Verifies the configured URL starts with "https://".
	 * 2. Sends a request to the "http://" version without auto-following redirects.
	 * 3. Confirms the server responds with a 3xx redirect pointing to "https://".
	 */
	@Test(priority = 1)
	public void verifyHttpsAndRedirect() {
		// Step 1: Make sure the configured test URL uses encrypted HTTPS.
		Assert.assertTrue(url.startsWith("https://"),
				"Configured URL should use HTTPS, but was: " + url);

		// Step 2: Build the plain HTTP version of the URL and send a GET request
		// with redirects turned off so we can inspect the redirect response directly.
		String httpUrl = url.replaceFirst("^https://", "http://");
		Response response = RestAssured.given()
				.redirects().follow(false)
				.get(httpUrl);

		int status = response.getStatusCode();
		String location = response.getHeader("Location");

		// Step 3: Verify the server tells browsers to switch to HTTPS (301/302/307/308).
		Assert.assertTrue(status >= 300 && status < 400,
				"HTTP URL should redirect to HTTPS, but returned status: " + status);
		Assert.assertNotNull(location, "Redirect response should include a Location header.");
		Assert.assertTrue(location.startsWith("https://"),
				"Redirect Location should point to HTTPS, but was: " + location);
	}

	/**
	 * What it does: Checks HTTP security headers returned by the server.
	 * How it works:
	 * 1. Sends an HTTPS GET request with RestAssured and checks for status 200.
	 * 2. Verifies X-Content-Type-Options is "nosniff" (prevents MIME-type guessing).
	 * 3. Verifies the Server header does not leak an exact software version number.
	 * 4. Logs optional hardening headers (HSTS, X-Frame-Options, CSP) for visibility.
	 */
	@Test(priority = 2)
	public void verifySecurityHeaders() {
		// Fetch the homepage over HTTPS using RestAssured.
		Response response = RestAssured.get(url);
		Assert.assertEquals(response.getStatusCode(), 200,
				"Expected HTTP 200 OK from " + url);

		// Check X-Content-Type-Options so browsers do not guess file types (MIME sniffing).
		String contentTypeOptions = response.getHeader("X-Content-Type-Options");
		Assert.assertEquals(contentTypeOptions, "nosniff",
				"X-Content-Type-Options header should be 'nosniff'.");

		// Check Server header does not expose version digits like "nginx/1.18.0".
		String serverHeader = response.getHeader("Server");
		if (serverHeader != null) {
			Assert.assertFalse(serverHeader.matches(".*\\d+\\.\\d+.*"),
					"Server header should not expose exact version numbers: " + serverHeader);
		}

		// Print extra recommended security headers so they appear in test logs.
		String hsts = response.getHeader("Strict-Transport-Security");
		String xFrame = response.getHeader("X-Frame-Options");
		String csp = response.getHeader("Content-Security-Policy");
		System.out.println("[Security Header Check] Strict-Transport-Security: " + hsts);
		System.out.println("[Security Header Check] X-Frame-Options: " + xFrame);
		System.out.println("[Security Header Check] Content-Security-Policy: " + csp);
	}

	/**
	 * What it does: Verifies the browser stays on HTTPS and forms do not submit over HTTP.
	 * How it works:
	 * 1. Opens the configured URL in the Selenium browser.
	 * 2. Confirms the browser's active URL still starts with "https://".
	 * 3. Scans all <form> elements to make sure none send data to an "http://" action URL.
	 * 4. Checks any password fields exist only on an HTTPS page.
	 */
	@Test(priority = 3)
	public void verifyBrowserHttpsAndSafeForms() {
		// Load the page in the browser and verify it stays encrypted on HTTPS.
		driver.get(url);
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.startsWith("https://"),
				"Browser page should stay on HTTPS, but was: " + currentUrl);

		// Inspect every <form> on the page to ensure none submit data over plain HTTP.
		List<WebElement> forms = driver.findElements(By.tagName("form"));
		for (WebElement form : forms) {
			String action = form.getAttribute("action");
			if (action != null && !action.isBlank()) {
				Assert.assertFalse(action.toLowerCase().startsWith("http://"),
						"Form submits over insecure HTTP: " + action);
			}
		}

		// Ensure any password input field is only shown on an HTTPS page.
		List<WebElement> passwordFields = driver.findElements(By.cssSelector("input[type='password']"));
		if (!passwordFields.isEmpty()) {
			Assert.assertTrue(currentUrl.startsWith("https://"),
					"Password input found on non-HTTPS page: " + currentUrl);
		}
	}

	/**
	 * What it does: Checks browser cookies for Secure and HttpOnly protection flags.
	 * How it works:
	 * 1. Loads the site in Selenium and reads all cookies stored by the browser.
	 * 2. Logs each cookie's Secure and HttpOnly status.
	 * 3. Fails if any session/auth cookie (by name) is missing Secure or HttpOnly.
	 */
	@Test(priority = 4)
	public void verifyCookieSecurityFlags() {
		driver.get(url);
		Set<Cookie> cookies = driver.manage().getCookies();

		for (Cookie cookie : cookies) {
			String name = cookie.getName();
			boolean isSecure = cookie.isSecure();
			boolean isHttpOnly = cookie.isHttpOnly();

			System.out.println("[Cookie Check] " + name
					+ " | Secure=" + isSecure
					+ " | HttpOnly=" + isHttpOnly);

			// If a cookie name looks like a login/session token, require both flags.
			String lower = name.toLowerCase();
			if (lower.contains("session") || lower.contains("token")
					|| lower.contains("auth") || lower.contains("sid")) {
				Assert.assertTrue(isSecure,
						"Sensitive cookie '" + name + "' should have the Secure flag.");
				Assert.assertTrue(isHttpOnly,
						"Sensitive cookie '" + name + "' should have the HttpOnly flag.");
			}
		}
	}

	/**
	 * What it does: Checks for mixed content (insecure HTTP scripts or CSS on HTTPS).
	 * How it works:
	 * 1. Loads the site in Selenium over HTTPS.
	 * 2. Checks every <script src="..."> and <link rel="stylesheet" href="..."> tag.
	 * 3. Confirms none of them load resources using "http://".
	 */
	@Test(priority = 5)
	public void verifyNoMixedContentResources() {
		driver.get(url);

		// Check all external JavaScript files loaded on the page.
		List<WebElement> scripts = driver.findElements(By.cssSelector("script[src]"));
		for (WebElement script : scripts) {
			String src = script.getAttribute("src");
			if (src != null) {
				Assert.assertFalse(src.toLowerCase().startsWith("http://"),
						"Insecure HTTP script (mixed content) detected: " + src);
			}
		}

		// Check all external CSS stylesheets loaded on the page.
		List<WebElement> stylesheets = driver.findElements(By.cssSelector("link[rel='stylesheet'][href]"));
		for (WebElement link : stylesheets) {
			String href = link.getAttribute("href");
			if (href != null) {
				Assert.assertFalse(href.toLowerCase().startsWith("http://"),
						"Insecure HTTP stylesheet (mixed content) detected: " + href);
			}
		}
	}
}
