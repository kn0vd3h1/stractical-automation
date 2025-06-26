package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

// =================================================================
// PERUBAHAN UTAMA:
// 1. Hapus semua import yang tidak perlu dan salah (dari JUnit)
// 2. Aktifkan kembali @DataProvider untuk menjalankan skenario secara paralel
// =================================================================

@CucumberOptions(
        features = {"Features/PH/About Us.feature"},
        glue = {"stepdefinitions.base", "stepdefinitions.ph"},
        plugin = {"org.jetbrains.plugins.cucumber.java.run.CucumberJvm3SMFormatter",
                "json:target/cucumber-reports/cucumber.json"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this"
)
public class ParallelRunner extends AbstractTestNGCucumberTests {

    // Mengaktifkan kembali DataProvider agar tes bisa berjalan secara paralel
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
