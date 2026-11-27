package Controlleur

import EnPartie.EnPartie
import Vue.AjouterJoueur

import Joueur
import Menu_Principal.Controleur.CJouerMenue
import Menu_Principal.Controleur.CParametreMenu
import Menu_Principal.Controleur.CQuitterMenue
import Menu_Principal.Controleur.CReglesMenu
import Menu_Principal.MenuPrincipal

import iut.info1.flip7.Flip7
import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import javafx.scene.control.Alert

class ControlleurContinuer(vue : AjouterJoueur, scene : Scene, listJoueur : MutableList<Joueur>) : EventHandler<ActionEvent> {
    private var vue : AjouterJoueur
    private var scene : Scene
    private var listJoueur : MutableList<Joueur>

    init {
        this.vue = vue
        this.scene = scene
        this.listJoueur = listJoueur
    }

    override fun handle(event: ActionEvent) {
        val menu = MenuPrincipal()

        if (listJoueur.size < 2) {
            val alert = Alert(Alert.AlertType.ERROR)
            alert.title = "Pas assez de Joueurs"
            alert.contentText = "Il y a moins de deux Joueurs pour cette partie, veuillez en rajouter"
            alert.show()
        }

        val partie = EnPartie()
        val pioche = createPioche()
        val model = Flip7(listJoueur.size, listJoueur, pioche.shuffled())

        menu.contoleur(menu.jouer, CJouerMenue(menu, scene, model, listJoueur, partie))
        menu.contoleur(menu.parametre, CParametreMenu(menu, scene, model, listJoueur, partie))
        menu.contoleur(menu.regles, CReglesMenu(menu, scene, model, listJoueur, partie))
        menu.contoleur(menu.quitter, CQuitterMenue(menu))

        scene.root = menu
    }
}

var listPlus = listOf(2,4,6,8,10)
var listBonus2ndChance = listOf<Carte>(
    Carte2ndeChance(),
    Carte2ndeChance(),
    Carte2ndeChance())
var listBonusStop = listOf<Carte>(
    CarteStop(),
    CarteStop(),
    CarteStop())
var listBonus3aLaSuite = listOf<Carte>(
    Carte3aLaSuite(),
    Carte3aLaSuite(),
    Carte3aLaSuite())

fun createPioche(avecNum : Boolean = true, avecMult : Boolean = true, avecPlus : Boolean = true, avecBonus : Boolean = true, avecBonus3 : Boolean = true, avecBonusStop: Boolean = true, avecBonus2: Boolean = true) : MutableList<Carte> {
    val pioche = mutableListOf<Carte>()

    if (avecNum) {
        pioche.add(CarteNum(0))
        for (i in 1..12) {
            for (j in 0 until i) {
                pioche.add(CarteNum(i))
            }
        }
    }

    if (avecMult) {
        pioche.add(CarteBonusMultiplie())
    }

    if (avecPlus) {
        for (k in listPlus) {
            pioche.add(CarteBonusPlus(k))
        }
    }

    if (avecBonus) {

        if (avecBonus3) {
            for (l in listBonus3aLaSuite) {
                pioche.add(l)
            }
        }

        if (avecBonusStop) {
            for (l in listBonusStop) {
                pioche.add(l)
            }
        }

        if (avecBonus2) {
            for (l in listBonus2ndChance) {
                pioche.add(l)
            }
        }
    }

    return pioche
}