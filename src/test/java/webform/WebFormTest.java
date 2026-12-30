package webform;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests automatisés de la page de démonstration « Web form » de Selenium.
 * Chaque test ouvre un Chrome sans fenêtre (headless), agit sur la page,
 * puis vérifie le résultat attendu.
 */
class WebFormTest {

    // Adresse de la page testée, écrite une seule fois pour tous les tests
    private static final String URL_FORMULAIRE = "https://www.selenium.dev/selenium/web/web-form.html";

    private WebDriver driver;

    @BeforeEach
    void ouvrirNavigateur() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");             // Chrome sans fenêtre
        options.addArguments("--window-size=1920,1080");    // écran de taille classique
        driver = new ChromeDriver(options);
    }

    @AfterEach
    void fermerNavigateur() {
        if (driver != null) {    // seulement si Chrome a bien démarré
            driver.quit();
        }
    }

    // ===== Page et titres =====

    @Test
    @DisplayName("Accepte : la page du formulaire a le bon titre d'onglet")
    void accepteTitrePage() {
        driver.get(URL_FORMULAIRE);

        String titre = driver.getTitle();

        assertEquals("Web form", titre);
    }

    @Test
    @DisplayName("Accepte : le grand titre affiche Web form")
    void accepteGrandTitre() {
        driver.get(URL_FORMULAIRE);
        WebElement grandTitre = driver.findElement(By.tagName("h1"));

        String texteTitre = grandTitre.getText();

        assertEquals("Web form", texteTitre);
    }

    @Test
    @DisplayName("Accepte : le grand titre est trouvé par son texte (XPath)")
    void accepteGrandTitreParXpath() {
        driver.get(URL_FORMULAIRE);

        WebElement grandTitre = driver.findElement(By.xpath("//h1[text()='Web form']"));

        assertTrue(grandTitre.isDisplayed());
    }

    // ===== Champs de saisie =====

    @Test
    @DisplayName("Accepte : on peut écrire dans le champ texte")
    void accepteEcritureChampTexte() {
        driver.get(URL_FORMULAIRE);
        WebElement champTexte = driver.findElement(By.id("my-text-id"));

        champTexte.sendKeys("Bonjour");

        String texteLu = champTexte.getDomProperty("value");
        assertEquals("Bonjour", texteLu);
    }

    @Test
    @DisplayName("Accepte : on peut écrire dans le mot de passe trouvé par XPath")
    void accepteEcritureMotDePasseParXpath() {
        driver.get(URL_FORMULAIRE);
        WebElement champMotDePasse = driver.findElement(By.xpath("//input[@name='my-password']"));

        champMotDePasse.sendKeys("Test XPath");

        String texteLu = champMotDePasse.getDomProperty("value");
        assertEquals("Test XPath", texteLu);
    }

    @Test
    @DisplayName("Accepte : on peut écrire dans le mot de passe trouvé par CSS")
    void accepteEcritureMotDePasseParCss() {
        driver.get(URL_FORMULAIRE);
        WebElement champMotDePasse = driver.findElement(By.cssSelector("input[name='my-password']"));

        champMotDePasse.sendKeys("Test Css");

        String texteLu = champMotDePasse.getDomProperty("value");
        assertEquals("Test Css", texteLu);
    }

    // ===== Cases à cocher, boutons radio et menu déroulant =====

    @Test
    @DisplayName("Accepte : on peut cocher la deuxième case")
    void accepteCocherCase2() {
        driver.get(URL_FORMULAIRE);
        WebElement case2 = driver.findElement(By.id("my-check-2"));

        case2.click();

        assertTrue(case2.isSelected());
    }

    @Test
    @DisplayName("Accepte : choisir le radio 2 décoche le radio 1")
    void accepteChoisirRadio2() {
        driver.get(URL_FORMULAIRE);
        WebElement radio1 = driver.findElement(By.id("my-radio-1"));
        WebElement radio2 = driver.findElement(By.id("my-radio-2"));

        radio2.click();

        assertFalse(radio1.isSelected());
        assertTrue(radio2.isSelected());
    }

    @Test
    @DisplayName("Accepte : à l'ouverture, le menu affiche l'option par défaut")
    void accepteMenuEtatInitial() {
        driver.get(URL_FORMULAIRE);
        Select menu = new Select(driver.findElement(By.name("my-select")));

        String optionAffichee = menu.getFirstSelectedOption().getText();

        assertEquals("Open this select menu", optionAffichee);
    }

    @Test
    @DisplayName("Accepte : on peut choisir Three dans le menu")
    void accepteChoisirThree() {
        driver.get(URL_FORMULAIRE);
        Select menu = new Select(driver.findElement(By.name("my-select")));

        menu.selectByVisibleText("Three");

        String optionChoisie = menu.getFirstSelectedOption().getText();
        assertEquals("Three", optionChoisie);
    }

    // ===== Bouton et envoi du formulaire =====

    @Test
    @DisplayName("Accepte : le bouton trouvé par CSS affiche Submit")
    void accepteTexteBoutonParCss() {
        driver.get(URL_FORMULAIRE);
        WebElement bouton = driver.findElement(By.cssSelector("button[type='submit']"));

        String texteBouton = bouton.getText();

        assertEquals("Submit", texteBouton);
    }

    @Test
    @DisplayName("Refuse : aucun bouton Cancel sur la page")
    void refuseBoutonCancelInexistant() {
        driver.get(URL_FORMULAIRE);

        assertThrows(NoSuchElementException.class,
                () -> driver.findElement(By.xpath("//button[text()='Cancel']")));
    }

    @Test
    @DisplayName("Refuse : pas de message de confirmation avant l'envoi")
    void refuseMessageAvantEnvoi() {
        driver.get(URL_FORMULAIRE);

        assertThrows(NoSuchElementException.class,
                () -> driver.findElement(By.id("message")));
    }

    @Test
    @DisplayName("Accepte : après envoi, le message de confirmation s'affiche")
    void accepteMessageConfirmation() {
        driver.get(URL_FORMULAIRE);
        WebElement boutonEnvoyer = driver.findElement(By.tagName("button"));

        boutonEnvoyer.click();

        WebDriverWait attente = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement message = attente.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        assertEquals("Received!", message.getText());
    }

    // ===== Parcours complet =====

    @Test
    @DisplayName("Accepte : un utilisateur remplit tout le formulaire, l'envoie et voit la confirmation")
    void accepteParcoursCompletFormulaire() {
        driver.get(URL_FORMULAIRE);

        // Champ texte
        WebElement champTexte = driver.findElement(By.id("my-text-id"));
        champTexte.sendKeys("Jean");
        assertEquals("Jean", champTexte.getDomProperty("value"));

        // Mot de passe
        WebElement champMotDePasse = driver.findElement(By.name("my-password"));
        champMotDePasse.sendKeys("Secret123");
        assertEquals("Secret123", champMotDePasse.getDomProperty("value"));

        // Zone de texte
        WebElement zoneTexte = driver.findElement(By.name("my-textarea"));
        zoneTexte.sendKeys("Mon premier parcours");
        assertEquals("Mon premier parcours", zoneTexte.getDomProperty("value"));

        // Menu déroulant
        Select menu = new Select(driver.findElement(By.name("my-select")));
        menu.selectByVisibleText("Two");
        assertEquals("Two", menu.getFirstSelectedOption().getText());

        // Case à cocher
        WebElement case2 = driver.findElement(By.id("my-check-2"));
        case2.click();
        assertTrue(case2.isSelected());

        // Envoi (le bouton est lu AVANT le clic : après, il appartient à l'ancienne page)
        WebElement boutonEnvoyer = driver.findElement(By.cssSelector("button[type='submit']"));
        assertEquals("Submit", boutonEnvoyer.getText());
        boutonEnvoyer.click();

        // Confirmation sur la page suivante
        WebDriverWait attente = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement message = attente.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        assertEquals("Received!", message.getText());
    }

    // ===== Page Object Model =====

    @Test
    @DisplayName("Accepte : on peut écrire dans le champ texte (via WebFormPage)")
    void accepteEcritureChampTexteAvecPage() {
        WebFormPage page = new WebFormPage(driver);   // on embauche le concierge

        page.ouvrir();
        page.ecrireTexte("Bonjour");

        assertEquals("Bonjour", page.lireTexte());     // le test reste l'arbitre
    }

    @Test
    @DisplayName("Accepte : on peut écrire dans le mot de passe (via WebFormPage)")
    void accepteEcritureMotDePasseAvecPage() {
        WebFormPage page = new WebFormPage(driver);   // on embauche le concierge

        page.ouvrir();
        page.ecrireMotDePasse("Secret123");

        assertEquals("Secret123", page.lireMotDePasse());     // le test reste l'arbitre
    }

    @Test
    @DisplayName("Accepte : on peut cocher la deuxième case (via WebFormPage)")
    void accepteCocherCase2AvecPage() {
        WebFormPage page = new WebFormPage(driver);

        page.ouvrir();
        page.cliquerCase2();

        assertTrue(page.estCase2Cochee());
    }

    @Test
    @DisplayName("Accepte : choisir le radio 2 décoche le radio 1 (via WebFormPage)")
    void accepteChoisirRadio2AvecPage() {
        WebFormPage page = new WebFormPage(driver);

        page.ouvrir();
        page.cliquerRadio2();

        assertFalse(page.estRadio1Choisi());   // le radio 1 ne doit PAS être choisi
        assertTrue(page.estRadio2Choisi());    // le radio 2 doit être choisi
    }

    @Test
    @DisplayName("Accepte : on peut choisir Three dans le menu (via WebFormPage)")
    void accepteChoisirThreeAvecPage() {
        WebFormPage page = new WebFormPage(driver);

        page.ouvrir();
        page.choisirDansMenu("Three");

        assertEquals("Three", page.lireOptionChoisie());
    }

    @Test
    @DisplayName("Accepte : à l'ouverture, le menu affiche l'option par défaut (via WebFormPage)")
    void accepteMenuEtatInitialAvecPage() {
        WebFormPage page = new WebFormPage(driver);

        page.ouvrir();

        assertEquals("Open this select menu", page.lireOptionChoisie());
    }

    @Test
    @DisplayName("Accepte : après envoi, le message de confirmation s'affiche (via WebFormPage)")
    void accepteMessageConfirmationAvecPage() {
        WebFormPage page = new WebFormPage(driver);

        page.ouvrir();
        page.envoyer();

        assertEquals("Received!", page.lireMessageConfirmation());
    }

    @Test
    @DisplayName("Accepte : un utilisateur remplit le formulaire, l'envoie et voit la confirmation (via WebFormPage)")
    void accepteParcoursCompletAvecPage() {
        WebFormPage page = new WebFormPage(driver);

        page.ouvrir();
        page.ecrireTexte("Jean");
        page.ecrireMotDePasse("Secret123");
        page.choisirDansMenu("Two");
        page.cliquerCase2();
        page.envoyer();

        assertEquals("Received!", page.lireMessageConfirmation());
    }
}
