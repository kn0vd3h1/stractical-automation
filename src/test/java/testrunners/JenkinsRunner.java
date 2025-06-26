package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

// =================================================================
// PERUBAHAN UTAMA:
// 1. Hapus semua import yang tidak perlu dan salah (dari JUnit)
// 2. Kelas ini sudah "extends AbstractTestNGCucumberTests"
// 3. Tambahkan anotasi @DataProvider untuk menjalankan skenario secara paralel
// =================================================================

@CucumberOptions(
        features = {"Features/PH/"},
        glue = {"stepdefinitions.base", "stepdefinitions.ph"},
        plugin = {"org.jetbrains.plugins.cucumber.java.run.CucumberJvm3SMFormatter",
                "json:target/cucumber-reports/cucumber.json"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this"
)
public class JenkinsRunner extends AbstractTestNGCucumberTests {

    // Menjalankan skenario secara paralel
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
