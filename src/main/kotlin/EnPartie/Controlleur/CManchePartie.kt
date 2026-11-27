package EnPartie.Controlleur

import EnPartie.EnPartie
import EnPartie.*
import Joueur
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import javafx.scene.layout.BorderPane
import victoire_fenetre.Vue.MainVue

class CManchePartie (vue : IVuePartie, scene: Scene, model : Flip7, val joueur: List<Joueur>, val parties: IVuePartie ): EventHandler<ActionEvent> {

    private var vue : IVuePartie
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {
        model.scoreManche()
        val scorePartie = model.score

        // 1. Vérification de la victoire en premier
        if (model.etatPartie.toString() == "PARTIE_TERMINEE") {
            var gagnantScore = scorePartie.get(0) as Int
            var i = 0
            for (j in 0 until scorePartie.size) {
                if (gagnantScore < (scorePartie.get(j) as Int)) {
                    gagnantScore = scorePartie.get(j) as Int
                    i = j
                }
            }
            val victoire = MainVue(joueur[i].donneNom())
            scene.root = victoire
            return
        }


        model.nouvelleManche()

        val nbJoueurs = joueur.size
        val partieNouvelleManche: IVuePartie
        val rootPane: BorderPane

        when (nbJoueurs) {
            2 -> {
                val vue2 = EnPartie2j()
                vue2.updateScore_bottom(joueur[0].donneNom(), scorePartie[0] as Int)
                vue2.updateScore_top(joueur[1].donneNom(), scorePartie[1] as Int)

                vue2.updateButonCentre1(joueur[0].donneNom())
                vue2.updateButonCentre2(joueur[1].donneNom())

                partieNouvelleManche = vue2
                rootPane = vue2
            }
            3 -> {
                val vue3 = EnPartie3j()
                vue3.updateScore_bottom(joueur[0].donneNom(), scorePartie[0] as Int)
                vue3.updateScore_right(joueur[1].donneNom(), scorePartie[1] as Int)
                vue3.updateScore_left(joueur[2].donneNom(), scorePartie[2] as Int)

                vue3.updateButonCentre1(joueur[0].donneNom())
                vue3.updateButonCentre2(joueur[1].donneNom())
                vue3.updateButonCentre3(joueur[2].donneNom())

                partieNouvelleManche = vue3
                rootPane = vue3
            }
            else -> {
                val vue4 = EnPartie()
                vue4.updateScore_bottom(joueur[0].donneNom(), scorePartie[0] as Int)
                vue4.updateScore_left(joueur[1].donneNom(), scorePartie[1] as Int)
                vue4.updateScore_top(joueur[2].donneNom(), scorePartie[2] as Int)
                vue4.updateScore_right(joueur[3].donneNom(), scorePartie[3] as Int)

                vue4.updateButonCentre1(joueur[0].donneNom())
                vue4.updateButonCentre2(joueur[1].donneNom())
                vue4.updateButonCentre3(joueur[2].donneNom())
                vue4.updateButonCentre4(joueur[3].donneNom())

                partieNouvelleManche = vue4
                rootPane = vue4
            }
        }
        // base fait sans IA, mais les instancier dynamiquement a été fait avec

        partieNouvelleManche.controlleur(partieNouvelleManche.pause, CPausePartie(partieNouvelleManche, scene, model, joueur, partieNouvelleManche))
        partieNouvelleManche.controlleur(partieNouvelleManche.pioche, CPiochePartie(partieNouvelleManche, scene, model))
        partieNouvelleManche.controlleur(partieNouvelleManche.suivant, CSuivantPartie(partieNouvelleManche, scene, model, joueur, partieNouvelleManche))
        partieNouvelleManche.controlleur(partieNouvelleManche.stop, CStopPartie(partieNouvelleManche, scene, model))
        partieNouvelleManche.controlleur(partieNouvelleManche.newManche, CManchePartie(partieNouvelleManche, scene, model, joueur, partieNouvelleManche))


        scene.root = rootPane
    }
}