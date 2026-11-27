package Menu_Principal.Controleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import Joueur
import Menu_Principal.MenuPrincipal
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import parametre_fenetre.Controleur.ControleurRetour
import parametre_fenetre.Vue.MainVue

class CParametreMenu (vue : MenuPrincipal, scene: Scene ,model : Flip7, val joueur: List<Joueur>, val partie : IVuePartie ): EventHandler<ActionEvent> {

    private var vue : MenuPrincipal
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {
        val parametre = MainVue()
        parametre.controleur(parametre.retour, ControleurRetour(parametre, model, scene, joueur, partie, "MENU"))
        scene.root = parametre
    }
}