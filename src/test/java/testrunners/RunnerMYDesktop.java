package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        // PERBAIKAN: Mengarahkan ke direktori, bukan file tunggal, dengan path standar Maven
        features = {"Features/MY/Bariatric Page.feature"},
        glue = {"stepdefinitions/my", "stepdefinitions/base"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-report-desktop.html",
                "json:target/cucumber-reports/cucumber-report-desktop.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        tags = "not @wip and not @ignore"
)
public class RunnerMYDesktop extends AbstractTestNGCucumberTests {
        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
                return super.scenarios();
        }
}
