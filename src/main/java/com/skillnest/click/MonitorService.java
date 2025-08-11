package com.skillnest.click;
 
import java.time.LocalDateTime;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import io.github.bonigarcia.wdm.WebDriverManager;
import jakarta.annotation.PostConstruct;

@Service
public class MonitorService {

    private WebDriver driver;
    private final String url = "https://learning-pro.skillnest.com/";  // Cambia por tu página

    @PostConstruct
    public void initDriver() {
        // Ruta a chromedriver (ajústala si es necesario)
        System.setProperty("webdriver.chrome.driver", "D:\\chromedriver.exe");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        try {
	        driver.get(url);
	        System.out.println("[" + LocalDateTime.now() + "] Página cargada inicialmente.");
	        
	     // 2. Esperar a que cargue el formulario (opcional pero recomendado)
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
	
	        // 3. Llenar el formulario y enviar (cambiar:username y password )
	        driver.findElement(By.id("username")).sendKeys("username");
	        driver.findElement(By.id("password")).sendKeys("password");
	        driver.findElement(By.id("loginbtn")).click();
	
	        // 4. Esperar redirección o validación
	        //wait.until(ExpectedConditions.urlContains("/my/courses.php"));
	        System.out.println("Login exitoso y sección cargada.");
	        
	        // 5. Entrar a una sección específica
	        //driver.findElement(By.linkText("Mis cursos")).click();
	        driver.navigate().to("https://learning-pro.skillnest.com/course/view.php?id=7");
	        
	        // 6. Modificar por una sección específica
	        driver.navigate().to("https://learning-pro.skillnest.com/mod/assign/view.php?id=1473");
         
	        
	
	    } catch (Exception e) {
	        System.err.println("Error durante login: " + e.getMessage());
	    }
        
    }

    @Scheduled(fixedRate = 30 * 60 * 1000) // Cada 30 minutos
    public void refrescarPagina() {
        try {
            driver.navigate().refresh();
            System.out.println("[" + LocalDateTime.now() + "] Página recargada.");
        } catch (Exception e) {
            System.err.println("Error al refrescar la página: " + e.getMessage());
        }
    }
}

