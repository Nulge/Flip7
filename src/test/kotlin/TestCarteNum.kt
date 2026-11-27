import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.Assertions.*
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteStop
import org.junit.jupiter.params.provider.ValueSource

class TestCarteNum {

    val listCorrect = listOf(1,2,3,4,5,6,7,8,9,10,11,12)

    @ParameterizedTest
    @ValueSource(ints = [-1, -21, Int.MIN_VALUE])
    fun `test valeur inférieur 0`(valeurInvalide: Int) {
        // parametrized test qui vérifie que lors de la création de la carteNum, ça renvoi bien un IllegalArgumentException si la valeur est inférieur à 0
        assertThrows<IllegalArgumentException> { CarteNum(valeurInvalide) }
    }

    @ParameterizedTest
    @ValueSource(ints = [13, 45, Int.MAX_VALUE])
    fun `test valeur supérieur 12`(valeurInvalide: Int) {
        // parametrized test qui vérifie que lors de la création de la carteNum, ça renvoi bien un IllegalArgumentException si la valeur est supérieur à 12
        assertThrows<IllegalArgumentException> { CarteNum(valeurInvalide) }
    }

    @Test
    fun `test valeurs corrects`() {
        // test qui parcours toute une liste des valeurs de 0 à 12 et qui vérifie pour chacune des valeurs que la carte correspondante est bien créer et qu'elle a la bonne valeur
        for (i in listCorrect) {
            var carte = CarteNum(i)
            assertEquals(carte.valeur, i)
        }
    }

    @Test
    fun `test Equal correct`() {
        // test qui vérifie pour chacune des valeurs correcte de 0 à 12, si deux carte qui possède la même valeur et sur lesquelles on utilise equal renvoi bien true
        for (i in 0..12) {
            var carte1 = CarteNum(i)
            var carte2 = CarteNum(i)
            assertTrue { carte1.equals(carte2) }
        }

    }

    @Test
    fun `test Equal non correct`() {
        // test qui vérifie pour chaque combinaison des valeurs entre 0 et 12 et qui ne sont pas les mêmes, si les cartes créer à partir de ces combinaison quand on utilise equal renvoi bien false
        for (i in 0..12) {
            for (j in 0..12) {
                if (i != j) {
                    assertFalse { CarteNum(i).equals(CarteNum(j)) }
                }
            }
        }
    }

    @Test
    fun `test estCarteNum faux`() {
        // test qui vérifie pour chacun des types de carte qui ne sont pas des carteNum si quand on utilise estCarteNum dessus, elle renvoie false.
        var carteSt = CarteStop()
        var carte2nd = Carte2ndeChance()
        var carte3aLa = Carte3aLaSuite()
        var carteMulti = CarteBonusMultiplie()
        var cartePlus = CarteBonusPlus(2)

        assertFalse { carteSt.estCarteNum() }
        assertFalse { carte2nd.estCarteNum() }
        assertFalse { carte3aLa.estCarteNum() }
        assertFalse { carteMulti.estCarteNum() }
        assertFalse { cartePlus.estCarteNum() }
    }

    @Test
    fun `test estCarteNum vrai`() {
        // test qui vérifie pour chacune des valeurs de 0 à 12 si quand on utilise estCarteNum sur les carteNum correspondante, ça revoi bien true
        for (i in 0..12) {
            var carte = CarteNum(i)
            assertTrue { carte.estCarteNum() }
        }
    }

    @Test
    fun `test toString`() {
        for (i in listCorrect) {
            var carte = CarteNum(i)
            assertEquals(carte.toString(), "[Carte n°${i}]")
        }
    }

    @Test
    fun `test compareTo carte spécial`() {
        val carte = CarteNum(0)
        val chance = Carte2ndeChance()
        val plus = CarteBonusPlus(2)
        val mult = CarteBonusMultiplie()
        val alasuite = Carte3aLaSuite()
        val stop = CarteStop()

        assertEquals(carte.compareTo(chance), -1)
        assertEquals(carte.compareTo(plus), -1)
        assertEquals(carte.compareTo(mult), -1)
        assertEquals(carte.compareTo(alasuite), -1)
        assertEquals(carte.compareTo(stop), -1)
        assertEquals(carte.compareTo(carte), 0)
    }

    @Test
    fun `test compareTo entre carteNum`() {
        for (i in 0..12) {
            for (j in 0..12) {
                val carteA = CarteNum(i)
                val carteB = CarteNum(j)
                val res = carteA.compareTo(carteB)

                // On vérifie le résultat selon les valeurs de i et j
                if (i == j) {
                    assertEquals(0, res)
                } else if (i > j) {
                    assertTrue(res > 0)
                } else {
                    assertTrue(res < 0)
                }
            }
        }
    }
}