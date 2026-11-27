package EnPartie

import iut.info1.flip7.cartes.Carte
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.BorderPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import java.io.File

class EnPartie3j : BorderPane(), IVuePartie {
    val top_ = AnchorPane() // Gardé uniquement pour le bouton pause
    val bottom_ = AnchorPane()
    val bottom_joueur = VBox()
    val left_ = HBox()
    val right_ = HBox()
    val center_ = AnchorPane()
    val boutton = HBox()

    override val pause = Button(" || ")
    override val stop = Button("Stop !")
    override val pioche = Button("Pioche !")
    override val suivant = Button("Joueur suivant ->")

    val main_bottom = HBox()
    val main_left = VBox()
    val main_right = VBox()

    val nomJoueur_bottom = Label("Nom Joueur :")
    val nomJoueur_left = Label("Nom Joueur :")
    val nomJoueur_right = Label("Nom Joueur :")

    val score_bottom = Label("00")
    val score_left = Label("00")
    val score_right = Label("00")

    // Tous les éléments du centre
    override val textManche = Label("La manche est terminée")
    override val newManche = Button("Nouvelle Manche")
    override val carte_stop = Label("Carte Stop Piochée, choisissez un joueur à qui la donner")
    override val carte_3 = Label("Carte 3 à la suite Piochée, choisissez un joueur à qui la donner")
    override val joueur_1 = Button("Joueur 1")
    override val joueur_2 = Button("Joueur 2")
    override val joueur_3 = Button("Joueur 3")
    override val joueur_4 = Button()


    init {
        // Configuration de la BorderPane
        this.top = top_
        this.bottom = bottom_
        this.left = left_
        this.right = right_
        this.center = center_

        // Bouton newManche
        AnchorPane.setBottomAnchor(newManche, 250.0)
        AnchorPane.setRightAnchor(newManche, 460.0)
        newManche.opacity = 0.0

        // Label textManche
        AnchorPane.setBottomAnchor(textManche, 300.0)
        AnchorPane.setRightAnchor(textManche, 460.0)
        textManche.opacity = 0.0

        // Labels cartes spéciales
        AnchorPane.setBottomAnchor(carte_3, 300.0)
        AnchorPane.setRightAnchor(carte_3, 460.0)
        AnchorPane.setBottomAnchor(carte_stop, 300.0)
        AnchorPane.setRightAnchor(carte_stop, 460.0)

        // Boutons des joueurs (répartis pour 3 joueurs)
        AnchorPane.setBottomAnchor(joueur_1, 200.0)
        AnchorPane.setRightAnchor(joueur_1, 600.0)
        AnchorPane.setBottomAnchor(joueur_2, 200.0)
        AnchorPane.setRightAnchor(joueur_2, 500.0)
        AnchorPane.setBottomAnchor(joueur_3, 200.0)
        AnchorPane.setRightAnchor(joueur_3, 400.0)

        joueur_1.opacity = 0.0
        joueur_2.opacity = 0.0
        joueur_3.opacity = 0.0
        carte_stop.opacity = 0.0
        carte_3.opacity = 0.0

        center_.children.addAll(newManche, textManche, joueur_1, joueur_2, joueur_3, carte_3, carte_stop)

        // Bouton pause dans le top_
        AnchorPane.setTopAnchor(pause, 15.0)
        AnchorPane.setRightAnchor(pause, 20.0)
        top_.children.add(pause)

        // Configuration de l'AnchorPane du bottom
        AnchorPane.setTopAnchor(bottom_joueur, 0.0)
        AnchorPane.setBottomAnchor(bottom_joueur, 0.0)
        AnchorPane.setLeftAnchor(bottom_joueur, 0.0)
        AnchorPane.setRightAnchor(bottom_joueur, 0.0)

        AnchorPane.setBottomAnchor(suivant, 50.0)
        AnchorPane.setRightAnchor(suivant, 200.0)
        suivant.opacity = 0.0

        bottom_.children.addAll(bottom_joueur, suivant)
        bottom_joueur.children.addAll(nomJoueur_bottom, score_bottom, main_bottom, boutton)
        bottom_joueur.alignment = Pos.CENTER
        bottom_joueur.spacing = 8.0

        boutton.children.addAll(pioche, stop)
        boutton.alignment = Pos.CENTER
        boutton.spacing = 10.0

        // Configuration du right de la BorderPane
        right_.children.addAll(nomJoueur_right, score_right, main_right)
        right_.alignment = Pos.CENTER
        right_.spacing = 10.0

        // Configuration du left de la BorderPane
        left_.children.addAll(main_left, nomJoueur_left, score_left)
        left_.alignment = Pos.CENTER
        left_.spacing = 10.0
    }

