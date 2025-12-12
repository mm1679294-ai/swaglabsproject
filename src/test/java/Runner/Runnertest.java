package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Features",
        glue = {"Stepsdeffination", "Hooks"},
        plugin = {"pretty"}

)
public class Runnertest extends AbstractTestNGCucumberTests {
}
