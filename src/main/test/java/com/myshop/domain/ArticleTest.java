package main.test.java.com.myshop.domain;

import main.java.com.myshop.domain.Article;
import main.java.com.myshop.enums.Categorie;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ArticleTest {

    @Test
    void getPrixTotal_should_return_unitPrice_times_quantity() {
        Article a = new Article("Livre", new BigDecimal("19.99"), 3, Categorie.LIVRES);

        assertEquals(new BigDecimal("59.97"), a.getPrixTotal());
    }

    @Test
    void constructor_should_throw_if_quantity_negative() {
        assertThrows(IllegalArgumentException.class, () ->
                new Article("Test", new BigDecimal("10.00"), -1, Categorie.BEAUTE)
        );
    }
}