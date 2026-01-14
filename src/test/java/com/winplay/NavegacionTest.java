package com.winplay;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import org.testng.annotations.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

public class NavegacionTest {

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

    @Test
    public void navegarYAmpliarLive() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {

            System.out.println("Paso 1: Navegando a la sección de PROGRAMACIÓN...");
            Thread.sleep(5000); 
            tapAt(404, 2124); // Clic en el botón "Contenido"
            wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text='PROGRAMACIÓN']"))).click();
            
            System.out.println("Paso 2: Abriendo el primer evento en vivo...");
            WebElement firstLive = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.view.ViewGroup[contains(@content-desc, 'Win Sports')]")
            ));
            firstLive.click();

            System.out.println("Paso 3: Tocando el video para mostrar los controles...");
            tapAt(500, 1000); // Toca el centro del reproductor
            Thread.sleep(2000); 
            tapAt(1008, 204); // Clic en el botón de ampliar
            System.out.println("✅ Clic en el botón de ampliar enviado.");
            
            System.out.println("Paso 4: Esperando 15 segundos de reproducción...");
            Thread.sleep(15000);

            System.out.println("Paso 5: Usando el botón nativo para retroceder...");
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            System.out.println("✅ El comando de retroceso ha sido enviado.");

            System.out.println("Paso 6: Clic en el botón de Inicio...");
            Thread.sleep(3000);
            tapAt(135, 2165); // centro aproximado del rectángulo
            System.out.println("✅ Clic en el área final enviado.");
           
        } catch (TimeoutException e) {
            throw new RuntimeException("❌ Error: No se pudo encontrar un elemento. Revisa que el live esté disponible.", e);
        } catch (Exception e) {
            throw new RuntimeException("❌ Error en la navegación del test.", e);
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // 🔹 Tap usando W3C PointerInput
    private void tapAt(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.ordinal()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.ordinal()));
        driver.perform(Collections.singletonList(tap));
    }
}



