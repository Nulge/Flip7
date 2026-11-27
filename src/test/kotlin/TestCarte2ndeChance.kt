
import org.junit.jupiter.api.Test
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import org.junit.jupiter.api.Assertions.*


class TestCarte2ndeChance {
    val carte = Carte2ndeChance()

    @Test
    fun estCarte_1() {
        val suite = Carte3aLaSuite()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        assertEquals(suite.estCarte2ndeChance(), false)
        assertEquals(plus.estCarte2ndeChance(), false)
        assertEquals(mult.estCarte2ndeChance(), false)
        assertEquals(num.estCarte2ndeChance(), false)
        assertEquals(stop.estCarte2ndeChance(), false)
        assertEquals(carte.estCarte2ndeChance(), true)
    }

    @Test
    fun testEquals_1(){
        val suite = Carte3aLaSuite()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        assertEquals(carte.equals(suite), false)
        assertEquals(carte.equals(plus), false)
        assertEquals(carte.equals(mult), false)
        assertEquals(carte.equals(num), false)
        assertEquals(carte.equals(stop), false)
        assertEquals(carte.equals(Carte2ndeChance()), true)
    }

    @Test
    fun testCompareTo_1(){
        val suite = Carte3aLaSuite()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val stop = CarteStop()
        assertEquals(carte.compareTo(suite), -1)
        assertEquals(carte.compareTo(plus), 1)
        assertEquals(carte.compareTo(mult), 1)
        assertEquals(carte.compareTo(num), 1)
        assertEquals(carte.compareTo(stop), -1)
        assertEquals(carte.compareTo(Carte2ndeChance()), 0)
    }


    @Test
    fun CT1_toString() {
        assertEquals("[Carte 2nde chance]", carte.toString())
    }


}