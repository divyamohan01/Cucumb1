import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features={".//Features/lo.feature"}, glue="stepDefinition")

/*cucumber options:
 * features - specify path of the feaature file
 * glue - name of the stepdefinition
 * plugin- generate reports
 * dryRun - checking the mapping between scenario and step defnitions, default is false
 * monochrome - avoid junk characters, defualt is true
 * publish - true --- publish cucumber reports to server, in console window, report will get generate in url.. we will share
 * tags - @sanity, @regression--- run particular test steps
 */


public class TestRunner {
	
	}
