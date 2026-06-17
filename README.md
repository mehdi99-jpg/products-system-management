# Activité Pratique N°3 : Système de Gestion des Produits
**Auteur :** HYNDI ELMEHDI  
**Technologies :** Spring Boot, Spring Data JPA, Thymeleaf, Spring Security, Bootstrap.

---

## 1. Présentation du Projet
L'objectif de cette activité est de concevoir et réaliser une application Web JEE complète pour la gestion d'un catalogue de produits. L'accent est mis sur l'architecture MVC, la persistance des données, la validation des formulaires et la sécurisation des accès.

---

## 2. Architecture Technique
### Dépendances et Configuration
Le projet est configuré via Maven (`pom.xml`) avec les modules essentiels :
- **Spring Data JPA & H2/MySQL :** Pour la persistance.
- **Thymeleaf & Layout Dialect :** Pour le moteur de template et la réutilisation des composants UI.
- **Spring Security :** Pour l'authentification et l'autorisation.
- **WebJars (Bootstrap 5) :** Pour une interface moderne et responsive, gérée localement.

---

## 3. Réalisation de la Couche Accès aux Données
### Entité JPA `Product`
Création d'une entité robuste utilisant **Lombok** (`@Data`, `@Builder`) et **Jakarta Validation** (`@Size`, `@Min`, `@NotEmpty`).
- **Validation :** Prix minimum de 0.1, nom entre 4 et 40 caractères.

### ProductRepository
Interface basée sur `JpaRepository` permettant d'exécuter des opérations CRUD sans écrire de SQL.

---

## 4. Initialisation des Données
Utilisation d'un `CommandLineRunner` pour alimenter la base de données H2 au démarrage avec des produits de test (Computer, Printer, Smartphone).
- **Vérification :** Visualisation des données via la console H2.

![H2 Console Database](snapshots/products-in-h2db-console.png)

---

## 5. Couche Web et Templating
### Master Layout (`layout-1.html`)
Mise en place d'un template maître contenant la barre de navigation (Navbar) et le footer, utilisé par toutes les autres pages.
- **Dynamisme :** Affichage du nom de l'utilisateur connecté et lien de déconnexion.

![Products with Layout](snapshots/products-with-layout.png)

### Affichage des Produits
Une page responsive listant les produits avec des options de gestion pour les administrateurs.

![Products Page](snapshots/products-page.png)

---

## 6. Gestion des Produits (CRUD)
### Ajout et Validation
Un formulaire dédié à l'ajout de nouveaux produits, intégrant la gestion des erreurs de validation côté serveur.

![Add Product Form](snapshots/add-new-product-form.png)

### Suppression Sécurisée
La suppression est implémentée via une requête **POST** protégée par un token **CSRF** pour prévenir les attaques de type Cross-Site Request Forgery.

---

## 7. Sécurité Applicative
### Authentification Personnalisée
Remplacement de la page de login par défaut par une interface personnalisée et responsive.

![Login Page](snapshots/login-page.png)

### Autorisation par Rôle (`@PreAuthorize`)
Mise en place d'une sécurité granulaire au niveau des méthodes du contrôleur :
- **Rôle USER :** Consultation de la liste (`/user/index`).
- **Rôle ADMIN :** Ajout, Modification et Suppression (`/admin/**`).

### Gestion des Accès Interdits (403 Forbidden)
En cas de tentative d'accès non autorisé, l'utilisateur est redirigé vers une page d'erreur personnalisée.

![Unauthorized Access](snapshots/unauthorized-access.png)

---

## 8. Conclusion
Cette activité a permis de maîtriser l'intégration de Spring Security avec Thymeleaf, de mettre en œuvre des patterns de conception sécurisés (POST for Delete, CSRF) et de structurer une application Web Java moderne et évolutive.

---
*Réalisé par HYNDI ELMEHDI - 2026*
