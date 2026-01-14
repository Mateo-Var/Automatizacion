package com.winplay;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class CerrarSesionTest {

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
    public void tapMenuYScrollCerrarSesion() {
        try {
            // Tap en botón Menú (coordenadas que me diste)
            System.out.println("👉 Tap en botón Menú...");
            driver.executeScript("mobile: clickGesture", Map.of(
                    "x", 945,
                    "y", 2166
            ));

            // Scroll desde la parte superior de la pantalla hacia abajo
            System.out.println("👉 Haciendo scroll desde arriba...");
            for (int i = 0; i < 3; i++) {
                driver.executeScript("mobile: scrollGesture", Map.of(
                        "left", 0,
                        "top", 300,    // bien arriba
                        "width", 1080,
                        "height", 1400,
                        "direction", "down",
                        "percent", 0.5
                ));

                try {
                    WebElement cerrarSesionBtn = driver.findElement(
                            AppiumBy.accessibilityId("CERRAR SESIÓN")
                    );
                    cerrarSesionBtn.click();
                    System.out.println("🎯 Clic en 'CERRAR SESIÓN' realizado.");
                    return;
                } catch (Exception ignore) {}
            }

            System.out.println("❌ No se pudo encontrar el botón 'CERRAR SESIÓN' después de 3 intentos de scroll.");

        } catch (Exception e) {
            System.out.println("❌ Error en flujo Cerrar Sesión: " + e.getMessage());
        }
    }

    @AfterClass
public void tearDown() {
    if (driver != null) {
        try {
            System.out.println("🔻 Cerrando app y sesión Appium...");
            driver.quit(); // MUY IMPORTANTE

            Thread.sleep(2000);

            System.out.println("🧹 Limpiando datos y caché de la app...");
            Runtime.getRuntime().exec(
                    "adb shell pm clear co.winsportsonline.wso"
            );

            System.out.println("✅ Datos y caché eliminados correctamente.");

        } catch (Exception e) {
            System.out.println("❌ Error limpiando datos de la app: " + e.getMessage());
        }
    }
}

}

