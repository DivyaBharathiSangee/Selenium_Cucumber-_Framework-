package runners;




import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "stepDefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-report.html" ,
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"// 📸 Required for embedded screenshot support
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}

