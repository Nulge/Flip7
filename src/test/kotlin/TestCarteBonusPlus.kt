import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.exceptions.CarteInvalideException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class TestCarteBonusPlus {

    //Méthode CarteBonusPlus
    @Test
    fun `Test des valeurs valides`() {
        var valeursValides = listOf(2,4,6,8,10)
        for (valeurs in valeursValides){
            val carte = CarteBonusPlus(valeurs)
            assert(valeurs == carte.valeur)
            // On parcours notre liste de valeurs valides afin de voir si elles sont correctes
        }

    }
    @Test
    fun `Test des valeurs impairs`() {
        val valeursimpairs = listOf(1,3,5,7,9)
        for (valeurs in valeursimpairs) {
            assertThrows<IllegalArgumentException>{CarteBonusPlus(valeurs)}
            // On parcours notre liste de valeurs impairs pour vérifier qu'elle retourne bien une exception
        }
    }
    @Test
    fun `Test des valeurs trop grande`() {
        val valeurtoobig = listOf(44, 54, 88)
        for (valeurs in valeurtoobig){
            assertThrows<IllegalArgumentException> { CarteBonusPlus(valeurs) }
            // On parcours notre liste de valeurs trop grande pour vérifer qu'elle retourne bien une exception
        }
    }
    @Test
    fun `Test des valeurs trop petite`() {
        val valeurtoomin = listOf(0, -44, -54, -88)
        for (valeurs in valeurtoomin){
            assertThrows<IllegalArgumentException> { CarteBonusPlus(valeurs) }
            // On parcours notre liste de valeurs trop petite pour vérifer qu'elle retourne bien une exception
        }
    }

    //Méthode EstCarteBonusPlus

    @Test
    fun Test_estrCarteBonusPlus() {
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()

        assertTrue(plus.estCarteBonusPlus(), "Type valide")
        assertFalse( mult.estCarteBonusPlus(), "Type non valide")
        assertFalse(num.estCarteBonusPlus(), "Type non valide")
        assertFalse(stop.estCarteBonusPlus(), "Type non valide")
        assertFalse(chance.estCarteBonusPlus(), "Type non valide")
    }




    //Méthode compareto
    @Test
    fun Test_Compareto() {
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        val suite = Carte3aLaSuite()
        val carte = CarteBonusPlus(2)

        assertEquals(carte.compareTo(chance), -1)
        assertEquals(carte.compareTo(plus), 0)
        assertEquals(carte.compareTo(mult), 1)
        assertEquals(carte.compareTo(num), 1)
        assertEquals(carte.compareTo(stop), -1)
        assertEquals(carte.compareTo(suite), -1)


    }
    //Méthode Equals
    @Test
    fun Test_Equals() {
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        val suite = Carte3aLaSuite()
        val carte = CarteBonusPlus(2)

        assertEquals(carte.equals(chance), false)
        assertEquals(carte.equals(plus), true)
        assertEquals(carte.equals(mult), false)
        assertEquals(carte.equals(num), false)
        assertEquals(carte.equals(stop), false )
        assertEquals(carte.equals(suite), false)


    }

    //Méthode toString
    @Test
    fun Test_toString() {
        val carte1 = CarteBonusPlus(10)
        val carte2 = CarteBonusPlus(2)

        val verif1 = carte1.toString()
        val verif2 = carte2.toString()

        assertEquals("[Carte Bonus +10]", verif1)
        assertEquals("[Carte Bonus +2]", verif2)

    }

}