package Controlleur

import Vue.AjouterJoueur
import Joueur
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert

class ControlleurAjouter(vue : AjouterJoueur, listJoueur : MutableList<Joueur>) : EventHandler<ActionEvent> {
    private var vue : AjouterJoueur
    private var listJoueur : MutableList<Joueur>

    init {
        this.vue = vue
        this.listJoueur = listJoueur
    }

    override fun handle(event: ActionEvent) {
        if (listJoueur.size == 4) {
            val alert = Alert(Alert.AlertType.ERROR)
            alert.title = "trop de Joueurs"
            alert.contentText = "Il y a déjà 4 Joueurs dans cette partie, vous ne pouvez pas en ajouter plus"
            alert.showAndWait()
            return
        } else if (vue.nomJoueur.text == "") {
            val alert = Alert(Alert.AlertType.ERROR)
            alert.title = "nom du joueur vide"
            alert.contentText = "Le Joueur que vous voulez ajouter n'a pas de nom, ajouter lui en un"
            alert.showAndWait()
            return
        }

        for (i in listJoueur) {
            if (vue.nomJoueur.text == i.nom) {
                val alert = Alert(Alert.AlertType.ERROR)
                alert.title = "nom du joueur déjà présent"
                alert.contentText = "Le Joueur que vous voulez ajouter existe déjà, changez le nom de votre Joueur"
                alert.showAndWait()
                return
            }
        }

        listJoueur.add(Joueur(vue.nomJoueur.text))

        var txt = ""
        for (i in listJoueur) {
            txt += " ${i.nom}"
        }
        vue.label2.text = txt
    }
}