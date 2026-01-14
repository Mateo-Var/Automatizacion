package com.winplay;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriverException;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class LoginTest {

    private AndroidDriver driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setPlatformName("Android")
            .setAutomationName("UiAutomator2")
            .setAppPackage("co.winsportsonline.wso")
            .setAppActivity("co.winsportsonline.wso.MainActivity")
            .setNoReset(true);
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    /**
     * 🔹 TEST 1: Abrir app y hacer login (SIN limpiar caché)
     */
    @Test(priority = 1)
    public void abrirAppYLogin() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Si aparece el popup de permisos, aceptarlo
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button']")))
                .click();
        } catch (TimeoutException e) {
            System.out.println("ℹ️ No apareció popup de permisos.");
        }

        // Clic en el botón Menú
        int xCoordMenu = 934;
        int yCoordMenu = 2147;
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tapMenu = new Sequence(finger, 1);
        tapMenu.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), xCoordMenu, yCoordMenu));
        tapMenu.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.ordinal()));
        tapMenu.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.ordinal()));
        driver.perform(Collections.singletonList(tapMenu));

        // Cambiar a webview si existe
        Set<String> contexts = driver.getContextHandles();
        for (String ctx : contexts) {
            if (ctx.toLowerCase().contains("webview")) {
                driver.context(ctx);
                break;
            }
        }

        // Completar login
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.EditText[@text='Ingresa tu email']")))
            .sendKeys("mvargas@mediastre.am");
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.EditText[@text='Ingresa tu contraseña']")))
            .sendKeys("winner2025");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.view.ViewGroup[@content-desc='INGRESAR']")))
            .click();

        System.out.println("✅ Login realizado correctamente.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}

