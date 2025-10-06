package utilties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class screenShot {

    public static String takeScreenshot(WebDriver driver, String testName) {
        String destPath = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(destPath);

            // Create folder if not exists
            destFile.getParentFile().mkdirs();

            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return destPath;
    }
}
