package hooks;

import com.base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class HooksMethod extends BaseClass {

    @Before
    public void beforeHooks(Scenario scenario){
        String name = scenario.getName();
        System.out.println("SCENARIO NAME:" + name);

    }
    @After
    public void afterHooks(Scenario scenario){
        if (scenario.isFailed()) {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshotAs = takesScreenshot.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshotAs, "image/png", "isFailed");
        }else{
            String name = scenario.getName();
            System.out.println("SCENARIO NAME:" + name);

            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshotAs = takesScreenshot.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshotAs, "image/png", "isPassed");
        }


    }

}
