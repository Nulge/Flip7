package Pause.Controleur

import EnPartie.Controlleur.CManchePartie
import EnPartie.Controlleur.CPausePartie
import EnPartie.Controlleur.CPiochePartie
import EnPartie.Controlleur.CStopPartie
import EnPartie.Controlleur.CSuivantPartie
import EnPartie.EnPartie
import EnPartie.IVuePartie
import Joueur
import Menu_Principal.MenuPrincipal
import Pause.Pause
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import javafx.scene.layout.BorderPane

class CRetourPause (vue : Pause, scene: Scene, model : Flip7,  val joueur: List<Joueur>, val partie: IVuePartie ): EventHandler<ActionEvent> {

    private var vue : Pause
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {

        partie.controlleur(partie.pause, CPausePartie(partie, scene, model, joueur, partie))
        partie.controlleur(partie.pioche, CPiochePartie(partie, scene, model))
        partie.controlleur(partie.suivant, CSuivantPartie(partie, scene, model, joueur, partie))
        partie.controlleur(partie.stop, CStopPartie(partie, scene, model))

        scene.root = partie as BorderPane
    }
}