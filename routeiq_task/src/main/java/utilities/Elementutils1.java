package utilities;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Elementutils1 {

	private final WebDriver wd;
	private final WebDriverWait wait;
	
	public Elementutils1(WebDriver wd) {
		this.wd = wd;
		this.wait = new WebDriverWait(wd, Duration.ofSeconds(Constantsutils1.EXPLICIT_WAIT_TIME));
	}

	
	public void max() {	
		wd.manage().window().maximize();  		
		}
	
	public void min() {
	    wd.manage().window().minimize();
	}
	  
	public void openurl(String url) {
	    wd.get(url);	
		}
		
	  public void close() {
		wd.close();
		}
	  
	  public void quit() {
		wd.quit();
		}
		
	  public String getCurrentUrl() {
		 return wd.getCurrentUrl();
		}

		public String getTitle() {
		    return wd.getTitle();
		}
		
		public void clearField(WebElement element) {
		    element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
		}
		
		
		//Navigate
		
		public void navigateTo(String url) {
	        wd.navigate().to(url);
	    }
		
		public void back() {
			wd.navigate().back();
		}
		
		public void forward() {
		    wd.navigate().forward();
		}
		
		public void refresh() {
		    wd.navigate().refresh();
		}
		
		public void click(WebElement element) {
			
			element.click();
			
		}
		

		 public void sendKeys(WebElement element, String value) {
		   element.clear();
	       element.sendKeys(value);
	   }
		 
		 
		 public void sendKeys1(WebElement element, String value) {
			 WebElement webelement = explicitWaitVisible(element);
			 webelement.clear();
			 webelement.sendKeys(value);
			  
			 }
		 
		 public void clear(WebElement element) {
			    element.clear();
			}
			  
			 public static String getText(WebElement element) {
			    return element.getText();
			}
			 
			 public String getAttribute(WebElement element, String attribute) {
			    return element.getAttribute(attribute);
			}
			 
			 public static boolean isDisplayed(WebElement element) {
				 return element.isDisplayed();
			}

			 public static boolean isEnabled(WebElement element) {
			     return element.isEnabled();
			}
		
			
        //Actions
			 
			 public void moveToElement(WebElement element) {
				 Actions a = new Actions(wd);
				 a.moveToElement(element).build().perform();
				
			 }
				
		     public void dragAndDrop(WebElement source , WebElement target) {    
						Actions a = new Actions(wd);
						a.dragAndDrop(source, target).build().perform();
						
		     }
		     
		     public void rightClick(WebElement element) {
				 Actions a = new Actions(wd);
				 a.contextClick(element).build().perform();
		     
		     }
		 
		     public void doubleClick(WebElement element) {
				 Actions a = new Actions(wd);
				 a.doubleClick(element).build().perform();
				 
		     }
		     
		     public void clickAndHold(WebElement element) {
				 Actions a = new Actions(wd);
				 a.clickAndHold(element).build().perform();
			 }
		     
			 public void release(WebElement element) {
				 Actions a = new Actions(wd);
				 a.release(element).build().perform(); 	 
			 }
			 
			 public void actionClick(WebElement element) {
				    Actions actions = new Actions(wd);
				    actions.moveToElement(element).click().perform();
			 }
		
           //scroll by
			 
			 public void scrollByAmount(int x, int y) {
				    Actions actions = new Actions(wd);
				    actions.scrollByAmount(x, y).perform();
				}
			 
			 //Alerts
			 public void acceptAlert() {
				wd.switchTo().alert().accept();
				}
				 
			 public void dismissAlert() {
				wd.switchTo().alert().dismiss();
				}
				 
			 public void sendKeysToAlert(String text) {
				wd.switchTo().alert().sendKeys(text);
				}
			 
			 public String getAlertText() {
				    return new WebDriverWait(wd, Duration.ofSeconds(10))
				            .until(ExpectedConditions.alertIsPresent())
				            .getText();
				}
			 
		
				
			 //Select class
				public void selectByVisibleText1(WebElement element, String text) {

				    Select select = new Select(element);

				    select.selectByVisibleText(text);
				}


				public void selectByValue(WebElement element, String value) {

				    Select select = new Select(element);

				    select.selectByValue(value);
				}


				public void selectByIndex(WebElement element, int index) {

				    Select select = new Select(element);

				    select.selectByIndex(index);
				}
			  
				//Waits
				 public void implicitWait(int seconds) {
					 wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
				 }
				 public WebElement explicitWaitClickable(WebElement element) {
					 return new WebDriverWait(wd, Duration.ofSeconds(20)).
							 until(ExpectedConditions.elementToBeClickable(element));
				 }
				 public WebElement explicitWaitVisible(WebElement element) {
					 return new WebDriverWait(wd, Duration.ofSeconds(20)).
							 until(ExpectedConditions.visibilityOf(element));
				 }
				 public Boolean explicitWaitTitleContains(String title) {
					 return new WebDriverWait(wd, Duration.ofSeconds(10)).
							 until(ExpectedConditions.titleContains(title));
				 }		
						 
				 public boolean explicitWaitInvisibility(WebElement element) {

					    return new WebDriverWait(wd, Duration.ofSeconds(10))
					            .until(ExpectedConditions.invisibilityOf(element));
					}
				 
				// waits until the rows in the list are visible
					public void waitForAllVisible(List<WebElement> elements) {
						WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10));
						wait.until(ExpectedConditions.visibilityOfAllElements(elements));
					}
				 
				//Wait and click
				 public void clickaftervisible(WebElement element) {

					    WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(60)); //20

					    wait.until(ExpectedConditions.elementToBeClickable(element));

					    element.click();
					}
				 
			 
				 //javascriptexecutor
				 public void scrollDown(int pixels) {

					    JavascriptExecutor js = (JavascriptExecutor) wd;

					    js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
				 }
				 
				 public void javascriptClick(WebElement element) {
					    JavascriptExecutor js = (JavascriptExecutor) wd;
					    js.executeScript("arguments[0].click();", element);
					}
				 
			   //ScrollToElement
				 public void ScrollToElement(WebElement element) {
					    	JavascriptExecutor js = (JavascriptExecutor) wd;
					    	js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
					    	}
	}
	
	

	

