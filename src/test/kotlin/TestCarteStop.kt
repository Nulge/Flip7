import org.junit.jupiter.api.Test
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import org.junit.jupiter.api.Assertions.*

class TestCarteStop {
    val carte = CarteStop()

    @Test
    fun estCarte_1() {
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val suite = Carte3aLaSuite()
        assertEquals(chance.estCarteStop(), false)
        assertEquals(plus.estCarteStop(), false)
        assertEquals(mult.estCarteStop(), false)
        assertEquals(num.estCarteStop(), false)
        assertEquals(suite.estCarteStop(), false)
        assertEquals(carte.estCarteStop(), true)
    }

    @Test
    fun testEquals_1(){
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val suite = Carte3aLaSuite()
        assertEquals(carte.equals(chance), false)
        assertEquals(carte.equals(plus), false)
        assertEquals(carte.equals(mult), false)
        assertEquals(carte.equals(num), false)
        assertEquals(carte.equals(suite), false)
        assertEquals(carte.equals(CarteStop()), true)
    }

    @Test
    fun testCompareTo_1(){
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val num = CarteNum(2)
        val suite = Carte3aLaSuite()
        assertEquals(carte.compareTo(chance), 1)
        assertEquals(carte.compareTo(plus), 1)
        assertEquals(carte.compareTo(mult), 1)
        assertEquals(carte.compareTo(num), 1)
        assertEquals(carte.compareTo(suite), 1)
        assertEquals(carte.compareTo(CarteStop()), 0)
    }


    @Test
    fun CT1_toString() {
        assertEquals("[Carte Stop]", carte.toString())
    }
}