package main.test.java.com.myshop.StrategiesRemise;

import main.java.com.myshop.StrategiesRemise.DefaultRemiseCategory;
import main.java.com.myshop.StrategiesRemise.IRemiseCategorie;
import main.java.com.myshop.enums.Categorie;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DefaultRemiseCategoryTest {

    @Test
    void getRemiseCategory_should_return_enum_rate() {
        IRemiseCategorie strategy = new DefaultRemiseCategory();

        assertEquals(new BigDecimal("0.15"), strategy.getRemiseCategory(Categorie.LIVRES));
        assertEquals(new BigDecimal("0.20"), strategy.getRemiseCategory(Categorie.ELECTRONIQUE));
        assertEquals(new BigDecimal("0.10"), strategy.getRemiseCategory(Categorie.BEAUTE));
    }
}
