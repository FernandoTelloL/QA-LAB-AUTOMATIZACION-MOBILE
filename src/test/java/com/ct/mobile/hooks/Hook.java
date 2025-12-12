package com.ct.mobile.hooks;

import com.ct.mobile.config.MobileDriverManager;
import io.appium.java_client.InteractsWithApps;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hook {
    @BeforeAll()
    public static void beforeAll() {
        System.out.println("╔══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║              INICIANDO SUITE DE PRUEBAS MOBILE - SAUCELABS              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════╝");

        // Código para inicializar o AppiumDriver antes de cada teste
        String platform = System.getProperty("platform", "android");
        String serverUrl = System.getProperty("appiumServerUrl", "http://127.0.0.1:4723/");
        if (MobileDriverManager.getDriver() == null) {
            MobileDriverManager.startDriver(platform, serverUrl);
        }
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║  INICIANDO ESCENARIO: " + scenario.getName());
        System.out.println("╚══════════════════════════════════════════════════════════════════════════╝\n");
    }

    @After
    public void afterScenario(Scenario scenario) {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════╗");

        if (scenario.isFailed()) {
            System.err.println("║  ❌ ESCENARIO FALLIDO: " + scenario.getName());
            System.err.println("║  🐛 Este fallo indica un BUG en la aplicación que debe ser reportado");

            // Capturar screenshot cuando falla
            try {
                if (MobileDriverManager.getDriver() != null) {
                    System.out.println("║  📸 Capturando screenshot del error...");
                    byte[] screenshot = ((TakesScreenshot) MobileDriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
                    scenario.attach(screenshot, "image/png", "Screenshot del error - " + scenario.getName());
                    System.out.println("║  ✅ Screenshot capturado y adjuntado al reporte");
                }
            } catch (Exception e) {
                System.err.println("║  ⚠️  No se pudo capturar el screenshot: " + e.getMessage());
            }
        } else {
            System.out.println("║  ✅ ESCENARIO EXITOSO: " + scenario.getName());

            // Capturar screenshot también cuando pasa (opcional, para evidencia)
            try {
                if (MobileDriverManager.getDriver() != null) {
                    System.out.println("║  📸 Capturando screenshot de éxito...");
                    byte[] screenshot = ((TakesScreenshot) MobileDriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
                    scenario.attach(screenshot, "image/png", "Screenshot exitoso - " + scenario.getName());
                    System.out.println("║  ✅ Screenshot capturado y adjuntado al reporte");
                }
            } catch (Exception e) {
                System.err.println("║  ⚠️  No se pudo capturar el screenshot: " + e.getMessage());
            }
        }

        System.out.println("╚══════════════════════════════════════════════════════════════════════════╝\n");

        // Reiniciar la app para el siguiente escenario
        try {
            if (MobileDriverManager.getDriver() != null) {
                System.out.println("🔄 Reiniciando la aplicación para el siguiente escenario...");
                // Cerrar y reabrir la app usando InteractsWithApps
                ((InteractsWithApps) MobileDriverManager.getDriver()).terminateApp("com.saucelabs.mydemoapp.android");
                Thread.sleep(1000);
                ((InteractsWithApps) MobileDriverManager.getDriver()).activateApp("com.saucelabs.mydemoapp.android");
                Thread.sleep(2000); // Esperar a que la app reinicie
                System.out.println("✓ Aplicación reiniciada correctamente\n");
            }
        } catch (Exception e) {
            System.err.println("⚠️  Error al reiniciar la aplicación: " + e.getMessage());
            System.err.println("⚠️  Continuando con el siguiente escenario...");
        }
    }

    @AfterAll()
    public static void afterAll() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║              FINALIZANDO SUITE DE PRUEBAS MOBILE                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════╝\n");

        // Código para finalizar o AppiumDriver após cada teste
        MobileDriverManager.stopDriver();
    }
}
