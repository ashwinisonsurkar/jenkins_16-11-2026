package stepDefinitions;


import static org.testng.Assert.assertEquals;

import static org.testng.Assert.assertTrue;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

//import UserData.userData;
//import Utility.AssertUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import hooks.Hooks;

public class StepDef_rs {

	WebDriver webDriver = Hooks.webDriver;// old hook file
//	WebDriverWait wait;
	
	WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));

	String parentHandle = webDriver.getWindowHandle();
	
	
	
	static Map<Integer,List<String>> map=new HashMap<>();
	static List<String> listfor200=new ArrayList<>();
	static List<String> listfor300=new ArrayList<>();
	static List<String> listfor400=new ArrayList<>();
	static List<String> listfor500=new ArrayList<>();

	//static URL url = new URL(null,url1);
     
    //HttpURLConnection httpURLConnect=(HttpURLConnection)url.openConnection();
     
	@Then("Click on logo to navigate to homepage")
	public void click_on_logo_to_navigate_to_homepage() {
	   	webDriver.findElement(By.xpath("//img[@class='logoClass']")).click();

		
	}
	@Then("assert navigated to homepage")
	public void assert_navigated_to_homepage() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		
		String titleHomePage="Rahul Shetty Academy | QA Automation, Playwright, AI Testing & Online Training";
		String titleActual=webDriver.getTitle();
		System.out.println(titleActual);
		Assert.assertEquals(titleActual, titleHomePage,"Title is not matching");
		System.out.println("Title is mathching");
	}
	
	@Then("soft assert navigated to homepage")
	public void soft_assert_navigated_to_homepage() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		
		String titleHomePage="Rahul Shetty Academy | QA Automation, Playwright, AI Testing & Online Training soft Assert check";
		String titleActual=webDriver.getTitle();
		System.out.println(titleActual);
		Assert.assertEquals(titleActual, titleHomePage,"Title is not matching");
		System.out.println("Title is mathching");
	}
	
	
	
	@Then("assert navigated back to Automation page")
	public void assert_navigated_back_to_automation_page() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		String titleHomePage="Practice Page";
		String titleActual=webDriver.getTitle();
		System.out.println(titleActual);
		Assert.assertEquals(titleActual, titleHomePage,"Title is not matching");
		System.out.println("Title is mathching");	
	}
	
	@Then("soft assert navigated back to Automation page")
	public void soft_assert_navigated_back_to_automation_page() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		String titleHomePage="Practice Page soft assert test";
		String titleActual=webDriver.getTitle();
		System.out.println(titleActual);
		Assert.assertEquals(titleActual, titleHomePage,"Title is not matching");
		System.out.println("Title is mathching");	
	}
	
	
	
    @Then("assert Home page")
	public void assert_home_page() {
    	String titleHomePage="Practice Page";
		String titleActual=webDriver.getTitle();
		System.out.println(titleActual);
		Assert.assertEquals(titleActual, titleHomePage,"Title is not matching");
		System.out.println("Title is mathching");	
    	
    }
    
    @Then("soft assert Home page")
	public void soft_assert_home_page() {
        SoftAssert softAssert = new SoftAssert();
    	String titleHomePage="Practice Page soft assert test";
		String titleActual=webDriver.getTitle();
		System.out.println(titleActual);
		softAssert.assertEquals(titleActual, titleHomePage,"Title is not matching");
		System.out.println("Title is mathching");	
    	
    }
	
	@Given("the application is running and all process")
	public void the_application_is_runningand_all_proces() {

		System.out.println("hello");
		//webDriver.navigate().to("http://103.19.134.114:63300/jjm_14-09-2024");
		webDriver.navigate().to("https://rahulshettyacademy.com/AutomationPractice");
		}
	
	@Then("click on back button")
	public void click_on_back_button() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		//System.out.println("hello");
	    webDriver.navigate().back();

		
		
		
	}
	
	
	@Given("click on Radio Button")
	public void click_on_radio_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	@Given("click on SwithToAlert")
	public void click_on_swith_to_alert() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	@Given("click on BrokenLinkExampleFooter")
	public void click_on_broken_link_example_footer() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	@Given("click on WebTableExample")
	public void click_on_web_table_example() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	
	@Given("click on IFrameExample")
	public void click_on_i_frame_example() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	@Given("click on ElementDisplayedExample")
	public void click_on_element_displayed_example() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	
	@Given("click on WebTableFixedHeader")
	public void click_on_web_table_fixed_header() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	
	@Given("click on InputBox")
	public void click_on_input_box() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	

	@Given("click on MouseHoverExample")
	public void click_on_mouse_hover_example() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	
	
	@Given("click on SwitchWindowExample")
	public void click_on_switch_window_example() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	
	@Given("Select option in dropdown")
	public void select_option_in_dropdown() {
	    // Write code here that turns the phrase above into concrete actions
	//    throw new io.cucumber.java.PendingException();
		//WebElement dropdown = webDriver.findElement(By.id("dropdownId"));

//		Select Select dropDOwnOption=webDriver.findElement(By.xpath(""));

		
		WebElement dropdown = webDriver.findElement(By.id("dropdown-class-example"));
        Select select = new Select(dropdown);
       // select.selectByVisibleText("Option1");		

        select.selectByIndex(1);

	}
	
	
	@Given("Display 3rd row data from table")
	public void display_3rd_row_data_from_table() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}	
	
	@Given("click on OpenTab Button")
	public void click_on_open_tab_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("switch to new tab")
	public void switch_to_new_tab() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("validate new Tab title")
	public void validate_new_tab_title() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("close the new Tab")
	public void close_the_new_tab() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("switch to main Tab")
	public void switch_to_main_tab() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("validate the title of main Tab")
	public void validate_the_title_of_main_tab() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	

	@Given("Select option on checkbox")
	public void select_option_on_checkbox() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		
		//List<WebElement> checkboxElement = webDriver.findElements(By.id("checkbox-example"));
		List<WebElement> checkboxElement = webDriver.findElements(By.xpath("//input[@type=\"checkbox\" and contains(@value,\"option\")]"));
		// String value = ((WebElement) checkboxElement).getAttribute("value");
