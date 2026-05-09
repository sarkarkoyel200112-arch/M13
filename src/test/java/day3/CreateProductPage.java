package day3;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateProductPage {

    WebDriver driver;

    @FindBy(name = "productName")
    private WebElement productNameTF;

    @FindBy(name = "price")
    private WebElement priceTF;

    @FindBy(name = "quantity")
    private WebElement quantityTF;

    @FindBy(name = "productCategory")
    private WebElement categoryDD;

    @FindBy(name = "vendorId")
    private WebElement vendorDD;

    @FindBy(xpath = "//button[text()='Add']")
    private WebElement addBtn;

    public CreateProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void createProduct(String productName, String price, String quantity, String category, String vendor) throws InterruptedException {

        productNameTF.sendKeys(productName);

        priceTF.clear();
        priceTF.sendKeys(price);

        quantityTF.clear();
        quantityTF.sendKeys(quantity);

        // =========================
        // SELECT CATEGORY
        // =========================
        Select sel = new Select(categoryDD);
        List<WebElement> categoryOptions = sel.getOptions();

        System.out.println("------ CATEGORY OPTIONS ------");
        boolean categoryFound = false;

        for (WebElement option : categoryOptions) {
            String actualCategory = option.getText().trim();
            System.out.println(actualCategory);

            if (actualCategory.equalsIgnoreCase(category.trim())) {
                option.click();
                categoryFound = true;
                break;
            }
        }

        if (!categoryFound) {
            throw new RuntimeException("Category NOT FOUND in dropdown: " + category);
        }

        // =========================
        // WAIT FOR VENDOR OPTIONS TO LOAD
        // =========================
        Thread.sleep(3000); // wait for vendor dropdown to refresh

        // =========================
        // SELECT VENDOR
        // =========================
        Select sel1 = new Select(vendorDD);
        List<WebElement> vendorOptions = sel1.getOptions();

        System.out.println("------ VENDOR OPTIONS ------");
        boolean vendorFound = false;

        for (WebElement option : vendorOptions) {
            String actualVendor = option.getText().trim();
            System.out.println(actualVendor);

            if (actualVendor.equalsIgnoreCase(vendor.trim())) {
                option.click();
                vendorFound = true;
                break;
            }
        }

        if (!vendorFound) {
            throw new RuntimeException("Vendor NOT FOUND in dropdown: " + vendor);
        }

        addBtn.click();
    }
}