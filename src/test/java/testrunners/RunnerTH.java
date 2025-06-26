package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

// =================================================================
// PERUBAHAN UTAMA:
// 1. Hapus semua import dari io.cucumber.junit dan org.junit.runner.RunWith
// 2. Kelas ini sekarang "extends AbstractTestNGCucumberTests"
// 3. Tambahkan anotasi @DataProvider untuk menjalankan skenario secara paralel
// =================================================================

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
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this",
        dryRun = false /* set to true if want to test unimplemented steps*/
)
public class RunnerTH extends AbstractTestNGCucumberTests {

        // Menjalankan skenario secara paralel (sesuai dengan konfigurasi surefire Anda)
        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
                return super.scenarios();
        }
}
