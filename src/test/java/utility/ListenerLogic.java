package utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;



public class ListenerLogic implements ITestListener
{
	public static WebDriver driver;
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot ts=(TakesScreenshot)driver;
        File source=ts.getScreenshotAs(OutputType.FILE);
        File destination=new File("C:\\Users\\sunita kale\\eclipse-workspace\\project1\\ScreenhotAmazon\\Pass"+format()+".png");
         try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
         
		
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
		ITestListener.super.onTestFailure(result);
		TakesScreenshot ts=(TakesScreenshot)driver;
        File source=ts.getScreenshotAs(OutputType.FILE);
        File destination=new File("C:\\Users\\sunita kale\\eclipse-workspace\\project1\\ScreenhotAmazon\\Fail"+".png");
         try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public String format()
    {
   	     Date d1=new Date();
        //System.out.println(d1.getTime());
        
        Date d2=new Date(d1.getTime());
       // System.out.println(d2);
        String format1=d2.toString();
        
        String day=format1.substring(8, 10);
       // System.out.println(day);
        
        String month=format1.substring(4, 7);
       // System.out.println(month);
        
        String year=format1.substring(format1.length()-4);
      //  System.out.println(year);
        String hour=format1.substring(11, 13);
        String minutes=format1.substring(14, 16);
        String seconds=format1.substring(17, 19);
        
        String format2=day.concat(month).concat(year).concat(hour).concat(minutes).concat(seconds);
        
       /* System.out.println(day.concat(month).concat(year));
        System.out.println(day.concat("-").concat(month).concat("-").concat(year));
        System.out.println(day.concat("/").concat(month).concat("/").concat(year)); */
		return format2;

    }
	

}
