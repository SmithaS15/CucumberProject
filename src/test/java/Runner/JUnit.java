package Runner;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        dryRun= false,
        strict = true,
        monochrome=true,
        features = {"src/test/resources"},
        //glue={"cucumber_learning"}, //Update step defination folder
        glue={"ZZ"},
        plugin={"pretty","html:target/site/cucumber-html","json:target/cucumber1.json"},
        // tags={"@LookingForAnMMGOnline"} // Update tag as per feature file
        tags={"@ProductStyleSize"}
)
public class JUnit
{

}
