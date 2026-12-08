# My Demo App Android Automation Framework

Automated mobile UI test suite for **Sauce Labs My Demo App Android (`v1.0.13`)** built with **Java 17**, **Cucumber BDD**, **Appium 2 (UiAutomator2)**, and **JUnit 5** — configured for execution on a **physical Android device**.

---

## Architecture & Design Patterns

- **Page Object Model (POM)** with shared `BasePage`: Encapsulates screen locators (`com.saucelabs.mydemoapp.android:id/...`), explicit `WebDriverWait` interactions, and `UiScrollable` scrolling without `Thread.sleep`.
- **ThreadLocal Driver Factory** (`DriverManager`): Configures `UiAutomator2Options`, APK path, permissions, and optional physical-device `udid` cleanly from `config.properties` + `-D` system properties.
- **Scenario Context + Dependency Injection** (`MobileContext` via `cucumber-picocontainer`): Shares captured unit prices and cart totals across steps to verify checkout math dynamically.
- **Automated Evidence Hooks** (`MobileHooks`): Captures screenshots into the Cucumber HTML report and records MP4 execution videos per scenario (`target/reports/videos/`).

---

## Project Structure

```text
android-automation/
├── pom.xml
├── README.md
└── src/test/
    ├── java/com/stockbit/qa/mobile/
    │   ├── config/
    │   │   └── ConfigReader.java
    │   ├── context/
    │   │   └── MobileContext.java
    │   ├── driver/
    │   │   └── DriverManager.java
    │   ├── hooks/
    │   │   └── MobileHooks.java
    │   ├── pages/
    │   │   ├── BasePage.java
    │   │   ├── CartPage.java
    │   │   ├── CatalogPage.java
    │   │   ├── CheckoutCompletePage.java
    │   │   ├── CheckoutPaymentPage.java
    │   │   ├── CheckoutShippingPage.java
    │   │   ├── HeaderComponent.java
    │   │   ├── LoginPage.java
    │   │   ├── PlaceOrderReviewPage.java
    │   │   └── ProductDetailPage.java
    │   ├── runners/
    │   │   └── CucumberAndroidTestRunner.java
    │   └── steps/
    │       └── DemoAppSteps.java
    └── resources/
        ├── config.properties
        ├── junit-platform.properties
        ├── apps/
        │   └── mda-1.0.13-15.apk
        └── features/
            ├── authentication.feature
            ├── cart_and_validation.feature
            ├── catalog_and_sorting.feature
            └── checkout_e2e.feature
```

---

## Prerequisites & Tools Required

| Tool | Requirement | Purpose |
| :--- | :--- | :--- |
| **Java JDK** | 17+ | Compile and execute test suite |
| **Apache Maven** | 3.8+ | Dependency management and test runner |
| **Android SDK Platform-Tools** | `adb` on `PATH` + `ANDROID_HOME` set | Communicate with physical Android device |
| **Node.js & Appium 2** | Node 18+, Appium 2.x, `uiautomator2` driver | Mobile automation server |
| **Physical Android Device** | Android 8.0+ with **Developer Options** & **USB Debugging** enabled | Target test device |

---

## Environment Setup

1. **Install Appium 2 & UiAutomator2 Driver**:
   ```bash
   npm install -g appium
   appium driver install uiautomator2
   ```

2. **Connect Your Physical Android Device**:
   - Enable **Developer Options** → **USB Debugging** (and on Xiaomi/OPPO/Realme devices, also enable **USB Debugging (Security Settings)** / **Disable Permission Monitoring**).
   - Connect via USB, accept the RSA fingerprint prompt on the phone, and verify:
     ```bash
     adb devices
     ```
     Ensure your device appears as `device` (not `unauthorized`).

3. **Start the Appium Server** (in a separate terminal):
   ```bash
   appium --address 127.0.0.1 --port 4723
   ```

---

## Running the Tests

1. Clone this repository and enter the project directory:
   ```bash
   git clone https://github.com/Bertonare/android-automation-test.git
   cd android-automation-test
   ```

2. Run the full suite (auto-detects the connected single physical device):
   ```bash
   mvn clean test
   ```

3. Target a specific physical device UDID, skip reinstalling an already-installed APK, or run specific tags:
   ```bash
   mvn test -Ddevice.udid=<YOUR_DEVICE_UDID> -Dplatform.version=13 -Dskip.app.install=true
   mvn test -Dcucumber.filter.tags="@smoke"
   mvn test -Dcucumber.filter.tags="@e2e"
   mvn test -Dcucumber.filter.tags="@auth"
   mvn test -Dcucumber.filter.tags="@catalog"
   mvn test -Dcucumber.filter.tags="@cart"
   ```

---

## Test Coverage Summary

| Feature File | Scenarios Covered |
| :--- | :--- |
| `checkout_e2e.feature` | Full E2E purchase flow: product selection → color/qty → cart → login → shipping → payment → review order math (`cart + $5.99 shipping`) → checkout complete. |
| `authentication.feature` | Drawer login return to catalog, checkout-triggered login redirect to shipping, locked-out user error (`alice@example.com`), empty username & empty password validations. |
| `catalog_and_sorting.feature` | Catalog sorting verification (Name Asc/Desc, Price Asc/Desc) and 5-star product rating submission. |
| `cart_and_validation.feature` | Cart item increment/decrement total recalculation, empty cart state & Go Shopping redirect, checkout shipping & payment required-field validations. |

### Observed App Under Test (`mda-1.0.13-15.apk`) Notes
During physical-device testing on Android 13 (`LM-V600`), two pre-existing AUT defects were observed in `v1.0.13`:
- Tapping **Sauce Lab Bike Light** crashes the app (`Application Error: com.saucelabs.mydemoapp.android`). Scenarios use stable catalog items (`Sauce Lab Back Packs`, `Sauce Lab Bolt T-Shirt`, `Sauce Lab Onesie`).
- Logging in from the navigation drawer does not toggle the drawer's `"Log In"` item to `"Log Out"` (`ST.isLogin` is not persisted for non-checkout login).

---

## Reports & Execution Evidence

- **Cucumber HTML Report**: `target/reports/cucumber-report.html` (and archived in `evidence/cucumber-report.html`)
- **Scenario Video Recordings**: `target/reports/videos/*.mp4` (and archived in `evidence/videos/*.mp4`)
- **Maven Execution Log**: `evidence/mvn-test-execution.log`
