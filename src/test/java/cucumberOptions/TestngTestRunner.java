package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/*@CucumberOptions(features = "src/test/java/features", glue = {"hooks", "stepDefinitions"}, 
                 monochrome = true, plugin = { "html:target/cucumber.html", "json:target/cucumber.json",
		        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" })
public class TestngTestRunner extends AbstractTestNGCucumberTests {
}
*/

@CucumberOptions(features="src/test/java/features", glue={ "hooks" , "stepDefinitions" }, tags="@Homepage", monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	

}


//working code from 27-02-2026
/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@Homepage",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	

}*/

/*

@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@HomepageWithSoftAssert",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	

}
*/



/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@RadioButton",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	

}
*/
/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@InputBox",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	

}*/


/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@Dropdown",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	

*/

/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@Checkbox",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	
}*/

/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@MouseHoverExample",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	
}*/

/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@IFrameExample",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	
}*/


/*@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions", "hooks"}, tags="@BrokenLinkExampleFooter",monochrome = true ,plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    })public class TestngTestRunner extends AbstractTestNGCucumberTests{
	
}*/























