package Vue

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.VBox

class AjouterJoueur : AnchorPane() {
    var stageMain = VBox()
    var listeBouton = VBox()
    var label1 = Label("Ajouter Joueurs")
    var label2 = Label()
    var nomJoueur = TextField()
    var boutonAjouter = Button("Ajouter")
    var boutonSupprimer = Button("Supprimer")
    var boutonContinuer = Button("Continuer")

    init {
        this.children.add(stageMain)

        AnchorPane.setTopAnchor(stageMain, 0.0)
        AnchorPane.setBottomAnchor(stageMain, 0.0)
        AnchorPane.setLeftAnchor(stageMain, 300.0)
        AnchorPane.setRightAnchor(stageMain, 300.0)

        stageMain.alignment = Pos.CENTER
        stageMain.spacing = 50.0

        listeBouton.alignment = Pos.CENTER
        listeBouton.spacing = 10.0

        stageMain.children.addAll(label1, listeBouton)
        listeBouton.children.addAll(label2, nomJoueur, boutonAjouter, boutonSupprimer, boutonContinuer)

        // ==========================================
        //  APPLICATION DU CSS
        // ==========================================

        // 1. Charger le fichier CSS depuis les ressources
        val cssUrl = javaClass.getResource("/styles.css")?.toExternalForm()
        if (cssUrl != null) {
            this.stylesheets.add(cssUrl)
        } else {
            println("Erreur : Impossible de trouver le fichier styles.css")
        }

        // 2. Assigner les classes CSS aux composants
        this.styleClass.add("menu-background")   // Applique le fond sombre à l'AnchorPane
        label1.styleClass.add("titre-jeu")   // Style du titre
        boutonAjouter.styleClass.add("bouton-menu") // Style du bouton Ajouter
        boutonSupprimer.styleClass.add("bouton-menu") // Style du bouton Supprimer
        boutonContinuer.styleClass.add("bouton-menu") // Style du bouton Continuer
    }

    fun contoleur (b: Button, action : EventHandler<ActionEvent>){
        b.onAction = action
    }
}