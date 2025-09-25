	package scripts;
	
	import java.time.Duration;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	
	public class POM {
	
		WebDriver driver;
		WebDriverWait wait;
		
		public POM(WebDriver driver) {
			this.driver = driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		}
	
		// Login Page Locators
		By myAccountButton = By.xpath("//*[@title='My Account']");
		By registerButton = By.xpath("//*[text()='Register']");
		By loginButton = By.xpath("//*[text()='Login']");
		By emailField = By.id("input-email");
		By passwordField = By.id("input-password");
		By loginBtn = By.xpath("//*[@value='Login']");
		
		//Homepage Page Locators
		By searchBoxField = By.xpath("//div[@id='search']/input");
		By searchButton = By.xpath("//button[@class=\"btn btn-default btn-lg\"]");
		By accountInfoButton = By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']/descendant::a[text()='My Account']");
		By orderHistoryButton = By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']/descendant::a[text()='Order History']");
		By logoutButton = By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']/descendant::a[text()='Logout']");
		By wishlistButton = By.xpath("//*[starts-with(text(), 'Wish')]/parent::a[@id='wishlist-total']");
		By shoppingCartButton = By.xpath("//*[text()='Shopping Cart']");
		By checkoutButton = By.xpath("//span[text()='Checkout']");
		By cartButton = By.xpath("//*[@id='cart-total']");
		By removeButton = By.xpath("//button[@title='Remove']");
		By homeIcon = By.xpath("//*[text()='Qafox.com']");
		
		//Search Page Locators
		By productImageButton = By.xpath("//div//img[@title='HP LP3065']");
		By productQuantityButton = By.id("input-quantity");
		By productAddToCartButton = By.xpath("//*[text()='Add to Cart']");
		
		//Checkout Page Locators
		
		By firstNameField = By.id("input-payment-firstname");
		By lastNameField = By.id("input-payment-lastname");
		By addressField = By.id("input-payment-address-1");
		By cityField = By.id("input-payment-city");
		By postalCodeField = By.id("input-payment-postcode");
		By countryField = By.id("input-payment-country");
		By stateField = By.id("input-payment-zone");
		By continueButtton = By.id("button-payment-address");
		By detailsConfirmButton = By.id("button-shipping-address");
		By deliveryMethodButton = By.id("button-shipping-method");
		By termsCheckBox = By.xpath("//*[@type='checkbox']");
		By paymentConfirmButton = By.id("button-payment-method");
		By confirmOrder = By.id("button-confirm");
		
		
		
		public void login(String username, String password) {
			driver.findElement(myAccountButton).click();
			driver.findElement(loginButton).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(username);
			driver.findElement(passwordField).sendKeys(password);
			driver.findElement(loginBtn).click();
			home();
		}
		
		public void searchProductAndAddToCart(String product, String quantity) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(searchBoxField)).clear();
			driver.findElement(searchBoxField).sendKeys(product);
			driver.findElement(searchButton).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(productImageButton)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(productQuantityButton)).clear();
			driver.findElement(productQuantityButton).sendKeys(quantity);
			driver.findElement(productAddToCartButton).click();
		}
		
		public void checkout() {
			wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButton)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(continueButtton)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(detailsConfirmButton)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryMethodButton)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(termsCheckBox)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(paymentConfirmButton)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(confirmOrder)).click();
		}
		
		public void logout() {
			home();
			driver.findElement(myAccountButton).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).click();
		}
		
		public void home() {
			wait.until(ExpectedConditions.visibilityOfElementLocated(homeIcon)).click();
		}
	
		
	}
