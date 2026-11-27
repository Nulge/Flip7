package EnPartie.Controlleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import Joueur
import Pause.Controleur.CParametrePause
import Pause.Controleur.CQuitterPause
import Pause.Controleur.CReglesPause
import Pause.Controleur.CRetourPause
import Pause.Pause
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene

class CPausePartie(vue : IVuePartie, scene: Scene, model : Flip7, val joueur : List<Joueur>, val partie: IVuePartie ): EventHandler<ActionEvent> {

    private var vue : IVuePartie
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {
        val pause = Pause()
        pause.controleur(pause.quitter, CQuitterPause(pause))
        pause.controleur(pause.retour, CRetourPause(pause, scene, model, joueur, partie))
        pause.controleur(pause.parametre, CParametrePause(pause, scene, model, joueur,partie ))
        pause.controleur(pause.regles, CReglesPause(pause, scene, model,joueur, partie))
        scene.root = pause
    }
}