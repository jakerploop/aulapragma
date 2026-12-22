package pe.edu.iesptecnojuliaca.aulapragma.webdriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

/**
 * Semana 07 · Selenium WebDriver con navegadores reales en modo headless.
 * Recorre la portada, el catálogo y el detalle del curso en Chrome, Edge y Firefox.
 * Si el entorno no tiene algún navegador disponible, ese navegador se omite (assumption).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class NavegadorWebDriverTest {

    @LocalServerPort
    private int puerto;

    private String url(String ruta) {
        return "http://localhost:" + puerto + ruta;
    }

    private boolean probarNavegador(String navegador) {
        try {
            WebDriver d = abrir(navegador);
            d.quit();
            return true;
        } catch (Throwable ignorado) {
            return false;
        }
    }

    private List<String> navegadoresDisponibles() {
        List<String> disponibles = new ArrayList<>();
        for (String navegador : List.of("chrome", "edge", "firefox")) {
            if (probarNavegador(navegador)) {
                disponibles.add(navegador);
            }
        }
        return disponibles;
    }

    private WebDriver abrir(String navegador) {
        return switch (navegador) {
            case "chrome" -> new ChromeDriver(new ChromeOptions()
                    .addArguments("--headless=new", "--no-sandbox", "--disable-gpu", "--window-size=1280,900"));
            case "edge" -> new EdgeDriver(new EdgeOptions()
                    .addArguments("--headless=new", "--no-sandbox", "--disable-gpu", "--window-size=1280,900"));
            default -> new FirefoxDriver(new FirefoxOptions().addArguments("-headless", "--width=1280", "--height=900"));
        };
    }

    @Test
    @DisplayName("Cross browser: portada, catálogo y detalle funcionan en Chrome, Edge o Firefox")
    void flujoBasicoEnNavegadoresReales() {
        List<String> navegadores = navegadoresDisponibles();
        assumeTrue(!navegadores.isEmpty(), "No hay navegadores disponibles para WebDriver en este entorno");

        for (String nombre : navegadores) {
            WebDriver driver = abrir(nombre);
            try {
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
                driver.get(url("/"));
                assertTrue(driver.getTitle().contains("AulaPragma"), nombre + ": título de portada");

                driver.get(url("/cursos?q=java&nivel=Principiante"));
                assertEquals("Catálogo de cursos", driver.findElement(By.tagName("h1")).getText(), nombre + ": h1 del catálogo");
                assertTrue(driver.findElements(By.cssSelector(".tarjeta-curso")).size() >= 1, nombre + ": resultados del filtro");

                assertTrue(driver.findElement(By.cssSelector(".rejilla-cursos .tarjeta-curso a.boton"))
                        .getAttribute("href").endsWith("/cursos/1"), nombre + ": enlace al detalle");

                driver.get(url("/cursos/1"));
                assertEquals("Java desde cero", driver.findElement(By.tagName("h1")).getText(), nombre + ": h1 del detalle");
                assertTrue(driver.getTitle().contains("Java desde cero"), nombre + ": título del detalle");
            } finally {
                driver.quit();
            }
        }
    }
}
