
# Documents de conception des tests

### Quelque Table de décisions :

![img.png](img.png)

===============================================================================================================

![img_1.png](img_1.png)

===============================================================================================================

![img_2.png](img_2.png) 
===============================================================================================================

### Analyse de la testabilité :

## 1. Décomposabilité

- Points forts :
    - Classe Claire: L’UML sépare bien les classe clés (etats, cartes, exception). Le calcul de score et de vérification de pioche/main est dans OutilsCarte, ce qui permet de tester les règles du jeu sans s’ancombrer de toute la logique complexe de la classe centrale Flip7.
    - Hiérarchie des cartes : L'héritage permet de tester simplement chaque comportement spécifique des différente carte.
- Points faibles :
    - Flip7 : La classe Flip7 concentre beaucoup trop de méthode clés (gestion des joueurs, de la pioche, de la défausse, des états du jeu). Donc elle a beaucoup d’associations complexes vers presque toutes les classes du diagramme, rendant les test difficile pour des tests unitaires purs.

## 2. Contrôlabilité

- Points forts :
    - Constructeurs utile : Le constructeur de Flip7 accepte en paramètres la liste des joueurs (Joueur), le jeu de cartes (carte). Cela facilite grandement l'injection de dépendances (comme un deck de cartes prédéfini ou des mocks pour tester des scénarios précis).
- Points faibles :
    - Effets de bord des méthodes complexes : Les méthodes comme joueurCourantCible3aLaSuite ou joueurCourantCibleStop dépendent de l'état du systéme (la main actuelle, l'état du joueur). Mettre le système une configuration exacte pour tester une transition d'état est un peut long.

## 3. Observabilité

- Points forts :
    - Attributs {readOnly} : Pratiquement toutes les variables importantes de Flip7 (nbJoueurs, scoreFinPartie, taillePioche, score, main, deffausse) sont en lecture seul. Ce qui permet d'inspecter l'état exact du jeu après chaque action sans altérer l'encapsulation.
    - Gestion explicite des exceptions : Le diagramme (et la doc) donne une liste claire d'exceptions. Pour les cas limites (entrées invalides, mauvais état de jeu) c’est super pratiques, car on peut tester précisément si la bonne exception est levée au et si c’est au bon moment.
- Poits faibles :
    - Association manquante : Certaine méthodes throws des exception. Mais se n’est pas préciser sur le diagramme UML, que 	dans la doc. Se qui peut être confus si on ne fait pas attention.



## 4. Simplicité

- Points fort :
    - UML :  Le diagrame UML est claire.
- Points faibles :
    - Complexité de Flip7: Les combinaisons possibles entre EtatPartie  et EtatJoueur de chaque joueur créent beaucoup de combinaison de cas de test et de scénario pour s'assurer qu'aucune transition d'état invalide n'est possible.

### Implémentation des test unitaire:

###### Classe Carte2ndChance / Carte3aLaSuite/ CarteStop/ CarteMultiplie:

La classe seconde chance a 3 méthode : estCarte2ndeChance, equals, et toString.

Pour tester estCarte2ndeChance, on a crée une instance de toutes les cartes possibles (3 à la suite, seconde chance, stop, carte numéro 2, multiplier, plus 2). La valeur des cartes numéro et des carte plus n'influe pas sur leur type, on peut donc prendre n’importe quelle numéro qui correspond a la spécification. Ensuite, on a fait une suite d'assertion pour tester si la fonction renvoyais true uniquement quant la carte était de type estCarte2ndeChance.

Pour tester compareTo  on est parti sur le même principe d'avoir tous les types de cartes, encore une fois ici les valeur des carte numéro et plus n'ont pas d'importance car la carte seconde chance n'a pas de valeur. Ensuite, on fait une série d'assertion pour tester si la fonction renvoyait 0 uniquement si l'autre carte est aussi une carte seconde chance. On a aussi fait la méthode equals sur le même principe

Pour tester toString  on vérifie juste que  carte.toString  renvoie "\[Carte 2nde chance\]"

En suivant la même logique on a fait les classe Carte3aLaSuite et CarteStop, CarteBonusMultiplie.

De plus pour les reste des classe carte on suis la même logique pour les même fonction. Mais il reste quelque différence

###### Classe CarteBonusPlus :

La classe carte bonus plus possède 3 méthode : estCarteBonusPlus, equals et toString

Pour tester estCarteBonusPlus / toString : même chose que estCarte2ndeChance avec pour string :\[Carte Bonus +{valeur}\].

