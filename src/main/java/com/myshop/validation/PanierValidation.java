/**
 * Interface représentant une règle de validation du panier.
 * <p>
 * Cette abstraction permet d'appliquer différentes validations métier sur le panier,
 * sans coupler directement ces règles à la classe Panier.
 * <p>
 * Avantages :
 * - Facilite l'ajout de nouvelles règles de validation sans modifier le panier (OCP)
 * - Permet de combiner ou remplacer les validations selon les besoins métier
 * - Sépare clairement la responsabilité de "vérifier" du reste du traitement (SRP)
 * <p>
 * En utilisant cette interface, le panier dépend d'une abstraction (DIP),
 * et non d'une implémentation concrète.
 */

package main.java.com.myshop.validation;

import main.java.com.myshop.domain.Article;

import java.util.List;

public interface PanierValidation {
    void valider(List<Article> articles);
}
