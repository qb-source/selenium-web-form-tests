package webform;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebFormPage {

    // L'adresse de la page
    private static final String URL = "https://www.selenium.dev/selenium/web/web-form.html";

    // La télécommande du navigateur, prêtée par le test
    private final WebDriver driver;

    // ===== Les adresses des boîtes, écrites UNE SEULE FOIS =====
    private final By champTexte = By.id("my-text-id");
    private final By champMotDePasse = By.name("my-password");
    private final By case2 = By.id("my-check-2");
    private final By radio1 = By.id("my-radio-1");
    private final By radio2 = By.id("my-radio-2");
    private final By menu = By.name("my-select");
    private final By boutonEnvoyer = By.cssSelector("button[type='submit']");
    private final By messageConfirmation = By.id("message");

    // Le constructeur : on "embauche" le concierge
    public WebFormPage(WebDriver driver) {
        this.driver = driver;
    }

    // ===== Actions =====

    // Ouvrir la page
    public void ouvrir() {
        driver.get(URL);
    }

    // Écrire dans le champ texte
    public void ecrireTexte(String texte) {
        driver.findElement(champTexte).sendKeys(texte);
    }

    // Écrire dans le champ mot de passe
    public void ecrireMotDePasse(String motDePasse) {
        driver.findElement(champMotDePasse).sendKeys(motDePasse);
    }

    // Cocher (ou décocher) la deuxième case
    public void cliquerCase2() {
        driver.findElement(case2).click();
    }

    // Choisir le radio 1
    public void cliquerRadio1() {
        driver.findElement(radio1).click();
    }

    // Choisir le radio 2
    public void cliquerRadio2() {
        driver.findElement(radio2).click();
    }

    // ===== Lectures =====

    // Ce qui est écrit dans le champ texte
    public String lireTexte() {
        return driver.findElement(champTexte).getDomProperty("value");
    }

    // Ce qui est écrit dans le champ mot de passe
    public String lireMotDePasse() {
        return driver.findElement(champMotDePasse).getDomProperty("value");
    }

    // La deuxième case est-elle cochée ?
    public boolean estCase2Cochee() {
        return driver.findElement(case2).isSelected();
    }

    // Le radio 1 est-il choisi ?
    public boolean estRadio1Choisi() {
        return driver.findElement(radio1).isSelected();
    }

    // Le radio 2 est-il choisi ?
    public boolean estRadio2Choisi() {
        return driver.findElement(radio2).isSelected();
    }

    // Action : choisir une option dans le menu, par son texte affiché
    public void choisirDansMenu(String option) {
        Select menuDeroulant = new Select(driver.findElement(menu));
        menuDeroulant.selectByVisibleText(option);
    }

    // Lecture : renvoyer le texte de l'option actuellement choisie
    public String lireOptionChoisie() {
        Select menuDeroulant = new Select(driver.findElement(menu));
        return menuDeroulant.getFirstSelectedOption().getText();
    }

    // Action : envoyer le formulaire
    public void envoyer() {
        driver.findElement(boutonEnvoyer).click();
    }

    // Lecture : attendre le message de confirmation (page suivante), puis renvoyer son texte
    public String lireMessageConfirmation() {
        WebDriverWait attente = new WebDriverWait(driver, Duration.ofSeconds(10));
        return attente.until(ExpectedConditions.visibilityOfElementLocated(messageConfirmation))
                      .getText();
    }
}
