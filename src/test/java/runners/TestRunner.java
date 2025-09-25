package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",               // Feature file path
    glue = {"stepDefinitions", "features"},                    // Step definition & hooks path
    plugin = {
        "pretty",                                           // Console output
        "html:target/cucumber-html-report.html",           // HTML Report
        "json:target/cucumber-report.json"                 // JSON Report
    },
    monochrome = true,                                      // Readable console output
    dryRun = false,                                         // Change to true to check for missing steps
                                     // Fail execution for undefined/pending steps
    tags = "@first"                                         // Run scenarios with @first tag
)
public class TestRunner {
}