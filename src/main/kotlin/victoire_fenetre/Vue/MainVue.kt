package victoire_fenetre.Vue

import iut.info1.flip7.IJoueur
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.VBox

class MainVue(joueur : String) : AnchorPane() {
    val root = VBox()
    var label = Label("$joueur a gagné !")
    val rejouer = Button("Rejouer")
    val quitter = Button("Quitter")

    init {
        this.children.addAll(root)

        AnchorPane.setTopAnchor(root, 0.0)
        AnchorPane.setBottomAnchor(root, 0.0)
        AnchorPane.setLeftAnchor(root, 0.0)
        AnchorPane.setRightAnchor(root, 0.0)


        root.alignment = Pos.CENTER
        root.spacing = 50.0

        root.children.addAll(label, rejouer, quitter)

        val cssUrl = javaClass.getResource("/styles.css")?.toExternalForm()
        if (cssUrl != null) {
            this.stylesheets.add(cssUrl)
        } else {
            println("Erreur : Impossible de trouver le fichier styles.css")
        }

        // 2. Assigner les classes CSS aux composants
        this.styleClass.add("menu-background")   // Applique le fond sombre à l'AnchorPane
        label.styleClass.add("titre-jeu")   // Style du du Titre
        rejouer.styleClass.add("bouton-menu") // Style du bouton rejouer
        quitter.styleClass.add("bouton-menu") // Style du bouton quitter

    }

    fun controleur(b : Button, action: EventHandler<ActionEvent>){
        b.onAction = action
    }
}