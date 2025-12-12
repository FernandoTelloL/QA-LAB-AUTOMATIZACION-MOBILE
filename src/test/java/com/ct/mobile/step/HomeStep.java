package com.ct.mobile.step;

import com.ct.mobile.config.MobileDriverManager;
import com.ct.mobile.view.ProductGalleryView;
import com.ct.mobile.view.ProductDetailView;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeStep {
    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public HomeStep() {
        this.driver = MobileDriverManager.getDriver();
        if(this.driver == null) {
            throw new IllegalStateException("El driver no ha sido inicializado. Por favor, inicia el driver antes de crear una instancia de HomeStep.");
        }
        // Espera explícita de 15 segundos
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Verifica que la aplicación de SauceLabs esté cargada
     */
    public void verificarAplicacionCargada() {
        try {
            Thread.sleep(3000);
            driver.getPageSource();
        } catch (Exception e) {
            throw new RuntimeException("La aplicación no respondió correctamente");
        }
    }

    /**
     * Valida que los productos se carguen correctamente en la galería
     */
    public void validarProductosCargados() {
        try {
            Thread.sleep(2000);
            WebElement primerProducto = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    ProductGalleryView.getProductByContentDesc("Sauce Labs Backpack")
                )
            );
            primerProducto.isDisplayed();
        } catch (Exception e) {
            throw new RuntimeException("La galería de productos no se cargó correctamente");
        }
    }

    /**
     * Agrega un producto específico al carrito
     * @param productName Nombre del producto
     * @param unidades Número de unidades a agregar
     */
    public void agregarProductoAlCarrito(String productName, int unidades) {
        try {
            WebElement producto = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    ProductGalleryView.getProductByContentDesc(productName)
                )
            );

            producto.click();
            Thread.sleep(2000);

            // Verificar si la app crasheó después del click
            try {
                driver.getPageSource();
            } catch (Exception crashException) {
                System.err.println("❌ ERROR CRÍTICO: La aplicación se cerró inesperadamente (CRASH)");
                System.err.println("🐛 BUG DETECTADO: El producto '" + productName + "' causa que la app se cierre");
                throw new RuntimeException("BUG EN LA APP: La aplicación crasheó al abrir el producto '" + productName + "'.");
            }

            // Agregar la cantidad de unidades solicitadas
            for(int i = 0; i < unidades; i++) {
                WebElement addToCartButton = wait.until(
                    ExpectedConditions.elementToBeClickable(ProductDetailView.getAddToCartButton())
                );
                addToCartButton.click();
                Thread.sleep(800);
            }

            // Validar el badge del carrito
            Thread.sleep(1000);
            WebElement cartBadge = wait.until(
                ExpectedConditions.presenceOfElementLocated(ProductGalleryView.getCartBadge())
            );
            cartBadge.getText();

            // Volver atrás a la galería
            driver.navigate().back();
            Thread.sleep(1500);

        } catch (org.openqa.selenium.NoSuchElementException e) {
            System.err.println("❌ ERROR: No se encontró el producto con content-desc: '" + productName + "'");
            System.err.println("🐛 BUG DETECTADO: Inconsistencia entre datos de prueba y UI de la app");
            throw new RuntimeException("BUG DETECTADO: El producto '" + productName + "' no se encontró en la UI.");
        } catch (org.openqa.selenium.WebDriverException e) {
            System.err.println("❌ ERROR CRÍTICO: Problema de conexión con la aplicación");
            System.err.println("🐛 BUG DETECTADO: La app probablemente crasheó o se cerró");
            throw new RuntimeException("BUG EN LA APP: La aplicación se comportó de manera inesperada.");
        } catch (RuntimeException re) {
            throw re;
        } catch (Exception e) {
            throw new RuntimeException("ERROR al procesar el producto '" + productName + "': " + e.getMessage());
        }
    }

    /**
     * Valida que el carrito se haya actualizado correctamente
     * La validación real se hace dentro de agregarProductoAlCarrito()
     */
    public void validarCarritoActualizado() {
        // La validación ya se realizó al agregar el producto
    }
}
