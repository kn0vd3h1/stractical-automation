package testrunners;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.junit.runner.RunWith;

import static io.cucumber.testng.CucumberOptions.SnippetType.CAMELCASE;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"Features/PH/"},
        glue = {"stepdefinitions.base", "stepdefinitions.ph"},
        plugin = {"org.jetbrains.plugins.cucumber.java.run.CucumberJvm3SMFormatter",
                "json:target/cucumber-reports/cucumber.json"},
        snippets = CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this"
)
public class JenkinsRunner extends AbstractTestNGCucumberTests {
}
