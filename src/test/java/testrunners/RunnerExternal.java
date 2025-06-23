package testrunners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"Features/PHTest.feature"},
        glue = {"stepdefinitions.base", "stepdefinitions.ph"},
        plugin = {"com.qmetry.qaf.automation.cucumber.QAFCucumberPlugin",
                "pretty",
                "summary",
                "html:target/cucumber-reports",
                "json:target/cucumber-reports/cucumber.json"},
        snippets = CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this and @run-this",
        dryRun = false /* set to true if want to test unimplemented steps*/
)
public class RunnerExternal {
}
