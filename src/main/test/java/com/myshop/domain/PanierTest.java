package main.test.java.com.myshop.domain;

import main.java.com.myshop.Services.TarificationService;
import main.java.com.myshop.StrategiesRemise.DefaultRemiseCategory;
import main.java.com.myshop.Utils.Resultat;
import main.java.com.myshop.domain.Article;
import main.java.com.myshop.domain.Panier;
import main.java.com.myshop.enums.Categorie;
import main.java.com.myshop.validation.MinDifferentCategoriesValidation;
import main.java.com.myshop.validation.PanierValidation;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PanierTest {

    @Test
    void calculerTotal_should_validate_then_price() {
        PanierValidation validator = new MinDifferentCategoriesValidation(3);
        TarificationService pricing = new TarificationService(
                new BigDecimal("0.085"),
                new DefaultRemiseCategory()
        );

        Panier panier = new Panier(validator, pricing);
        panier.add(new Article("Livre", new BigDecimal("10.00"), 1, Categorie.LIVRES));
        panier.add(new Article("Phone", new BigDecimal("100.00"), 1, Categorie.ELECTRONIQUE));
        panier.add(new Article("Crème", new BigDecimal("5.00"), 1, Categorie.BEAUTE));

        Resultat r = panier.calculerTotal();

        assertNotNull(r);
        assertTrue(r.total().compareTo(BigDecimal.ZERO) > 0);
    }

    @Test
    void calculerTotal_should_throw_if_validation_fails() {
        PanierValidation validator = new MinDifferentCategoriesValidation(3);
        TarificationService pricing = new TarificationService(
                new BigDecimal("0.085"),
                new DefaultRemiseCategory()
        );

        Panier panier = new Panier(validator, pricing);
        panier.add(new Article("Livre", new BigDecimal("10.00"), 1, Categorie.LIVRES));
        panier.add(new Article("Autre livre", new BigDecimal("12.00"), 1, Categorie.LIVRES));
        panier.add(new Article("Phone", new BigDecimal("100.00"), 1, Categorie.ELECTRONIQUE));

        assertThrows(IllegalArgumentException.class, panier::calculerTotal);
    }
}
