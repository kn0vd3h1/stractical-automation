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
        features = {"Features/PHTest.feature"},
        glue = {"stepdefinitions.base", "stepdefinitions.ph"},
        plugin = {"com.qmetry.qaf.automation.cucumber.QAFCucumberPlugin",
                "pretty",
                "summary",
                "html:target/cucumber-reports",
                "json:target/cucumber-reports/cucumber.json"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        tags = "not @ignore-this and @run-this",
        dryRun = false /* set to true if want to test unimplemented steps*/
)
public class RunnerExternal extends AbstractTestNGCucumberTests {

    // Menjalankan skenario secara paralel (sesuai dengan konfigurasi surefire Anda)
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