//System.out.println(value);
	//	checkboxElement.get
		//input[@type="checkbox" and contains(@value,"option")]
		//for(WebElement i:checkboxElement)
		//{
			//System.out.println(i.getText());	
		System.out.println(checkboxElement.size());

		for(int i=0;i<checkboxElement.size();i++)
			{
				
				checkboxElement.get(i).click();

			}
			//i.click();
		
		
		
		
	}
	
	@Given("Show entire text in footer section")
	public void show_entire_text_in_footer_section() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("find and display broken link in entire site")
	public void find_and_display_broken_link_in_entire_site() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		
		//static WebDriver driver;
		
		//static String url;


	//	public static void main(String[] args) throws IOException
	//	{
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\User\\Downloads\\chromedriver_win32\\chromedriver.exe");


		//driver=new ChromeDriver();
		System.setProperty("webdriver.gecko.driver","C:\\Users\\User\\Downloads\\geckodriver-v0.24.0-win64\\geckodriver.exe");

		//WebDriver webDriver=new FirefoxDriver();
		webDriver.manage().window().maximize();

		webDriver.get("https://rahulshettyacademy.com/AutomationPractice/");
	//	webDriver.get("https://rengesginfo.wixsite.com");

//	"https://www.renge.co.in/");

		List<WebElement> links=webDriver.findElements(By.tagName("a"));

		System.out.println("Total links are "+links.size());

		for (WebElement element : links) {

		//      verifyActiveLink(element.getAttribute("href"));
		     
		}
		System.out.println("URL starts with 200");
		            System.out.println(listfor200);
		            //System.out.println(listfor200.size());
		            System.out.println("URL starts with 300");
		            System.out.println(listfor300);
		           // System.out.println(listfor300.size());
		            System.out.println("URL starts with 400");
		            System.out.println(listfor400);
		           // System.out.println(listfor400.size());
		            System.out.println("URL starts with 500");
		            System.out.println(listfor500);
		           // System.out.println(listfor500.size());

		}
		     
		     

		public static Map<Integer,List<String>> verifyActiveLink(final String url1) 
		{

		       try
		       {
		 //         URL url = new URL(null,url1);
		    		URL url = new URL(null,url1);

		         
		          HttpURLConnection httpURLConnect=(HttpURLConnection)url.openConnection();
		         
	          httpURLConnect.setConnectTimeout(3000);
		         
		          httpURLConnect.connect();
		         
		          int statuscode =httpURLConnect.getResponseCode();

		       
		           String s1=""+statuscode;
		           
		           
		                     
		           if(s1.startsWith("2")&&(!listfor200.contains(url1)))
		           {
		           
		          listfor200.add(url1);
		       
		           }
		           if(s1.startsWith("3")&&(!listfor300.contains(url1)))
		           {
		           
		          listfor300.add(url1);
		       
		           }
		           if(s1.startsWith("4")&&(!listfor400.contains(url1)))
		           {
		           
		          listfor400.add(url1);
		       
		           }
		           if(s1.startsWith("5")&&(!listfor500.contains(url1)))
		           {
		           
		          listfor500.add(url1);
		       
		           }

		       //    else
		         //   System.out.println("Link not available");

		        }
		        catch (Exception e) {
		         e.printStackTrace();

		        }
		        return map;
		        



		

		
		
	}
	
	@Then("click on blynking link")
	public void click_on_blynking_link() {
	    // Write code here that turns the phrase above into concrete actions
	 //   throw new io.cucumber.java.PendingException();
	   	webDriver.findElement(By.xpath("//a[@class='blinkingText']")).click();
	   	
	}

	@Then("switch to new Window")
	public void switch_to_new_window() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}
	@Then("validate new window title")
	public void validate_new_window_title() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("close the new window")
	public void close_the_new_window() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("switch to main window")
	public void switch_to_main_window() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("validate the title of main window")
	public void validate_the_title_of_main_window() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	@Given("Scroll till end of the table")
	public void scroll_till_end_of_the_table() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		
		
		//webDriver.findElement(By.name("iframe-name"));
		

       webDriver.switchTo().frame("iframe-name");
        
		JavascriptExecutor js1 = (JavascriptExecutor) webDriver;
		js1.executeScript("window.scrollTo(0, 500);");
		Thread.sleep(3000);
       // WebElement hoverElement = webDriver.findElement(By.xpath("//footer//ul/li[1]/a")); // Example locator
        
     //   WebElement hoverElement = webDriver.findElement(By.xpath("//footer//ul/li[1]/a[1]")); // Example locator 
        WebElement hoverElement = webDriver.findElement(By.xpath("/html/body/div/footer/div/div/div/div[2]/ul/li[1]/a")); // Example locator  

       
       // element = webDriver.findElement(By.id("mousehover"));
        js1.executeScript("arguments[0].scrollIntoView(true);", hoverElement);
        
        hoverElement.click();
        
        // Create Actions object
       // Actions actions1 = new Actions(webDriver);

        // Perform hover
     //   actions1.click(hoverElement).perform();     
		
		
		
	}
	@Given("Display last record from table")
	public void display_last_record_from_table() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("Success message with scenario name")
	public void success_message_with_scenario_name() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		
	}

	@Given("the application is running")
	public void the_application_is_running() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		System.out.println("hello");
		//webDriver.navigate().to("http://103.19.134.114:63300/jjm_14-09-2024");
		webDriver.navigate().to("https://rahulshettyacademy.com/AutomationPractice");
		
	}
	
	
	@Given("Scroll the webpage")
	public void scroll_the_webpage() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		
		
		
	}

	@Given("MouseHover on MouseHover Button")
	public void mouse_hover_on_mouse_hover_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		// Locate the element you want to hover over
		
		JavascriptExecutor js1 = (JavascriptExecutor) webDriver;
		/*js1.executeScript("window.scrollTo(0, 500);");
		Thread.sleep(3000);*/
        WebElement hoverElement = webDriver.findElement(By.xpath("//button[@id='mousehover']")); // Example locator

       // element = webDriver.findElement(By.id("mousehover"));
        js1.executeScript("arguments[0].scrollIntoView(true);", hoverElement);
        
        // Create Actions object
        Actions actions1 = new Actions(webDriver);

        // Perform hover
        actions1.moveToElement(hoverElement).perform();
        
       // WebElement hoverElement1 = webDriver.findElement(By.xpath("//button[@id='mousehover']")); // Example locator
       // List<WebElement> dropdownItems = webDriver.findElements(By.xpath("//button[@id='mousehover']"));
        List<WebElement> dropdownItems = webDriver.findElements(By.xpath("//div[@class='mouse-hover-content']"));
 

        // Print them in console
        for (WebElement item : dropdownItems) {
            System.out.println(item.getText());
        }
        

        // Optional: interact with submenu after hover
        WebElement subMenu = webDriver.findElement(By.xpath("//div[@class='mouse-hover-content']/child::a[2]"));
        subMenu.click();
		
	}
	@Then("Display text after MouseHover")
	public void display_text_after_mouse_hover() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}
	@Given("Select option in radio button")
	public void select_option_in_radio_button() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		//unable to locate using name
		//WebElement radioButton=webDriver.findElement(By.id("1"));
		
		WebElement radioButton1=webDriver.findElement(By.xpath("//input[normalize-space(@value)='radio1']"));
		
		WebElement radioButton2=webDriver.findElement(By.xpath("//input[normalize-space(@value)='radio2']"));
		
		//WebElement radioButton3=webDriver.findElement(By.cssSelector("input[type='radio'][value='radio3']"));

		//input[normalize-space(@value)='radio1']
		
		radioButton1.click();
		
		if (radioButton1.isSelected()) {
            // Select radio button 2
			radioButton2.click();
            System.out.println("Radio button 1 was selected, so Radio button 2 is now clicked.");
        }
		
		/* else if(radioButton2.isSelected()){
            System.out.println("Radio button 1 is not selected.");
			radioButton3.click();
        }else if(radioButton3.isSelected()){
	            System.out.println("Radio button 3 is not selected.");
				//radioButton1.click();

	        }*/
        



		
	}
 	@Given("click on AlertButton")
	public void click_on_alert_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("Accept alert by clicking on OK Button")
	public void accept_alert_by_clicking_on_ok_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Given("click on ConfirmButton without entering text on textField")
	public void click_on_confirm_button_without_entering_text_on_text_field() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	
	
	@Given("click on LearnMore")
	public void click_on_learn_more() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}
	@Given("click on Show Button")
	public void click_on_show_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Given("click on Hide Button")
	public void click_on_hide_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Given("Enter text in input box")
	public void enter_text_in_input_box() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	    
	    
		webDriver.findElement(By.id("autocomplete")).sendKeys("Rahul Shetty Automation testing site");

	}

	 @Then ("Assert TextBox")	 
	 public void assert_textbox() {
			WebElement textElement = webDriver.findElement(By.id("autocomplete"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("autocomplete")));
			assertTrue(textElement.isEnabled(), "Text box is not visible");
			System.out.println("Text Box Element visible");
	 }
	 
	 
	 
	 @Given ("Assert Dropdown")	 
	 public void assert_dropdown() {
			WebElement dropdownElement = webDriver.findElement(By.id("dropdown-class-example"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown-class-example")));
			assertTrue(dropdownElement.isEnabled(), "Dropdown is not visible");
			System.out.println("Drodown"+ " Element visible");
			
	 }
	 
	 
	 @Given ("Assert Checkbox")	 
	 public void assert_checkbox() {
			WebElement checkboxElement = webDriver.findElement(By.id("checkbox-example"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkbox-example")));
			assertTrue(checkboxElement.isEnabled(), "checkbox is not visible");
			System.out.println("checkbox"+ " Element visible");
			
	 }
			
	 //}
	@Then("assert navigated to page after blynk")
	public void assert_navigated_to_page_after_blynk() {
	    // Write code here that turns the phrase above into concrete actions
	 //   throw new io.cucumber.java.PendingException();
		String titleBlynkPage="RS Academy";
		String titleActual=webDriver.getTitle();
		System.out.println(titleActual);
		Assert.assertEquals(titleActual, titleBlynkPage,"Title is not matching");
		System.out.println("Title is mathching");	
				
	}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}