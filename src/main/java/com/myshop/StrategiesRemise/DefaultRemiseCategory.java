/**
 * Implémentation par défaut de la stratégie de remise.
 * <p>
 * Cette classe utilise directement les taux de remise définis dans l'enum Categorie.
 * Elle fournit un comportement simple et statique : chaque catégorie possède un taux fixe.
 * <p>
 * Elle sert d'implémentation par défaut du contrat IRemiseCategorie, mais peut être
 * remplacée plus tard par :
 * - une remise chargée depuis un fichier JSON
 * - une remise provenant d'une base de données
 * - une API externe
 * <p>
 * L'utilisation de cette classe garantit que le système reste flexible sans modifier
 * la logique métier du panier ou du service de tarification.
 */

package main.java.com.myshop.StrategiesRemise;

import main.java.com.myshop.enums.Categorie;

import java.math.BigDecimal;

public class DefaultRemiseCategory implements IRemiseCategorie {

    @Override
    public BigDecimal getRemiseCategory(Categorie categorie) {
        return categorie.getTauxRemise();
    }

}
