package Pause.Controleur

import Pause.Pause
import javafx.event.ActionEvent
import javafx.event.EventHandler

class CQuitterPause (vue : Pause ): EventHandler<ActionEvent> {

    private var vue : Pause

    init{
        this.vue = vue
    }

    override fun handle(event: ActionEvent?) {
        javafx.application.Platform.exit()
    }
}