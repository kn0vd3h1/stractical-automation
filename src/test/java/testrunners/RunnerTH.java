package testrunners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {
                "Features/TH/CI Regression Test.feature",
                "Features/TH/CC Regression Test.feature",
                "Features/TH/PL Regression Test.feature",
                "Features/TH/CC Product Page.feature",
                "Features/TH/Homepage Regression Test.feature",
                "Features/TH/CI Form Validation.feature"
        },
        glue = {"stepdefinitions.base", "stepdefinitions.th"},
        plugin = {"org.jetbrains.plugins.cucumber.java.run.CucumberJvm3SMFormatter",
                "pretty",
                "summary",
                "html:target/cucumber-reports",
                "json:target/cucumber-reports/cucumber.json"},
        snippets = CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this",
        dryRun = false /* set to true if want to test unimplemented steps*/
)
public class RunnerTH {
}
