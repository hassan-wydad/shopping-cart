package main.java.com.myshop;

import main.java.com.myshop.Services.TarificationService;
import main.java.com.myshop.StrategiesRemise.DefaultRemiseCategory;
import main.java.com.myshop.StrategiesRemise.IRemiseCategorie;
import main.java.com.myshop.Utils.Resultat;
import main.java.com.myshop.domain.Article;
import main.java.com.myshop.domain.Panier;
import main.java.com.myshop.enums.Categorie;
import main.java.com.myshop.validation.MinDifferentCategoriesValidation;
import main.java.com.myshop.validation.PanierValidation;

import java.math.BigDecimal;


public class Main {
    public static void main(String[] args) {
        IRemiseCategorie remiseCategorie = new DefaultRemiseCategory();
        TarificationService tarificationService = new TarificationService(new BigDecimal("0.085"), remiseCategorie);
        PanierValidation panierValidation = new MinDifferentCategoriesValidation(3);
        Panier panier = new Panier(panierValidation, tarificationService);
        panier.add(new Article("PC", new BigDecimal(2500), 3, Categorie.ELECTRONIQUE));
        panier.add(new Article("Livre", new BigDecimal(25), 2, Categorie.LIVRES));
        panier.add(new Article("'Soins Visage'", new BigDecimal(150), 1, Categorie.BEAUTE));
        Resultat resultat = panier.calculerTotal();
        System.out.println("Le sous-total (avant taxe): " + resultat.sousTotal() + "$");
        System.out.println("Le montant de la taxe de vente : " + resultat.taxe() + "$");
        System.out.println("Le coût total (après taxe) : " + resultat.total() + "$");
    }
}