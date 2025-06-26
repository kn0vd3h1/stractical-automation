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
        features = "Features",
        glue = {"stepdefinitions"}
)
public class Runner extends AbstractTestNGCucumberTests {

    // Menjalankan skenario secara paralel
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
