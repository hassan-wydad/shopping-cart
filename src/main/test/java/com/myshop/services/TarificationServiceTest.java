package main.test.java.com.myshop.services;

import main.java.com.myshop.Services.TarificationService;
import main.java.com.myshop.StrategiesRemise.DefaultRemiseCategory;
import main.java.com.myshop.StrategiesRemise.IRemiseCategorie;
import main.java.com.myshop.Utils.Resultat;
import main.java.com.myshop.domain.Article;
import main.java.com.myshop.enums.Categorie;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TarificationServiceTest {

    @Test
    void calculerPrix_should_apply_discounts_before_tax() {
        // taxe 8.5%
        BigDecimal taxe = new BigDecimal("0.085");
        IRemiseCategorie remise = new DefaultRemiseCategory();

        TarificationService service = new TarificationService(taxe, remise);

        List<Article> articles = List.of(
                new Article("Laptop", new BigDecimal("1000.00"), 1, Categorie.ELECTRONIQUE), // 20% remise -> 800.00
                new Article("Livre", new BigDecimal("20.00"), 3, Categorie.LIVRES),         // 15% remise -> 51.00
                new Article("Crème", new BigDecimal("15.00"), 2, Categorie.BEAUTE)          // 10% remise -> 27.00
        );

        Resultat r = service.calculerPrix(articles);

        // Sous-total après remises:
        // Electronique: 1000 * 1 = 1000 -20% = 800
        // Livres: 20*3=60 -15% = 51
        // Beauté: 15*2=30 -10% = 27
        // subtotal = 878.00
        assertEquals(new BigDecimal("878.00"), r.sousTotal());

        // taxe = 878 * 0.085 = 74.63
        assertEquals(new BigDecimal("74.63"), r.taxe());

        // total = 952.63
        assertEquals(new BigDecimal("952.63"), r.total());
    }
}
