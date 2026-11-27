package parametre_fenetre.Vue

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.ToggleButton
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox

class MainVue : AnchorPane() {
    val root = VBox()
    val button = HBox()
    val button1 = HBox()
    val button2 = HBox()
    val parametre = Label("Paramètre")
    val son = Label("son")
    val ajouter_option = Label("Ajouter Option")
    val ajouter_option1 = Label("Ajouter Option")
    val toggle = ToggleButton()
    val toggle1 = ToggleButton()
    val toggle2 = ToggleButton()
    val retour = Button("Retour")

    init {
        this.children.addAll(root)

        AnchorPane.setTopAnchor(root, 0.0)
        AnchorPane.setBottomAnchor(root, 0.0)
        AnchorPane.setLeftAnchor(root, 0.0)
        AnchorPane.setRightAnchor(root, 0.0)

        root.alignment = Pos.CENTER
        root.spacing = 50.0

        button.alignment = Pos.CENTER
        button.spacing = 70.0

        button1.alignment = Pos.CENTER
        button1.spacing = 10.0

        button2.alignment = Pos.CENTER
        button2.spacing = 10.0



        root.children.addAll(parametre, button, button1, button2, retour)
        button.children.addAll(son , toggle)
        button1.children.addAll(ajouter_option, toggle1)
        button2.children.addAll(ajouter_option1, toggle2)

        val cssUrl = javaClass.getResource("/styles.css")?.toExternalForm()
        if (cssUrl != null) {
            this.stylesheets.add(cssUrl)
        } else {
            println("Erreur : Impossible de trouver le fichier styles.css")
        }

        // 2. Assigner les classes CSS aux composants
        this.styleClass.add("menu-background")   // Applique le fond sombre à l'AnchorPane
        parametre.styleClass.add("titre-jeu")   // Style du du Titre
        retour.styleClass.add("bouton-menu") // Style du bouton retour
    }
    fun controleur(b : Button, action: EventHandler<ActionEvent>){
        b.onAction = action
    }



}
