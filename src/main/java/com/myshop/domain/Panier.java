package main.java.com.myshop.domain;


import main.java.com.myshop.Services.TarificationService;
import main.java.com.myshop.Utils.Resultat;
import main.java.com.myshop.validation.PanierValidation;

import java.util.ArrayList;
import java.util.List;

public class Panier {
    private final List<Article> articles = new ArrayList<>();
    private final PanierValidation panierValidation;
    private final TarificationService tarificationService;


    public Panier(PanierValidation panierValidation, TarificationService tarificationService) {
        this.panierValidation = panierValidation;
        this.tarificationService = tarificationService;
    }

    public void add(Article article){
        articles.add(article);
    }

    public Resultat calculerTotal(){
        panierValidation.valider(articles);
        return tarificationService.calculerPrix(articles);
    }
}
