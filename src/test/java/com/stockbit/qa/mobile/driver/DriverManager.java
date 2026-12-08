package com.stockbit.qa.mobile.driver;

import com.stockbit.qa.mobile.config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;

/**
 * Thread-safe Appium {@link AndroidDriver} lifecycle manager configured for physical Android devices.
 */
public final class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void initDriver() {
        if (DRIVER.get() != null) {
            return;
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setAutomationName(ConfigReader.get("automation.name"))
                .setDeviceName(ConfigReader.get("device.name"))
                .setAppPackage(ConfigReader.get("app.package"))
                .setAppActivity(ConfigReader.get("app.activity"))
                .setAppWaitActivity("com.saucelabs.mydemoapp.android.view.activities.*")
                .setAutoGrantPermissions(ConfigReader.getBoolean("auto.grant.permissions"))
                .setNoReset(ConfigReader.getBoolean("no.reset"))
                .setNoSign(true)
                .setAndroidInstallTimeout(Duration.ofSeconds(180))
                .setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("new.command.timeout.seconds")));

        String appPathRaw = ConfigReader.get("app.path");
        if (!ConfigReader.getBoolean("skip.app.install") && !appPathRaw.isEmpty()) {
            String appPath = Path.of(appPathRaw).toAbsolutePath().normalize().toString();
            options.setApp(appPath);
        }

        String udid = ConfigReader.get("device.udid");
        if (!udid.isEmpty()) {
            options.setUdid(udid);
        }

        String platformVersion = ConfigReader.get("platform.version");
        if (!platformVersion.isEmpty()) {
            options.setPlatformVersion(platformVersion);
        }

        try {
            URL serverUrl = new URL(ConfigReader.get("appium.server.url"));
            DRIVER.set(new AndroidDriver(serverUrl, options));
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid appium.server.url: " + ConfigReader.get("appium.server.url"), e);
        }
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("AndroidDriver has not been initialized for the current thread");
        }
        return driver;
    }

    public static void quitDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
