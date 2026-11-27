package parametre_fenetre.Controleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import Joueur
import Menu_Principal.Controleur.CJouerMenue
import Menu_Principal.Controleur.CParametreMenu
import Menu_Principal.Controleur.CQuitterMenue
import Menu_Principal.Controleur.CReglesMenu
import Menu_Principal.MenuPrincipal
import Pause.Controleur.CParametrePause
import Pause.Controleur.CQuitterPause
import Pause.Controleur.CReglesPause
import Pause.Controleur.CRetourPause
import Pause.Pause
import iut.info1.flip7.Flip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import parametre_fenetre.Vue.MainVue

class ControleurRetour(val vue : MainVue, val model : Flip7, val scene: Scene, val joueur: List<Joueur>, val partie : IVuePartie, val provenance : String) : EventHandler<ActionEvent>{
    override fun handle(event: ActionEvent?) {
        //retour avec menu principal
        if (provenance == "MENU") {
            val menuprincipal = MenuPrincipal()

            menuprincipal.contoleur(menuprincipal.regles, CReglesMenu(menuprincipal, scene, model, joueur, partie))
            menuprincipal.contoleur(menuprincipal.quitter, CQuitterMenue(menuprincipal))
            menuprincipal.contoleur(menuprincipal.jouer, CJouerMenue(menuprincipal, scene, model, joueur, partie))
            menuprincipal.contoleur(
                menuprincipal.parametre,
                CParametreMenu(menuprincipal, scene, model, joueur, partie)
            )

            scene.root = menuprincipal
        }

        //retour avec le menu pause
        else if (provenance == "PAUSE") {
            val pause = Pause()

            pause.controleur(pause.parametre, CParametrePause(pause, scene, model, joueur, partie))
            pause.controleur(pause.quitter, CQuitterPause(pause))
            pause.controleur(pause.regles, CReglesPause(pause, scene, model, joueur, partie))
            pause.controleur(pause.retour, CRetourPause(pause, scene, model, joueur, partie))

            scene.root = pause
        }


    }
}