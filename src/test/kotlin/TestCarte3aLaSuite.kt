import org.junit.jupiter.api.Test
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import org.junit.jupiter.api.Assertions.*


class TestCarte3aLaSuite {
    val carte = Carte3aLaSuite()

    @Test
    fun estCarte_1() {
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        assertEquals(chance.estCarte3aLaSuite(), false)
        assertEquals(plus.estCarte3aLaSuite(), false)
        assertEquals(mult.estCarte3aLaSuite(), false)
        assertEquals(num.estCarte3aLaSuite(), false)
        assertEquals(stop.estCarte3aLaSuite(), false)
        assertEquals(carte.estCarte3aLaSuite(), true)
    }

    @Test
    fun testEquals_1(){
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        assertEquals(carte.equals(chance), false)
        assertEquals(carte.equals(plus), false)
        assertEquals(carte.equals(mult), false)
        assertEquals(carte.equals(num), false)
        assertEquals(carte.equals(stop), false)
        assertEquals(carte.equals(Carte3aLaSuite()), true)
    }

    @Test
    fun testCompareTo_1(){
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        assertEquals(carte.compareTo(chance), 1)
        assertEquals(carte.compareTo(plus), 1)
        assertEquals(carte.compareTo(mult), 1)
        assertEquals(carte.compareTo(num), 1)
        assertEquals(carte.compareTo(stop), -1)
        assertEquals(carte.compareTo(Carte3aLaSuite()), 0)
    }

    @Test
    fun CT1_toString() {
        assertEquals("[Carte 3 à la suite]", carte.toString())
    }


}




