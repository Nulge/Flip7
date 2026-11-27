import iut.info1.flip7.Flip7
import iut.info1.flip7.IJoueur
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.etats.EtatJoueur
import iut.info1.flip7.etats.EtatPartie
import iut.info1.flip7.exceptions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertTrue

class Joueur(private val name: String) : IJoueur {
    override fun donneNom(): String = name
}

class TestFlip7 {

    private val j1 = Joueur("Linus Torvalds")
    private val j2 = Joueur("LeKilleurDu93")
    private val j3 = Joueur("Richard Stallman")
    private val j4 = Joueur("xX_Banana64_Xx")

    @Test
    fun testConstructeurTropDeJoueurs() {
        val joueurs = listOf(j1, j2, j3, j4, Joueur("Gabe Newell"), Joueur("Blouby"))

        assertThrows<NombreJoueursInvalideException> {
            Flip7(6, joueurs, listOf(CarteNum(1)))
        }
    }

    @Test
    fun testConstructeurPasAssezDeJoueurs() {
        val joueurs = listOf(j1)

        assertThrows<NombreJoueursInvalideException> {
            Flip7(1, joueurs, listOf(CarteNum(1)))
        }
    }

    @Test
    fun testConstructeurListeIncoherente() {
        val joueurs = listOf(j1, j2)

        assertThrows<ListeJoueursInvalideException> {
            Flip7(3, joueurs, listOf(CarteNum(1)))
        }
    }

    @Test
    fun testInitialisationEtStats() {
        val joueurs = listOf(j1, j2, j3)
        val deck = listOf(CarteNum(1), CarteNum(2), CarteNum(3))
        val jeu = Flip7(3, joueurs, deck, true)

        assertEquals(3, jeu.nbJoueurs)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, jeu.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, jeu.etatJoueur[0])
    }

    @Test
    fun testJoueurDitStop() {
        val joueurs = listOf(j1, j2)
        val deck = listOf(CarteNum(1), CarteNum(2))
        val jeu = Flip7(2, joueurs, deck, true)
        val premier = jeu.joueurCourant

        jeu.joueurCourantDitStop()
        assertNotEquals(premier, jeu.joueurCourant)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, jeu.etatPartie)
    }

    @Test
    fun testPiocheStandard() {
        val joueurs = listOf(j1, j2)
        val deck = listOf(CarteNum(5), CarteNum(6))
        val jeu = Flip7(2, joueurs, deck, true)
        val carte = jeu.joueurCourantPiocheUneCarte()

        assertTrue(carte.estCarteNum())
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, jeu.etatPartie)
    }

    @Test
    fun testPiocheCarteStopTransition() {
        val joueurs = listOf(j1, j2)
        val deck = listOf(CarteStop(), CarteNum(1))
        val jeu = Flip7(2, joueurs, deck, true)
        val carte = jeu.joueurCourantPiocheUneCarte()

        assertEquals(EtatPartie.ATTENTE_CIBLE_STOP, jeu.etatPartie)
        jeu.joueurCourantCibleStop(carte, 1)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, jeu.etatPartie)
    }

    @Test
    fun testPiocheCarte3aLaSuiteTransition() {
        val joueurs = listOf(j1, j2)
        val deck = listOf(Carte3aLaSuite(), CarteNum(1), CarteNum(2), CarteNum(3))
        val jeu = Flip7(2, joueurs, deck, true)
        val carte = jeu.joueurCourantPiocheUneCarte()

        assertEquals(EtatPartie.ATTENTE_CIBLE_3SUITE, jeu.etatPartie)
        jeu.joueurCourantCible3aLaSuite(carte, 1)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, jeu.etatPartie)
    }

    @Test
    fun testTransitionMancheTermineeParStop() {
        val joueurs = listOf(j1, j2)
        val deck = listOf(CarteNum(1), CarteNum(2))
        val jeu = Flip7(2, joueurs, deck, true)

        jeu.joueurCourantDitStop()
        jeu.joueurCourantDitStop()
        assertEquals(EtatPartie.MANCHE_TERMINEE, jeu.etatPartie)
    }

    @Test
    fun testCycleMancheSuivante() {
        val joueurs = listOf(j1, j2)
        val deck = listOf(CarteNum(1), CarteNum(2), CarteNum(3))
        val jeu = Flip7(2, joueurs, deck, true, 200)

        jeu.joueurCourantDitStop()
        jeu.joueurCourantDitStop()
        assertEquals(EtatPartie.MANCHE_TERMINEE, jeu.etatPartie)

        val scores = jeu.scoreManche()

        assertTrue(scores.containsKey(0))
        assertEquals(EtatPartie.NOUVELLE_MANCHE, jeu.etatPartie)
        jeu.nouvelleManche()
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, jeu.etatPartie)
    }

    @Test
    fun testExceptionEtatInvalide() {
        val joueurs = listOf(j1, j2)
        val jeu = Flip7(2, joueurs, listOf(CarteNum(1)), true)

        assertThrows<EtatPartieInvalideException> {
            jeu.joueurCourantCibleStop(CarteStop(), 1)
        }
    }
}