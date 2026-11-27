package Menu_Principal.Controleur

import Menu_Principal.MenuPrincipal
import javafx.event.ActionEvent
import javafx.event.EventHandler

class CQuitterMenue (vue : MenuPrincipal ): EventHandler<ActionEvent> {

    private var vue : MenuPrincipal

    init{
        this.vue = vue
    }

    override fun handle(event: ActionEvent?) {
        javafx.application.Platform.exit()
    }
}
