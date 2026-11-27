package victoire_fenetre.controleur

import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import victoire_fenetre.Vue.MainVue


class controleurquitter(val vue : MainVue, val model : Flip7) : EventHandler<ActionEvent> {
    override fun handle(event: ActionEvent?) {
        javafx.application.Platform.exit()
    }
}