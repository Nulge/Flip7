package Controlleur

import Vue.AjouterJoueur
import Joueur
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert

class ControlleurSupprimer(vue : AjouterJoueur, listJoueur : MutableList<Joueur>) : EventHandler<ActionEvent> {
    private var vue : AjouterJoueur
    private var listJoueur : MutableList<Joueur>

    init {
        this.vue = vue
        this.listJoueur = listJoueur
    }

    override fun handle(event: ActionEvent) {
        for (i in listJoueur.indices) {
            if (listJoueur[i].nom == vue.nomJoueur.text) {
                listJoueur.removeAt(i)
                var txt = ""
                for (i in listJoueur) {
                    txt += " ${i.nom}"
                }
                vue.label2.text = txt
                return
            }
        }
        val alert = Alert(Alert.AlertType.ERROR)
        alert.title = "Joueur non existant"
        alert.contentText = "Le Joueur que vous essayez de supprimer n'est pas dans la liste des Joueurs"
        alert.show()
    }
}