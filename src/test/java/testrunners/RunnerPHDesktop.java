package testrunners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {
//                "Features/PH/Article.feature",
                "Features/PH/About Us.feature",
                "Features/PH/Privacy.feature",
                "Features/PH/Home Page Regression Test.feature",
//                "Features/PH/White Label Form Test.feature"
                "Features/PH/CC Regression Test.feature",
                "Features/PH/CI Regression Test.feature",
                "Features/PH/CI Product Page.feature",
                "Features/PH/PL Regression Test.feature"

        },
        glue = {"stepdefinitions.base", "stepdefinitions.ph"},
        plugin = {"org.jetbrains.plugins.cucumber.java.run.CucumberJvm3SMFormatter",
                "pretty",
                "summary",
                "html:target/cucumber-reports",
                "json:target/cucumber-reports/cucumber.json"},
        snippets = CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this and not @mobile",
        dryRun = false /* set to true if want to test unimplemented steps*/
)
public class RunnerPHDesktop {
}
