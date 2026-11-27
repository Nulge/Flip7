import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test


class TestCarteBonusMultiplie {
    //Méthode EstCarteBonusMultiplie
    @Test
    fun Test_estUneCarteBonusMultiplie(){
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()

        assertFalse(plus.estCarteBonusMultiplie(), "Type non valide")
        assertTrue( mult.estCarteBonusMultiplie(), "Type valide")
        assertFalse(num.estCarteBonusMultiplie(), "Type non valide")
        assertFalse(stop.estCarteBonusMultiplie(), "Type non valide")
        assertFalse(chance.estCarteBonusMultiplie(), "Type non valide")
    }

    //Méthode Compareto
    @Test
    fun Test_Compareto() {
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        val suite = Carte3aLaSuite()
        val carte = CarteBonusMultiplie()

        assertEquals(carte.compareTo(chance), -1)
        assertEquals(carte.compareTo(plus), -1)
        assertEquals(carte.compareTo(mult), 0)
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
        val carte = CarteBonusMultiplie()

        assertEquals(carte.equals(chance), false)
        assertEquals(carte.equals(plus), false)
        assertEquals(carte.equals(mult), true)
        assertEquals(carte.equals(num), false)
        assertEquals(carte.equals(stop), false)
        assertEquals(carte.equals(suite), false)
    }

    //Méthode toString
    @Test
    fun test_ToString(){
        val carte = CarteBonusMultiplie()

        val res = carte.toString()

        assertEquals( "[Carte Bonus x2]",res) //  On vérifie qu'il contient bien la valeur souhaité


    }
}