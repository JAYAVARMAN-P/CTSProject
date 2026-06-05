package TestRunner;

import io.cucumber.java.es.Cuando;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "C://Users//2479306//Downloads//BDDCucumber//Feature//LogoOrangeHRM.feature",
        glue = "StepDefinitions"

)
public class TestRunner {

}
