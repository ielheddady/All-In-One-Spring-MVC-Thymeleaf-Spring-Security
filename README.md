# All-In-One-Spring-MVC-Thymeleaf-Spring-Security
### Étape 1 
- Ajout du layout Thymeleaf.
- Intégration de Bootstrap.
- Affichage sous forme de tableau.
- Suppression d'un produit par formulaire POST.
-projet Spring Boot créé avec Maven et les dépendances du TP.
-entité Product (nom, prix, quantité) avec validation.
-interface ProductRepository qui étend JpaRepository.
### Vérification

Au démarrage, les trois produits sont affichés dans la console :

![Produits affichés dans la console](captures/console-produits.png)
### Étape 2 — Layout, Bootstrap et suppression

- Ajout du layout Thymeleaf.
- Intégration de Bootstrap.
- Affichage sous forme de tableau.
- Suppression d'un produit par formulaire POST.
### Étape 3 — Ajout et validation

- Formulaire d'ajout.
- Validation avec `@Valid` et `BindingResult`.
- Affichage des erreurs dans Thymeleaf.
- Enregistrement avec Spring Data JPA.
### Étape 4 — Recherche et modification

- Recherche par nom, sans distinction majuscule/minuscule.
- Formulaire de modification.
- Mise à jour des données existantes.
### Étape 5 — Sécurité

- Configuration d'une chaîne de filtres Spring Security.
- Page de connexion personnalisée.
- Compte de démonstration en mémoire.
- Protection des fonctionnalités.
- Déconnexion.