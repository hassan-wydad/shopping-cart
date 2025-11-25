/**
 * Validation qui impose un nombre minimal de catégories distinctes dans le panier.
 * <p>
 * Cette classe implémente le contrat PanierValidation et représente une règle
 * métier spécifique : garantir que le panier contient au moins X catégories
 * différentes.
 * <p>
 * Rôle :
 * - Empêcher les commandes trop homogènes (par exemple pour des promotions spéciales)
 * - Appliquer une contrainte métier configurable (minCategories)
 * <p>
 * Points importants (SOLID) :
 * - SRP : une seule responsabilité → vérifier le nombre de catégories distinctes
 * - OCP : d'autres règles peuvent être ajoutées sans modifier cette classe
 * - DIP : utilisée via l'interface PanierValidation, donc interchangeable
 * <p>
 * Cette classe peut facilement être remplacée par d'autres validations (prix minimum,
 * quantité maximale, produits interdits, etc.) simplement en ajoutant d'autres
 * implémentations de PanierValidation.
 */
package main.java.com.myshop.validation;

import main.java.com.myshop.domain.Article;

import java.util.List;
import java.util.stream.Collectors;

public class MinDifferentCategoriesValidation implements PanierValidation {
    private final int minCategories;

    public MinDifferentCategoriesValidation(int minCategories) {
        this.minCategories = minCategories;
    }

    @Override
    public void valider(List<Article> articles) {
        long diff = articles.stream().map(Article::getCategorie).collect(Collectors.toSet()).size();
        if (diff < minCategories) {
            throw new IllegalArgumentException("Panier doit contenir au moins " + minCategories + "catégories distinctes, mais seulement " + diff + "ont été trouvés");
        }

    }
}
