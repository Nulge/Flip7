package EnPartie.Controlleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import iut.info1.flip7.Flip7
import iut.info1.flip7.cartes.Carte
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene

class CJoueur2Partie (vue : IVuePartie, scene: Scene, model : Flip7, val type: String, val carte: Carte ): EventHandler<ActionEvent> {

    private var vue : IVuePartie
    private var scene : Scene
    private var model : Flip7


    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {

        if (type == "Carte3aLaSuite"){
            println(model.main.get(1))
            model.joueurCourantCible3aLaSuite(carte, 1)
            println(model.main.get(1))
            val id = model.joueurCourant - 1

            if (id == 1){

                vue.updateMain_bottom(model.main.get(1)as MutableList)
            }
            if (id == 0){
                vue.updateMain_left(model.main.get(1)as MutableList)
            }
            if (id == 3){
                vue.updateMain_top(model.main.get(1)as MutableList)
            }
            if (id == 2){
                vue.updateMain_right(model.main.get(1)as MutableList)
            }
        }else{

            model.joueurCourantCibleStop(carte, 0)
        }
        vue.joueur_1.opacity = 0.0
        vue.joueur_2.opacity = 0.0
        vue.joueur_3.opacity = 0.0
        vue.joueur_4.opacity = 0.0
        vue.carte_3.opacity = 0.0
        vue.carte_stop.opacity = 0.0
        vue.suivant.opacity = 1.0

    }
}