    override fun controlleur(b : Button, action : EventHandler<ActionEvent>){
        b.onAction = action
    }

    override fun updateScore_bottom(joueur : String, score : Int){
        nomJoueur_bottom.text = "$joueur : "
        score_bottom.text = "$score"
    }

    override fun updateScore_left(joueur : String, score : Int){
        nomJoueur_left.text = "$joueur : "
        score_left.text = "$score"
    }


    override fun updateScore_right(joueur : String, score : Int){
        nomJoueur_right.text = "$joueur : "
        score_right.text = "$score"
    }

    private fun creerImageViewCarte(carte: Carte): ImageView {
        val cheminImage : String
        val type = carte::class.simpleName
        if (type == "Carte2ndeChance" || type == "Carte3aLaSuite" || type == "CarteStop") {
            cheminImage = "src/main/images/$type.png"
        }else{
            val valeur = carte.valeur
            val nomCarte = type + "_$valeur"
            cheminImage = "src/main/images/$nomCarte.png"
        }

        return try {
            val file = File(cheminImage)
            if (file.exists()) {
                val image = Image(file.toURI().toString())
                ImageView(image).apply {
                    fitWidth = 80.0
                    fitHeight = 120.0
                    isPreserveRatio = true
                }
            } else {
                ImageView().apply {
                    fitWidth = 80.0
                    fitHeight = 120.0
                    style = "-fx-border-color: #FFFFFF; -fx-border-width: 10;"
                }
            }
        } catch (e: Exception) {
            ImageView().apply {
                fitWidth = 80.0
                fitHeight = 120.0
                style = "-fx-border-color: #FFFFFF; -fx-border-width: 10;"
            }
        }
    }

    override fun updateMain_bottom(cartes : List<Carte>){
        main_bottom.children.clear()
        for (carte in cartes) {
            val imageView = creerImageViewCarte(carte)
            main_bottom.children.add(imageView)
            main_bottom.alignment = Pos.CENTER
            main_bottom.spacing = 5.0
        }
    }

    override fun updateMain_left(cartes : List<Carte>){
        main_left.children.clear()
        for (carte in cartes) {
            val imageView = creerImageViewCarte(carte)
            main_left.children.add(imageView)
            main_left.alignment = Pos.CENTER
            main_left.spacing = 10.0
        }
    }

    override fun updateMain_right(cartes : List<Carte>){
        main_right.children.clear()
        for (carte in cartes) {
            val imageView = creerImageViewCarte(carte)
            main_right.children.add(imageView)
            main_right.alignment = Pos.CENTER
            main_right.spacing = 10.0
        }
    }

    override fun updateButonCentre1(nom : String){
        joueur_1.text = nom
    }

    override fun updateButonCentre2(nom : String){
        joueur_2.text = nom
    }

    override fun updateButonCentre3(nom : String){
        joueur_3.text = nom
    }

    override fun updateMain_top(cartes: List<Carte>) {}
    override fun updateScore_top(joueur: String, score: Int) {}
    override fun updateButonCentre4(nom: String) {}
}