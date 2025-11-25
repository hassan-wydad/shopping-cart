package main.test.java.com.myshop.validation;

import main.java.com.myshop.domain.Article;
import main.java.com.myshop.enums.Categorie;
import main.java.com.myshop.validation.MinDifferentCategoriesValidation;
import main.java.com.myshop.validation.PanierValidation;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MinDifferentCategoriesValidationTest {

    @Test
    void validate_should_pass_when_at_least_3_distinct_categories() {
        PanierValidation validator = new MinDifferentCategoriesValidation(3);

        List<Article> articles = List.of(
                new Article("Livre", new BigDecimal("10.00"), 1, Categorie.LIVRES),
                new Article("Phone", new BigDecimal("100.00"), 1, Categorie.ELECTRONIQUE),
                new Article("Cream", new BigDecimal("5.00"), 1, Categorie.BEAUTE)
        );

        assertDoesNotThrow(() -> validator.valider(articles));
    }

    @Test
    void validate_should_throw_when_less_than_3_categories() {
        PanierValidation validator = new MinDifferentCategoriesValidation(3);

        List<Article> articles = List.of(
                new Article("Livre", new BigDecimal("10.00"), 1, Categorie.LIVRES),
                new Article("Autre livre", new BigDecimal("12.00"), 1, Categorie.LIVRES),
                new Article("Phone", new BigDecimal("100.00"), 1, Categorie.ELECTRONIQUE)
        );

        assertThrows(IllegalArgumentException.class, () -> validator.valider(articles));
    }
}
