package EnPartie.Controlleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import Joueur
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import kotlin.collections.List
import EnPartie.*
import iut.info1.flip7.cartes.Carte
import javafx.scene.layout.BorderPane

class CSuivantPartie (vue : IVuePartie, scene: Scene, model : Flip7, val joueurs: List<Joueur>, val parties: IVuePartie): EventHandler<ActionEvent> {

    private var vue : IVuePartie
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {
        val nbJoueurs = model.joueurs.size
        val id = model.joueurCourant
        val scorePartie = model.score

        val partie: IVuePartie
        val rootPane: BorderPane

        // On instancie la bonne vue et on place les joueurs de manière rotative
        when (nbJoueurs) {
            2 -> {
                val vue2 = EnPartie2j()
                vue2.updateScore_bottom(joueurs[id].donneNom(), scorePartie[id] as Int)
                vue2.updateScore_top(joueurs[(id + 1) % 2].donneNom(), scorePartie[(id + 1) % 2] as Int)

                vue2.updateMain_bottom(model.main[id] as MutableList<Carte>)
                vue2.updateMain_top(model.main[(id + 1) % 2] as MutableList<Carte>)

                vue2.updateButonCentre1(joueurs[0].donneNom())
                vue2.updateButonCentre2(joueurs[1].donneNom())

                partie = vue2
                rootPane = vue2
            }
            3 -> {
                val vue3 = EnPartie3j()
                vue3.updateScore_bottom(joueurs[id].donneNom(), scorePartie[id] as Int)
                vue3.updateScore_right(joueurs[(id + 1) % 3].donneNom(), scorePartie[(id + 1) % 3] as Int)
                vue3.updateScore_left(joueurs[(id + 2) % 3].donneNom(), scorePartie[(id + 2) % 3] as Int)

                vue3.updateMain_bottom(model.main[id] as MutableList<Carte>)
                vue3.updateMain_right(model.main[(id + 1) % 3] as MutableList<Carte>)
                vue3.updateMain_left(model.main[(id + 2) % 3] as MutableList<Carte>)

                vue3.updateButonCentre1(joueurs[0].donneNom())
                vue3.updateButonCentre2(joueurs[1].donneNom())
                vue3.updateButonCentre3(joueurs[2].donneNom())

                partie = vue3
                rootPane = vue3
            }
            else -> { // 4 Joueurs
                val vue4 = EnPartie()
                vue4.updateScore_bottom(joueurs[id].donneNom(), scorePartie[id] as Int)
                vue4.updateScore_right(joueurs[(id + 1) % 4].donneNom(), scorePartie[(id + 1) % 4] as Int)
                vue4.updateScore_top(joueurs[(id + 2) % 4].donneNom(), scorePartie[(id + 2) % 4] as Int)
                vue4.updateScore_left(joueurs[(id + 3) % 4].donneNom(), scorePartie[(id + 3) % 4] as Int)

                vue4.updateMain_bottom(model.main[id] as MutableList<Carte>)
                vue4.updateMain_right(model.main[(id + 1) % 4] as MutableList<Carte>)
                vue4.updateMain_top(model.main[(id + 2) % 4] as MutableList<Carte>)
                vue4.updateMain_left(model.main[(id + 3) % 4] as MutableList<Carte>)

                vue4.updateButonCentre1(joueurs[0].donneNom())
                vue4.updateButonCentre2(joueurs[1].donneNom())
                vue4.updateButonCentre3(joueurs[2].donneNom())
                vue4.updateButonCentre4(joueurs[3].donneNom())

                partie = vue4
                rootPane = vue4
            }
        }
        //base fait à la main, mais attribution à chaque joueur, utilisation de l'ia gemini pour adapter à chaque joueur
        partie.controlleur(partie.pause, CPausePartie(partie, scene, model, joueurs, partie))
        partie.controlleur(partie.pioche, CPiochePartie(partie, scene, model))
        partie.controlleur(partie.suivant, CSuivantPartie(partie, scene, model, joueurs, partie))
        partie.controlleur(partie.stop, CStopPartie(partie, scene, model))
        partie.controlleur(partie.newManche, CManchePartie(partie, scene, model, joueurs, partie))

        scene.root = rootPane

    }
}