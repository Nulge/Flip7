package EnPartie.Controlleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene

class CStopPartie (vue : IVuePartie, scene: Scene, model : Flip7 ): EventHandler<ActionEvent> {

    private var vue : IVuePartie
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {
        model.joueurCourantDitStop()

        if (model.etatPartie.toString() == "MANCHE_TERMINEE") {
            vue.newManche.opacity = 1.0
            vue.textManche.opacity = 1.0
        }else{
            vue.suivant.opacity = 1.0
        }
        vue.pioche.disableProperty().set(true)
        vue.stop.disableProperty().set(true)




    }
}