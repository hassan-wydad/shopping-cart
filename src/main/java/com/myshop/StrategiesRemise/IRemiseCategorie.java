/**
 * Interface représentant une stratégie de calcul des remises.
 * <p>
 * Cette abstraction permet de séparer la logique de remise du reste du code,
 * notamment du service de tarification. Elle facilite également :
 * - l'évolution des règles marketing (remises dynamiques, remises saisonnières, etc.)
 * - le remplacement de la logique sans modifier le cœur de l'application
 * - l'ajout de nouvelles stratégies (JSON, base de données, API externe...)
 * <p>
 * Grâce à cette interface, le système respecte les principes SOLID,
 * en particulier OCP (ouvert à l'extension) et DIP (dépendance aux abstractions).
 */

package main.java.com.myshop.StrategiesRemise;

import main.java.com.myshop.enums.Categorie;

import java.math.BigDecimal;

public interface IRemiseCategorie {
    BigDecimal getRemiseCategory(Categorie categorie);
}
