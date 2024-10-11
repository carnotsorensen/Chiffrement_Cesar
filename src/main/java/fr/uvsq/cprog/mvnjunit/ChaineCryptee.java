package fr.uvsq.cprog.mvnjunit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * La classe {@code ChaineCryptee} permet de chiffrer et de déchiffrer une chaîne de caractères 
 * en utilisant un chiffrement par décalage (chiffrement de César). Elle prend en charge uniquement 
 * les lettres majuscules de l'alphabet et les espaces.
 * 
 * <p>Le chiffrement est basé sur un décalage donné. Chaque lettre de la chaîne est décalée
 * d'un certain nombre de positions dans l'alphabet.</p>
 * 
 * <p>Pour créer une instance, utilisez les méthodes de classe {@link #deEnClair(String, int)} 
 * ou {@link #deCryptee(String, int)} pour éviter les ambiguïtés dans l'initialisation.</p>
 * 

 * @author uvsq22309034
 * @since 1.0
 */
public class ChaineCryptee {
  private String chaine;
  private int decalage;
  
  private static final Logger logger = LoggerFactory.getLogger(ChaineCryptee.class);


  /**
   * Constructeur privé pour la classe {@code ChaineCryptee}.
   * Cette méthode est utilisée pour empêcher la création directe d'instances,
   * forçant l'utilisation des méthodes {@link #deEnClair(String, int)} et 
   * {@link #deCryptee(String, int)}.
   *
   * @param chaine la chaîne de caractères à chiffrer ou déchiffrer
   * @param decalage le décalage utilisé pour le chiffrement ou le déchiffrement
   */
  private ChaineCryptee(String chaine, int decalage) {
    if (chaine == null) {
      throw new IllegalArgumentException("La chaîne ne peut pas être null.");
    }
    this.chaine = chaine;
    this.decalage = decalage;
  }

  /**
   * Constructeur privé pour la classe {@code ChaineCryptee}.
   * Cette méthode est utilisée pour empêcher la création directe d'instances,
   * forçant l'utilisation des méthodes {@link #deEnClair(String, int)} et 
   * {@link #deCryptee(String, int)}.
   *
   * @param chaine la chaîne de caractères à chiffrer ou déchiffrer
   * @param decalage le décalage utilisé pour le chiffrement ou le déchiffrement
   */
  public static ChaineCryptee deCryptee(String chaine, int decalage) {
    return new ChaineCryptee(chaine, decalage);
  }

  /**
   * Crée une instance de {@code ChaineCryptee} à partir d'une chaîne en clair.
  
  *
   * @param chaine la chaîne de caractères en clair
   * @param decalage le décalage à appliquer pour le chiffrement
   * @return une instance de {@code ChaineCryptee}
   */
  public static ChaineCryptee deEnClair(String chaine, int decalage) {
    ChaineCryptee chaineCryptee = new ChaineCryptee(chaine, decalage);
    return chaineCryptee;
  }

  /**
   * Retourne la chaîne de caractères en clair en appliquant le déchiffrement.
   
   *
   * @return la chaîne de caractères en clair
   */
  public String decrypte() {
    return crypte(-decalage);
  }

  /**
   * Retourne la chaîne de caractères chiffrée en appliquant le chiffrement.
*
   * @return la chaîne de caractères chiffrée
   */
  public String crypte() {
    return crypte(decalage);
  }
  /**
   * Méthode interne pour chiffrer ou déchiffrer une chaîne en fonction du décalage. 

   * @param decalage le décalage à appliquer (positif pour le chiffrement,
   *     négatif pour le déchiffrement) 
   *     
   * @return la chaîne de caractères après l'application du décalage
   */
  private String crypte(int decalage) {
    if (chaine == null) {
      throw new IllegalArgumentException("La chaîne ne peut pas être null.");
    }
    StringBuilder result = new StringBuilder();
    for (char c : chaine.toCharArray()) {
      result.append(decaleCaractere(c, decalage));
    }
    return result.toString();
  }
  /**
   * Décale un caractère donné d'un nombre de positions spécifié dans l'alphabet.
   * Seuls les lettres majuscules et les espaces sont acceptés.
   *
   * @param c le caractère à décaler
   * @param decalage le décalage à appliquer
   * @return le caractère décalé
   * @throws IllegalArgumentException si le caractère n'est pas une lettre majuscule ou un espace
   */
  
  private char decaleCaractere(char c, int decalage) {
    if (c == ' ') { 
      return ' ';
    }
    if (c < 'A' || c > 'Z') { 
      throw new IllegalArgumentException("Caractère non valide: " + c);
    }
    return (char) (((c - 'A' + decalage + 26) % 26) + 'A');
  }
  
//Méthode main pour démontrer les fonctionnalités
  public static void main(String[] args) {
      
   // Crée une chaîne en clair et la crypte
      ChaineCryptee chaineEnClair = ChaineCryptee.deEnClair("HELLO WORLD", 3);
      logger.info("Chaîne en clair : {}", chaineEnClair.chaine);
      logger.info("Chaîne cryptée : {}", chaineEnClair.crypte());

      // Crée une chaîne cryptée et la décrypte
      ChaineCryptee chaineCryptee = ChaineCryptee.deCryptee("MH VXLV XQH FKDLQH FUBSWHH", 3);
      logger.info("Chaîne cryptée : {}", chaineCryptee.chaine);
      logger.info("Chaîne décryptée : {}", chaineCryptee.decrypte());
  }

}

