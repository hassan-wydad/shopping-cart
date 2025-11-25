package main.java.com.myshop.Services;

import main.java.com.myshop.StrategiesRemise.IRemiseCategorie;
import main.java.com.myshop.Utils.Resultat;
import main.java.com.myshop.domain.Article;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service responsable du calcul du prix final d'un panier.
 *
 * Cette classe applique :
 *  - les remises propres à chaque catégorie d'article (via IRemiseCategorie)
 *  - la taxe de vente (taux configuré à la construction)
 *  - l'arrondi final des montants (2 décimales)
 *
 * Elle ne contient aucune logique de validation du panier : cette responsabilité
 * est déléguée à des classes dédiées (principe SRP).
 *
 * Points importants (SOLID) :
 *  - DIP : dépend de l'interface IRemiseCategorie, ce qui permet de changer la
 *    stratégie de remise sans modifier ce service.
 *  - OCP : ouvert à l'extension (nouvelles stratégies, taxes dynamiques...) mais
 *    fermé à la modification.
 *
 * Ce service se focalise uniquement sur la logique de calcul, ce qui améliore
 * la testabilité, la maintenabilité et la lisibilité du code.
 */
public class TarificationService {

    /** Taux de taxe de vente à appliquer (ex : 0.085 pour 8,5%). */
    private final BigDecimal taxeVente;

    /** Stratégie de remise (peut être changée sans modifier cette classe). */
    private final IRemiseCategorie remiseCategorie;

    /**
     * @param taxeVente taux de taxe à appliquer au sous-total
     * @param remiseCategorie stratégie permettant de récupérer la remise selon la catégorie
     */
    public TarificationService(BigDecimal taxeVente, IRemiseCategorie remiseCategorie) {
        this.taxeVente = taxeVente;
        this.remiseCategorie = remiseCategorie;
    }

    /**
     * Calcule le prix final après application :
     *  - du total brut
     *  - des remises catégorielles
     *  - de la taxe de vente
     *
     * Étapes :
     *  1) Calcul du prix total de chaque article (prix * quantité)
     *  2) Application de la remise spécifique à la catégorie
     *  3) Calcul du sous-total (somme des montants après remise)
     *  4) Calcul de la taxe
     *  5) Calcul du montant total
     *
     * Tous les montants sont arrondis à 2 décimales avec arrondi HALF_UP
     * (utilisé dans la majorité des applications e-commerce).
     *
     * @param articles liste des articles du panier
     * @return un objet Resultat contenant : sous-total, taxe, total final
     */
    public Resultat calculerPrix(List<Article> articles) {

        BigDecimal sousTotal = BigDecimal.ZERO;

        // 1) Calcul du montant après remise pour chaque article
        for (Article article : articles) {
            BigDecimal prixTotal = article.getPrixTotal(); // prix * quantité
            BigDecimal tauxRemise = remiseCategorie.getRemiseCategory(article.getCategorie());
            BigDecimal remise = prixTotal.multiply(tauxRemise);
            sousTotal = sousTotal.add(prixTotal.subtract(remise));
        }

        // 2) Sous-total arrondi à 2 décimales
        sousTotal = sousTotal.setScale(2, BigDecimal.ROUND_HALF_UP);

        // 3) Calcul de la taxe
        BigDecimal montantTaxe = sousTotal.multiply(taxeVente)
                .setScale(2, BigDecimal.ROUND_HALF_UP);

        // 4) Total final
        BigDecimal total = sousTotal.add(montantTaxe)
                .setScale(2, BigDecimal.ROUND_HALF_UP);

        return new Resultat(sousTotal, montantTaxe, total);
    }
}
