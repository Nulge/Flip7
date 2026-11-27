package regle_fenetre.Vue

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.VBox

class MainVue : AnchorPane() {
    private val root = VBox()
    var regle = Label("Règle")
    var texte = Label("Bienvenue dans Flip7 !\n\n" +
            "Le but du jeu est de marquer un maximum de points en piochant des cartes sans jamais obtenir de doublon.\n\n" +
            "1. DÉROULEMENT D'UN TOUR :\n" +
            "À votre tour, piochez la première carte du paquet et placez-la devant vous.\n" +
            "Après chaque carte piochée, vous devez choisir :\n" +
            "- Continuer : vous piochez une carte supplémentaire.\n" +
            "- S'arrêter : vous sécurisez vos points et terminez votre tour.\n\n" +
            "2. LE FLIP (ÉLIMINATION) :\n" +
            "Si vous piochez une carte que vous possédez DÉJÀ dans votre série actuelle, vous faites un 'Flip'.\n" +
            "Votre tour s'arrête immédiatement, vous perdez toutes les cartes du tour et marquez 0 point.\n\n" +
            "3. SCORE ET FLIP7 :\n" +
            "Si vous vous arrêtez, chaque carte de votre série vaut 1 point.\n" +
            "Si vous réussissez à poser 7 cartes différentes, vous faites un 'Flip7' :\n" +
            "Vos points du tour sont doublés et votre tour s'arrête avec succès.\n\n" +
            "4. CARTES SPÉCIALES :\n" +
            "- Cartes Chiffres (1 à 12) : présentes en plusieurs exemplaires (plus le chiffre est grand, plus il y a d'exemplaires).\n" +
            "- Seconde Chance : annule votre premier doublon et est défaussée.\n" +
            "- Flip7 : compte comme une carte bonus pour atteindre plus vite les 7 cartes.\n" +
            "- Plus de trois / Freeze : modifient les règles de pioche ou bloquent des actions.\n\n" +
            "5. FIN DE PARTIE :\n" +
            "Les tours s'enchaînent. Le premier joueur à atteindre le score cible (ex: 200 points) gagne la partie !")
    // IMPORTANT: Synthèse de la règle fait avec IA
    val retour = Button("Retour")

    init {
        this.children.addAll(root)

        AnchorPane.setTopAnchor(root, 0.0)
        AnchorPane.setBottomAnchor(root, 0.0)
        AnchorPane.setLeftAnchor(root, 0.0)
        AnchorPane.setRightAnchor(root, 0.0)

        root.alignment = Pos.CENTER
        root.spacing = 50.0




        root.children.addAll(regle, texte, retour)


        val cssUrl = javaClass.getResource("/styles.css")?.toExternalForm()
        if (cssUrl != null) {
            this.stylesheets.add(cssUrl)
        } else {
            println("Erreur : Impossible de trouver le fichier styles.css")
        }

        // 2. Assigner les classes CSS aux composants
        this.styleClass.add("menu-background")   // Applique le fond sombre à l'AnchorPane
        regle.styleClass.add("titre-jeu")   // Style du du Titre
        retour.styleClass.add("bouton-menu") // Style du bouton retour

    }
    fun controleur(b : Button, action: EventHandler<ActionEvent>){
        b.onAction = action
    }

}