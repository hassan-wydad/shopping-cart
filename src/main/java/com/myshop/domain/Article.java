package main.java.com.myshop.domain;

import main.java.com.myshop.enums.Categorie;

import java.math.BigDecimal;

public class Article {
    private final String nom;
    private final BigDecimal prix;
    private int quantite;
    private final Categorie categorie;


    public Article(String nom, BigDecimal prix, int quantite, Categorie categorie) {
        if (quantite < 0) throw new IllegalArgumentException("quantité doit être positive");
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
        this.categorie = categorie;
    }

    public String getNom() {
        return nom;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    // Prix total = quantite*prix
    public BigDecimal getPrixTotal() {
        return prix.multiply(BigDecimal.valueOf(quantite));
    }
}
