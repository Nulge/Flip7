package EnPartie

import iut.info1.flip7.cartes.Carte
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import javafx.scene.control.Label

interface IVuePartie {
    val pause: Button
    val pioche: Button
    val stop: Button
    val suivant: Button
    val newManche: Button
    val textManche: Label
    val carte_3: Label
    val carte_stop: Label

    val joueur_1: Button
    val joueur_2: Button
    val joueur_3: Button
    val joueur_4: Button

    fun controlleur(b: Button, action: EventHandler<ActionEvent>)
    fun updateMain_bottom(cartes: List<Carte>)
    fun updateMain_top(cartes : List<Carte>)
    fun updateMain_left(cartes : List<Carte>)
    fun updateMain_right(cartes : List<Carte>)
    fun updateScore_right(joueur : String, score : Int)
    fun updateScore_left(joueur : String, score : Int)
    fun updateScore_top(joueur : String, score : Int)
    fun updateScore_bottom(joueur : String, score : Int)
    fun updateButonCentre1(nom : String)
    fun updateButonCentre2(nom : String)
    fun updateButonCentre3(nom : String)
    fun updateButonCentre4(nom : String)
}
//idée de l'interface vient de l'ia gemini, elle sert ici à faciliter les contrôleur sans prendre se soucier du nombre de joueur,
//donc dans les paramètres de chacunes de mes classes, on aura IVuePartie à la place de EnPartie afin de tous regrouper