package main.java.com.myshop.enums;

import java.math.BigDecimal;

public enum Categorie {
    LIVRES(new BigDecimal("0.15")),
    ELECTRONIQUE(new BigDecimal("0.20")),
    BEAUTE(new BigDecimal("0.10"));

    private final BigDecimal tauxRemise;

    Categorie(BigDecimal tauxRemise) {
        this.tauxRemise = tauxRemise;
    }

    public BigDecimal getTauxRemise() {
        return tauxRemise;
    }

}
