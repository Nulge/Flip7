package EnPartie.Controlleur

import EnPartie.EnPartie
import EnPartie.IVuePartie
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import iut.info1.flip7.Flip7


class CPiochePartie (vue : IVuePartie, scene: Scene, model : Flip7 ): EventHandler<ActionEvent> {

    private var vue : IVuePartie
    private var scene : Scene
    private var model : Flip7

    init{
        this.vue = vue
        this.scene = scene
        this.model = model
    }

    override fun handle(event: ActionEvent?) {
        val current = model.joueurCourant
        var listCarte = model.main.get(current) as MutableList

        try{
            val carte = model.joueurCourantPiocheUneCarte()

            val type = carte::class.simpleName
            if (type == "Carte3aLaSuite" || type == "CarteStop") {

                if (type == "Carte3aLaSuite") {
                    vue.carte_3.opacity = 1.0
                } else {
                    vue.carte_stop.opacity = 1.0
                }
                vue.controlleur(vue.joueur_1, CJoueur1Partie(vue, scene, model,type, carte))
                vue.controlleur(vue.joueur_2, CJoueur2Partie(vue, scene, model,type, carte))
                vue.controlleur(vue.joueur_3, CJoueur3Partie(vue, scene, model,type, carte))
                vue.controlleur(vue.joueur_4, CJoueur4Partie(vue, scene, model,type, carte))
                vue.joueur_1.opacity = 1.0
                vue.joueur_2.opacity = 1.0
                vue.joueur_3.opacity = 1.0
                vue.joueur_4.opacity = 1.0
            }else{
                if (model.outilsCarte.estFlip7(listCarte)) {
                    vue.newManche.opacity = 1.0
                    vue.textManche.opacity = 1.0
                }else{
                    vue.suivant.opacity = 1.0
                }
            }
            vue.updateMain_bottom(listCarte)
        }catch(e:Exception){
            if ( model.etatPartie.toString() == "MANCHE_TERMINEE") {
                vue.newManche.opacity = 1.0
                vue.textManche.opacity = 1.0
            }else{
                vue.suivant.opacity = 1.0
            }
        }
        vue.pioche.disableProperty().set(true)
        vue.stop.disableProperty().set(true)


    }
}