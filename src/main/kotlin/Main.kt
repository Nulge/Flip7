import Controlleur.ControlleurAjouter
import Controlleur.ControlleurContinuer
import Controlleur.ControlleurSupprimer
import Vue.AjouterJoueur
import javafx.application.Application
import javafx.scene.Scene
import javafx.stage.Stage

class Main: Application() {
    override fun start(primaryStage: Stage) {

        val vue = AjouterJoueur()
        val scene = Scene(vue, 1350.0, 900.0)
        val listJoueur = mutableListOf<Joueur>()

        vue.contoleur(vue.boutonAjouter, ControlleurAjouter(vue, listJoueur))
        vue.contoleur(vue.boutonContinuer, ControlleurContinuer(vue, scene, listJoueur))
        vue.contoleur(vue.boutonSupprimer, ControlleurSupprimer(vue, listJoueur))

        primaryStage.title = "Ajouter Joueur"
        primaryStage.scene = scene
        primaryStage.show()
    }
}



fun main(){
    Application.launch(Main::class.java)
}