package stepDefinitions;

import base.BaseClass;
import pages.FlipkartPage;
import utilities.ExcelWriter;
import io.cucumber.java.en.*;

public class FlipkartSteps extends BaseClass {
    FlipkartPage flipkart;
    String name, price, specs;
 

    @Given("I launch the Flipkart website")
    public void i_launch_flipkart() throws Exception {
        launchBrowser();
        flipkart = new FlipkartPage(driver);
    }

    @When("I search for {string}")
    public void i_search_for_mobile(String mobile) {
        flipkart.searchMobile(mobile);
    }

    @Then("I capture the first mobile details")
    public void i_capture_details() {
        name = flipkart.getMobileName();
        price = flipkart.getMobilePrice();
        specs = flipkart.getMobileSpecs();
    }

    @Then("I store them in Excel")
    public void i_store_excel() throws Exception {
        ExcelWriter writer = new ExcelWriter();
        writer.writeData(name, price, specs);
    }

    @Then("I print them in console table format")
    public void i_print_console() {
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-25s | %-10s | %-50s%n", "Mobile Name", "Price", "Specifications");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-25s | %-10s | %-50s%n", name, price, specs);
        System.out.println("------------------------------------------------------------");
        driver.quit();
    }
}
