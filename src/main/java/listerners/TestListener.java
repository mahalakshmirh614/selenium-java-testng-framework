package listerners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;
import base.BaseTest;

public class TestListener extends BaseTest implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        ScreenshotUtils.captureScreenshot(driver, result.getName());
    }
}
