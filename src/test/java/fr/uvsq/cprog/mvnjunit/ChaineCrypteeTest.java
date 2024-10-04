package fr.uvsq.cprog.mvnjunit;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class ChaineCrypteeTest {

  @Test  
  public void testChiffrementSimple() {
    ChaineCryptee chaine = ChaineCryptee.deEnClair("A", 3);
    assertEquals("D", chaine.crypte());
  }

  @Test
  public void testDechiffrementSimple() {
    ChaineCryptee chaine = ChaineCryptee.deCryptee("D", 3);
    assertEquals("A", chaine.decrypte());
  }

  @Test
   public void testChiffrementAvecEspaces() {
    ChaineCryptee chaine = ChaineCryptee.deEnClair("HELLO WORLD", 5);
    assertEquals("MJQQT BTWQI", chaine.crypte());
  }

  @Test
  public void testRetourAlphabet() {
    ChaineCryptee chaine = ChaineCryptee.deEnClair("Z", 1);
    assertEquals("A", chaine.crypte());
  }

  @Test
  public void testChaineVide() {
    ChaineCryptee chaine = ChaineCryptee.deEnClair("", 3);
    assertEquals("", chaine.crypte());
  }

  @Test
  public void testChiffrementAvecDecalageNegatif() {
    ChaineCryptee chaine = ChaineCryptee.deEnClair("HELLO", -2);
    assertEquals("FCJJM", chaine.crypte());
  }

  // Test de gestion des erreurs
  @Test(expected = IllegalArgumentException.class)
  public void testCaracteresNonValides() {
    ChaineCryptee chaine = ChaineCryptee.deEnClair("ABC1", 3); // Caractère non valide '1'
    chaine.crypte(); // Cela doit lancer IllegalArgumentException
  }
  
  @Test(expected = IllegalArgumentException.class)
  public void testChaineNull() {
    ChaineCryptee chaineNull = ChaineCryptee.deEnClair(null, 3); // chaine vide
    chaineNull.crypte(); // Cela doit lancer IllegalArgumentException
  }

}


