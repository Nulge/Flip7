import iut.info1.flip7.IJoueur
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Test


class TestJoueur {
    @Test
    fun `Test qui donne le bon nom`() {
        var res = Joueur("Hugues").donneNom()

        assertEquals("Hugues", res)
    }
    @Test
    fun `Test avec un type différent`() {
        var res = Joueur("Hugues").donneNom()

        assertNotEquals(154, res)
    }
}