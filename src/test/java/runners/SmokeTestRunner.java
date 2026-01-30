package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "support"},
        tags = "@SmokeTest",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/smoke-test.html",
                "json:target/cucumber-reports/smoke-test.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Allure plugin
        },
        monochrome = true
)
public class SmokeTestRunner {
}