Pour tester compareTo, on part du même principe que Carte2ndeChance, or cette fois-ci la valeur est importante, les valeurs doivent être les mêmes.

###### Classe CarteNum :

La classe CarteNum possède 4 méthodes : estCarteNum, equals, toString et compareTo

Pour tester estCarteNum /  toString : même chose que estCarte2ndeChance avec pour string :\[Carte Num {valeur}\].

Pour tester compareTo, on part du même principe que Carte2ndeChance, or cette fois-ci la valeur est importante, les valeurs doivent être les mêmes.

###### Classe OutilsCarte :

Pour commencer, j'ai décidé de codé une fonction createPioche ce qui me permet de crée une pioche remplie et de choisir ce que je souhaite ajouter ou non à cette pioche.

La classe OutilsCarte possède 4 méthodes : verifiePiocheInitiale, verifieMainCorrecte, calculScore et estFlip7

Pour tester verifiePiocheInitiale, plusieurs méthode de tests ont été implémenter, plusieurs qui viennent vérifier si il y a trop de carte, d'autre qui vérifie si il n'y à pas assez de certaines cartes. Ce fonctionnement s'applique à toutes les cartesBonus ainsi que les cartes Numéro et les cartes Spéciales.

Pour tester verifieMainCorrecte, de la mếme façons que pour verifiePioche, des méthodes de tests ont été implémenter pour vérifier le nombre de carte dans la main ainsi que la quantité de chaque carte et qui assertThrow des MainInvalideException si la main n'est pas valide.

Pour tester estFlip7, on a implémenter deux méthodes de test, une qui vérifie le résultat quant la main contient bien 7 cartes numéro différentes, une autre pour quant il n'y a que 6 cartes numéro et une dernière quant il a 8 carte numéro, cette dernière throw donc une MainInvalideException.

Finalement, pour tester calculScore, c'est pratiquement pareil que pour estFlip7 mais ou on assert un Int et pas des Throw MainInvalideException.

###### Classe Flip7

La classe Flip7 est l'orchestre du jeu. Elle sert a gerer tout les element d'une partie: Les joueurs, les cartes, la defausse, l'état et les parametres de la partie.

Pour tester le constructeur, nous avons implémenté plusieurs méthodes afin de vérifier la bonne gestion des exceptions liées aux joueurs. On vérifie ainsi qu'un NombreJoueursInvalideException est levé si la liste contient trop ou pas assez de joueurs (hors des limites du jeu), et qu'un ListeJoueursInvalideException apparaît en cas d'incohérence entre le nombre attendu et le nombre réel de joueurs fournis.

Pour tester l'initialisation et le cycle de jeu de base, on instancie une partie standard afin de vérifier avec des assertions simples que le nombre de joueurs est correct, que l'état initial de la partie est bien ATTENTE_CHOIX_JOUEUR, et que le premier joueur possède l'état JOUE_ENCORE. On teste également la méthode joueurCourantDitStop pour s'assurer qu'elle passe correctement la main au joueur suivant.

Pour valider le mécanisme de pioche, nous avons mis en place des tests basés sur des decks de cartes prédéfinis. On vérifie qu'une pioche standard maintient l'état du jeu en attente d'un choix, tandis que la pioche de cartes spéciales modifie les transitions d'état de la partie. Ainsi, piocher une CarteStop ou une Carte3aLaSuite doit immédiatement faire basculer la partie respectivement en ATTENTE_CIBLE_STOP ou ATTENTE_CIBLE_3SUITE. On s'assure ensuite que l'appel des méthodes de ciblage adéquates (comme joueurCourantCibleStop) résout l'action et ramène le jeu à son état normal.

Enfin, pour tester la fin d'une manche et le passage à la suivante, on simule un enchaînement de choix "Stop" par tous les joueurs. On vérifie par des assertions que l'état bascule bien en MANCHE_TERMINEE, que la méthode scoreManche calcule et distribue correctement les points tout en faisant passer l'état à NOUVELLE_MANCHE, et qu'enfin l'appel à nouvelleManche réinitialise proprement le cycle en réactivant l'état ATTENTE_CHOIX_JOUEUR. Pour blinder la robustesse, un test d'exception vérifie qu'un appel de méthode interdit (comme cibler une carte spéciale alors que ce n'est pas le moment) lève bien un EtatPartieInvalideException.

###### Classe Joueur :

La classe Joueur possede une seule méthode: donneNom

Pour tester donneNom, on a juste à vérifer que le la fonction retourn bien le nom du joueur pris en paramètre par la classe joueur, c'est-à-dire le bon type et le bon contenue. 