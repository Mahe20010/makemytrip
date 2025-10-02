package listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.makemytrip.base.BaseTest;
import com.makemytrip.util.TestUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustumListener extends BaseTest implements ITestListener {


    @Override
    public void onTestStart(ITestResult result) {

        test = extentReports.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {


        test.log(Status.FAIL,result.getName()+"Test FAiled");
        String ScreenShotPAth= TestUtil.getScreenShot();
        test.fail(result.getThrowable().getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(ScreenShotPAth).build()) ;
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {

    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onFinish(ITestContext context) {
        if(extentReports!=null){
            extentReports.flush();
        }
    }

    /**
     * @param result
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        String methodName=result.getName();
        String logText="<b>"  +"TEST CASE:- "+methodName.toUpperCase()+" PASSED "+"<b>";
        Markup m= MarkupHelper.createLabel(logText, ExtentColor.GREEN);
        test.log(Status.PASS,m) ;
        

    }
}
