package Pause

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox


class Pause: AnchorPane() {
    private val root = VBox()
    private val boutton = VBox()
    private val boutton_cote = HBox()
    val label = Label("Pause")
    val retour = Button("Retour au jeu")
    val parametre = Button("Paramètre du jeu")
    val regles = Button("Règles du jeu")
    val quitter = Button("Quitter")

    init {
        this.children.addAll(root)

        AnchorPane.setTopAnchor(root, 0.0)
        AnchorPane.setBottomAnchor(root, 0.0)
        AnchorPane.setLeftAnchor(root, 0.0)
        AnchorPane.setRightAnchor(root, 0.0)

        root.alignment = Pos.CENTER
        root.spacing = 10.0

        root.children.addAll(label, boutton)

        boutton.alignment = Pos.CENTER
        boutton.spacing = 10.0

        boutton.children.addAll(retour, boutton_cote, quitter)

        boutton_cote.alignment = Pos.CENTER
        boutton_cote.spacing = 10.0

        boutton_cote.children.addAll(parametre, regles)

    }

    fun controleur(b : Button, action: EventHandler<ActionEvent>){
        b.onAction = action
    }

}