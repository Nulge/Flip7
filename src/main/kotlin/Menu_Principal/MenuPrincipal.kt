package Menu_Principal

import javafx.application.Application
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.VBox


class MenuPrincipal: AnchorPane() {

    private val root = VBox()
    private val button = VBox()
    var label = Label("Flip7")
    val jouer = Button("Jouer !")
    val regles = Button("Règles du jeu")
    val parametre = Button("Paramètres")
    val quitter = Button("Quitter")

    init{
        this.children.addAll(root)

        AnchorPane.setTopAnchor(root, 0.0)
        AnchorPane.setBottomAnchor(root, 0.0)
        AnchorPane.setLeftAnchor(root, 0.0)
        AnchorPane.setRightAnchor(root, 0.0)

        root.alignment = Pos.CENTER
        root.spacing = 50.0

        button.alignment = Pos.CENTER
        button.spacing = 10.0

        root.children.addAll(label, button)
        button.children.addAll(jouer,regles,parametre,quitter)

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
        label.styleClass.add("titre-jeu")   // Style du titre
        jouer.styleClass.add("bouton-menu") // Style du bouton Jouer
        quitter.styleClass.add("bouton-menu") // Style du bouton Quitter


    }

    fun contoleur (b: Button, action : EventHandler<ActionEvent>){
        b.onAction = action
    }

}