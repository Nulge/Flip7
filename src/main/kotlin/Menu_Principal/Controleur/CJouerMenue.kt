package Menu_Principal.Controleur

import EnPartie.Controlleur.CManchePartie
import EnPartie.Controlleur.CPausePartie
import EnPartie.Controlleur.CPiochePartie
import EnPartie.Controlleur.CStopPartie
import EnPartie.Controlleur.CSuivantPartie
import EnPartie.EnPartie
import EnPartie.EnPartie2j
import EnPartie.EnPartie3j
import EnPartie.IVuePartie
import Joueur
import Menu_Principal.MenuPrincipal
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import javafx.scene.layout.BorderPane

class CJouerMenue (vue : MenuPrincipal, scene: Scene, model : Flip7, joueur : List<Joueur> , val parties: IVuePartie): EventHandler<ActionEvent> {

    private var vue : MenuPrincipal
    private var scene : Scene
    private var model : Flip7
    private var joueur : List<Joueur>

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
        this.joueur = joueur
    }

    override fun handle(event: ActionEvent?) {
        val nbJoueurs = joueur.size
        val partie: IVuePartie
        val rootPane: BorderPane // Nécessaire pour affecter la vue à la Scene

        // On instancie la bonne vue dès le lancement de la partie
        when (nbJoueurs) {
            2 -> {
                val vue2 = EnPartie2j()
                vue2.updateScore_bottom(joueur[0].donneNom(), 0)
                vue2.updateScore_top(joueur[1].donneNom(), 0)

                vue2.updateButonCentre1(joueur[0].donneNom())
                vue2.updateButonCentre2(joueur[1].donneNom())

                partie = vue2
                rootPane = vue2
            }
            3 -> {
                val vue3 = EnPartie3j()
                vue3.updateScore_bottom(joueur[0].donneNom(), 0)
                vue3.updateScore_right(joueur[1].donneNom(), 0)
                vue3.updateScore_left(joueur[2].donneNom(), 0)

                vue3.updateButonCentre1(joueur[0].donneNom())
                vue3.updateButonCentre2(joueur[1].donneNom())
                vue3.updateButonCentre3(joueur[2].donneNom())

                partie = vue3
                rootPane = vue3
            }
            else -> { // 4 joueurs
                val vue4 = EnPartie()
                vue4.updateScore_bottom(joueur[0].donneNom(), 0)
                vue4.updateScore_right(joueur[1].donneNom(), 0)
                vue4.updateScore_top(joueur[2].donneNom(), 0)
                vue4.updateScore_left(joueur[3].donneNom(), 0)

                vue4.updateButonCentre1(joueur[0].donneNom())
                vue4.updateButonCentre2(joueur[1].donneNom())
                vue4.updateButonCentre3(joueur[2].donneNom())
                vue4.updateButonCentre4(joueur[3].donneNom())

                partie = vue4
                rootPane = vue4
            }
        }
        // base fait sans IA, utilisation de l'ia gemini pour l'adapter selon le nombre de joueur
        partie.controlleur(partie.pause, CPausePartie(partie, scene, model, joueur, parties))
        partie.controlleur(partie.pioche, CPiochePartie(partie, scene, model))
        partie.controlleur(partie.suivant, CSuivantPartie(partie, scene, model, joueur, parties))
        partie.controlleur(partie.stop, CStopPartie(partie, scene, model))
        partie.controlleur(partie.newManche, CManchePartie(partie, scene, model,joueur, parties))

        scene.root = rootPane
    }
}