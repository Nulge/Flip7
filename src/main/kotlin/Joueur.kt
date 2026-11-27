import iut.info1.flip7.IJoueur


class Joueur(nom : String) : IJoueur {
    var nom : String
        private set
    init {
        this.nom = nom
    }

    override fun donneNom(): String {
        return this.nom
    }
}