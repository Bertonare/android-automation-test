package com.stockbit.qa.mobile.hooks;

import com.stockbit.qa.mobile.config.ConfigReader;
import com.stockbit.qa.mobile.driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

/**
 * Manages Appium session initialization, screenshot capture, and optional video recording per scenario.
 */
public class MobileHooks {

    @Before
    public void setUpDriver() {
        DriverManager.initDriver();
        if (ConfigReader.getBoolean("record.video")) {
            try {
                DriverManager.getDriver().startRecordingScreen();
            } catch (Exception ignored) {
                // Some devices restrict screenrecord via ADB; continue without failing test setup
            }
        }
    }

    @After
    public void tearDownDriver(Scenario scenario) {
        try {
            AndroidDriver driver = DriverManager.getDriver();
            if (scenario.isFailed() || ConfigReader.getBoolean("screenshot.always")) {
                byte[] screenshot = driver.getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
            if (ConfigReader.getBoolean("record.video")) {
                saveVideoEvidence(driver, scenario.getName());
            }
        } catch (Exception ignored) {
            // Ensure driver cleanup still executes even if evidence capture fails
        } finally {
            DriverManager.quitDriver();
        }
    }

    private void saveVideoEvidence(AndroidDriver driver, String scenarioName) {
        try {
            String base64Video = driver.stopRecordingScreen();
            if (base64Video == null || base64Video.isBlank()) {
                return;
            }
            Path videoDir = Path.of("target", "reports", "videos");
            Files.createDirectories(videoDir);
            String safeName = scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_");
            Path outputFile = videoDir.resolve(safeName + ".mp4");
            Files.write(outputFile, Base64.getDecoder().decode(base64Video));
        } catch (IOException | RuntimeException ignored) {
            // Video capture is best-effort evidence
        }
    }
}
