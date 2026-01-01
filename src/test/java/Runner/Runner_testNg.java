package Runner;

import cucumber.api.CucumberOptions;
import cucumber.api.testng.AbstractTestNGCucumberTests;
@CucumberOptions(
        dryRun= false,
        strict = true,
        monochrome=true,
        features = {"src/test/resources"},
        // glue={"cucumber_learning"}, //Update step defination folder
        glue={"ZZ"},
        plugin={"pretty","html:target/site/cucumber-html","json:target/cucumber1.json","html:target/cucumber-html-report"},
        //tags={"@LookingForAnMMGOnline"} // Update tag from feature
        tags={"@ProductStyleSize"}
)

public class Runner_testNg extends AbstractTestNGCucumberTests
{
}
