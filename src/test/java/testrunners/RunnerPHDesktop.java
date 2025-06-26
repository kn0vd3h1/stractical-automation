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
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this and not @mobile",
        dryRun = false /* set to true if want to test unimplemented steps*/
)
public class RunnerPHDesktop extends AbstractTestNGCucumberTests {

        // Menjalankan skenario secara paralel (sesuai dengan konfigurasi surefire Anda)
        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
                return super.scenarios();
        }
}
