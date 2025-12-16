//package utils;
//
//import io.appium.java_client.AppiumDriver;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//
//import java.io.File;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//
//public class ScreenshotUtils {
//
//    public static void takeScreenshot(AppiumDriver driver, String testName) {
//
//        try {
//            File src = ((TakesScreenshot) driver)
//                    .getScreenshotAs(OutputType.FILE);
//
//            String timestamp = LocalDateTime.now()
//                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
//
//            Path dest = Path.of(
//                    "target",
//                    "screenshots",
//                    testName + "_" + timestamp + ".png"
//            );
//
//            Files.createDirectories(dest.getParent());
//            Files.copy(src.toPath(), dest);
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
