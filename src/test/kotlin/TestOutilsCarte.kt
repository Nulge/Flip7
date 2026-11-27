import com.sun.tools.javac.Main
import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.cartes.OutilsCarte
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.exceptions.MainInvalideException
import iut.info1.flip7.exceptions.PiocheInvalideException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.Assertions.*

class TestOutilsCarte {

    var outil = OutilsCarte()
    var listPlus = listOf(2,4,6,8,10)
    var listBonus2ndChance = listOf<Carte>(
        Carte2ndeChance(),
        Carte2ndeChance(),
        Carte2ndeChance())
    var listBonusStop = listOf<Carte>(
        Carte3aLaSuite(),
        Carte3aLaSuite(),
        Carte3aLaSuite())
    var listBonus3aLaSuite = listOf<Carte>(
        Carte3aLaSuite(),
        Carte3aLaSuite(),
        Carte3aLaSuite())

    fun createPioche(avecNum : Boolean = true, avecMult : Boolean = true, avecPlus : Boolean = true, avecBonus : Boolean = true, avecBonus3 : Boolean = true, avecBonusStop: Boolean = true, avecBonus2: Boolean = true) : MutableList<Carte> {
        val pioche = mutableListOf<Carte>()

        if (avecNum) {
            pioche.add(CarteNum(0))
            for (i in 1..12) {
                for (j in 0 until i) {
                    pioche.add(CarteNum(i))
                }
            }
        } else if (avecMult) {
            pioche.add(CarteBonusMultiplie())
        } else if (avecPlus) {
            for (k in listPlus) {
                pioche.add(CarteBonusPlus(k))
            }
        } else if (avecBonus) {
            if (avecBonus3) {
                for (l in listBonus3aLaSuite) {
                    pioche.add(l)
                }
            } else if (avecBonusStop) {
                for (l in listBonusStop) {
                    pioche.add(l)
                }
            } else if (avecBonus2) {
                for (l in listBonus2ndChance) {
                    pioche.add(l)
                }
            }
        }

        return pioche
    }


    @Test
    fun `test verifieMain Carte3aLaSuite plus de 3`() {
        var main = listOf(Carte3aLaSuite(), Carte3aLaSuite(), Carte3aLaSuite(), Carte3aLaSuite())
        assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
    }

    @Test
    fun `test verifieMain Carte2ndChance plus de 3`() {
        var main = listOf(Carte2ndeChance(), Carte2ndeChance(), Carte2ndeChance(), Carte2ndeChance())
        assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
    }

    @Test
    fun `test verifieMain CarteStop plus de 1`() {
        var main = listOf(CarteStop(), CarteStop())
        assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
    }

    @Test
    fun `test verifieMain CarteBonusMulti plus de 1`() {
        var main = listOf(CarteBonusMultiplie(), CarteBonusMultiplie())
        assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
    }

    @Test
    fun `test verifieMain CarteBonusPlus plus de 5`() {
        var main = listOf(
            CarteBonusPlus(2),
            CarteBonusPlus(4),
            CarteBonusPlus(6),
            CarteBonusPlus(8),
            CarteBonusPlus(10),
            CarteBonusPlus(2)
        )
        assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
    }

    @Test
    fun `test verifieMain CarteBonusPlus 2 fois même valeur`() {
        for (i in listPlus) {
            var main = listOf(
                CarteBonusPlus(i),
                CarteBonusPlus(i)
            )
            assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
        }
    }

    @Test
    fun `test verifieMain CarteNum plus de 7`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(1),
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(5),
            CarteNum(6),
            CarteNum(7)
        )
        assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
    }

    @Test
    fun `test verifieMain CarteNum plus deux fois valeur`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(0),
            CarteNum(0)
        )
        assertThrows<MainInvalideException> { outil.verifieMainCorrecte(main) }
    }


    @Test
    fun `test verifiePioche CarteNum plus de 79 fois`() {
        val pioche = createPioche()
        pioche.add(CarteNum(1))
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteNum moins de 79 fois`() {
        val pioche = createPioche()
        pioche.removeAt(0)
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteBonusMulti moins de 1 fois`() {
        val pioche = createPioche(avecMult = false)
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteBonusMulti plus de 1 fois`() {
        val pioche = createPioche()
        pioche.add(CarteBonusMultiplie())
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteBonusPlus moins de 5 fois`() {
        val pioche = createPioche(avecPlus = false)
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteBonusPlus plus de 5 fois`() {
        val pioche = createPioche()
        pioche.add(CarteBonusPlus(2))
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteBonusPlus dans {2,4,6,8,10}`() {
        var pioche = createPioche(avecPlus = false)
        pioche.addAll(
            listOf(
            CarteBonusPlus(2),
            CarteBonusPlus(4),
            CarteBonusPlus(6),
            CarteBonusPlus(8),
            CarteBonusPlus(8)
            )
        )
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteStop moins de 3 fois`() {
        var pioche = createPioche(avecBonusStop = false)
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche CarteStop plus de 3 fois`() {
        var pioche = createPioche()
        pioche.add(CarteStop())
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche Carte2ndeChance moins de 3 fois`() {
        var pioche = createPioche(avecBonus2 = false)
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche Carte2ndeChance plus de 3 fois`() {
        var pioche = createPioche()
        pioche.add(Carte2ndeChance())
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche Carte3aLaSuite moins de 3 fois`() {
        var pioche = createPioche(avecBonus3 = false)
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }

    @Test
    fun `test verifiePioche Carte3aLaSuite plus de 3 fois`() {
        var pioche = createPioche()
        pioche.add(Carte3aLaSuite())
        assertThrows<PiocheInvalideException> { outil.verifiePiocheInitiale(pioche) }
    }



    @Test
    fun `test Flip7 7 carte différentes`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(1),
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(5),
            CarteNum(6)
        )
        assertTrue { outil.estFlip7(main) }
    }

    @Test
    fun `test Flip7 sans 7 cartes différentes`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(1),
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(5)
        )
        assertFalse { outil.estFlip7(main) }
    }

    @Test
    fun `test Flip7 avec 8 cartes différentes`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(1),
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(5),
            CarteNum(6),
            CarteNum(7)
        )
        assertThrows< MainInvalideException> { outil.estFlip7(main) }
    }

    @Test
    fun `test CalculeScore avec main valide et flip7`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(1),
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(5),
            CarteNum(6)
        )
        assertEquals(36, outil.calculScore(main))
    }

    @Test
    fun `test CalculeScore avec main valide`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(1),
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(5),
        )
        assertEquals(15, outil.calculScore(main))
    }

    @Test
    fun `test CalculeScore avec 8 cartes différentes`() {
        var main = listOf(
            CarteNum(0),
            CarteNum(1),
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(5),
            CarteNum(6),
            CarteNum(7)
        )
        assertThrows< MainInvalideException> { outil.calculScore(main) }
    }
}