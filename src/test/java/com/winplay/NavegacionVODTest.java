package com.winplay;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.TimeoutException;

import org.testng.annotations.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

public class NavegacionVODTest {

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
    public void buscarYSeleccionarEventoVOD() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            System.out.println("Paso 1: Navegando a la sección de VIDEOS...");
            Thread.sleep(5000);
            tapAt(404, 2124); // Clic en el botón "Contenido"
            wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.view.ViewGroup[@content-desc='VIDEOS']"))).click();
            WebElement programaGenerico = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.view.ViewGroup[contains(@content-desc,'PROGRAMA DE TELEVISIÓN')]")));
            programaGenerico.click();
            System.out.println("✅ Programa de TV clickeado.");

            System.out.println("Paso 2: Seleccionando un video del programa...");
            WebElement primerVideo = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.view.ViewGroup[contains(@content-desc,'Colombia vs')] | //android.view.ViewGroup[contains(@content-desc,'Partido')]")));
            primerVideo.click();
            System.out.println("✅ Primer video del programa clickeado.");
            Thread.sleep(12000);

            System.out.println("Paso 3: Retrocediendo...");
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            System.out.println("✅ Retroceso enviado.");

            System.out.println("Paso 4: Tocando el botón de búsqueda...");
            Thread.sleep(5000);
            tapAt(675, 2165);
            System.out.println("✅ Botón de búsqueda tocado.");

            System.out.println("Paso 5: Escribiendo 'Nacional' en el campo de búsqueda...");
            WebElement campoBusqueda = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.className("android.widget.EditText")
            ));
            campoBusqueda.sendKeys("Nacional");
            System.out.println("✅ Texto 'Nacional' escrito.");
            Thread.sleep(2000);

            System.out.println("Paso 6: Seleccionando un evento VOD de Nacional...");
            WebElement eventoVOD = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.view.ViewGroup[contains(@content-desc, 'Nacional')]")
            ));
            eventoVOD.click();
            System.out.println("✅ Evento VOD de Nacional clickeado.");

            // ==== LÓGICA PLAYER + PAUSA USANDO VIEWGROUP CLICABLE ====
            System.out.println("Paso 6.1: Verificando contenedor del player (android:id/content)...");
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("android:id/content")
            ));
            System.out.println("✅ Player container visible.");

            // Tap genérico en el área del player para asegurar que se muestren los controles
            System.out.println("Tocando el área del player para mostrar controles...");
            // Ajusta estas coordenadas si es necesario según tu dispositivo
            tapAt(540, 960);

            System.out.println("Esperando botón de pausa");
            WebElement pauseBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("//android.view.ViewGroup[contains(@content-desc,'Cast. Disconnected')]/android.view.ViewGroup[5]")
                )
            );
            pauseBtn.click();
            System.out.println();

            Thread.sleep(5000);

            pauseBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("//android.view.ViewGroup[contains(@content-desc,'Cast. Disconnected')]/android.view.ViewGroup[5]")
                )
            );
            pauseBtn.click();
            System.out.println();

            Thread.sleep(8000);

            System.out.println("Paso 7: Retrocediendo...");
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            System.out.println("✅ Retroceso enviado.");
            Thread.sleep(4000);

        } catch (TimeoutException e) {
            throw new RuntimeException("❌ Error: No se encontró el campo de búsqueda, el evento o los controles del player.", e);
        } catch (Exception e) {
            throw new RuntimeException("❌ Error en el test de búsqueda y selección VOD.", e);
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



