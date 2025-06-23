package testrunners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.junit.runner.RunWith;
import org.testng.annotations.DataProvider;

import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {
//                "Features/MY/CTOS.feature",
                "Features/MY/Bariatric Page.feature",
//                "Features/MY/PL Regression Test.feature",
//                "Features/MY/CC Regression Test.feature",
//                "Features/MY/Gift Options.feature",
//                "Features/MY/PL Product Page.feature",
//                "Features/MY/CI Regression Test.feature",
//                "Features/MY/TI Regression Test.feature",
//                "Features/MY/MC-68-Jid.feature",
//                "Features/MY/Homepage Regression Test.feature",
//                "Features/MY/CC Income Validation.feature",
//                "Features/MY/PL Income Validation.feature",
//                "Features/MY/CC Pop-Up Application Notes Validation.feature",
//                "Features/MY/PL Pop-Up Application Notes Validation.feature"
        },
        glue = {"stepdefinitions.base", "stepdefinitions.my"},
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
public class RunnerMY {
}
