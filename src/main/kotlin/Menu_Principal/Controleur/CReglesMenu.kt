package Menu_Principal.Controleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import Joueur
import Menu_Principal.MenuPrincipal
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import regle_fenetre.Controleur.ControleurRegles

import regle_fenetre.Vue.MainVue

class CReglesMenu (vue : MenuPrincipal, scene: Scene,model : Flip7, val joueur: List<Joueur>, val partie: IVuePartie): EventHandler<ActionEvent> {

    private var vue : MenuPrincipal
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {
        val regle = MainVue()

        regle.controleur(regle.retour, ControleurRegles(regle, model, scene, joueur , partie, "MENU"))

        scene.root = regle
    }
}