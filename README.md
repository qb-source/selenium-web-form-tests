# Selenium Web Form Tests

Tests automatisés d'interface web, écrits en **Java** avec **Selenium WebDriver** et **JUnit 5**.

Le projet teste la page de démonstration officielle de Selenium, [Web form](https://www.selenium.dev/selenium/web/web-form.html) : saisie dans des champs, cases à cocher, boutons radio, menu déroulant, envoi du formulaire et message de confirmation.

## Ce qui est testé

16 tests, rangés par sujet :

| Sujet | Exemples de vérifications |
| --- | --- |
| Page et titres | titre de l'onglet, grand titre affiché |
| Champs de saisie | écrire dans un champ texte et un mot de passe, puis relire la valeur |
| Cases, radios et menu | cocher une case, choisir un bouton radio (l'autre se décoche), choisir une option, état initial du menu |
| Bouton et envoi | texte du bouton, absence d'un bouton inexistant, pas de confirmation avant l'envoi, message « Received! » après l'envoi |
| Parcours complet | un utilisateur remplit tout le formulaire, l'envoie et voit la confirmation |

Chaque test suit la même structure : **préparer → agir → vérifier**. Les tests sont nommés « Accepte… » (le comportement attendu fonctionne) ou « Refuse… » (ce qui ne doit pas arriver n'arrive pas).

## Notions mises en pratique

- Localisateurs : `By.id`, `By.name`, `By.tagName`, `By.cssSelector`, `By.xpath` (par attribut et par texte)
- Actions : `sendKeys`, `click`, classe `Select` pour les menus déroulants
- Lectures : `getText`, `getDomProperty("value")`, `isSelected`, `isDisplayed`
- Attentes explicites avec `WebDriverWait` (au lieu de pauses fixes) pour des tests stables
- Tests négatifs avec `assertThrows` et `NoSuchElementException`
- Chrome en mode **headless** avec une taille de fenêtre fixe (1920 × 1080)
- Un navigateur neuf pour chaque test (`@BeforeEach` / `@AfterEach`), pour des tests indépendants

## Technologies

- Java 25
- Selenium 4.51
- JUnit 5
- Maven
- Google Chrome (le pilote est géré automatiquement par Selenium Manager)

## Lancer les tests

Prérequis : Java 25, Maven et Google Chrome installés.

```bash
git clone https://github.com/qb-source/selenium-web-form-tests.git
cd selenium-web-form-tests
mvn clean test
```

Lancer un seul test :

```bash
mvn test -Dtest=WebFormTest#accepteParcoursCompletFormulaire
```

## Structure

```
selenium-web-form-tests
├── pom.xml
└── src
    └── test
        └── java
            └── webform
                └── WebFormTest.java
```

## Prochaines étapes

- Réorganiser les tests avec le modèle **Page Object Model**
- Tests paramétrés (`@ParameterizedTest`)
- Captures d'écran automatiques en cas d'échec
