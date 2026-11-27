
##   1. Analyse Structurelle

La classe partie est la classe centrale de ce diagramme. Cette classe est celle qui gère tous le jeu, la classe joueur n'étant ici que pour gérer les cartes des joueurs. Elle utilise la classe carte pour toutes les cartes de la partie, les numéros, les bonus et les cartes spéciale.

La classe Joueur quant à elle, est la classe qui gère le joueur, son score et son état dans la partie. Le score étant mis à jour grâce à la fonction updateScore.

La classe Carte est la classe mère de toutes les cartes du jeu, elle a trois enfants, Numero qui représente toutes les cartes à numero, ensuite, bonus qui peut être soit un multiplicateur du score soit une addition. finalement, Special, qui peut être Stop, SecondeChance et TroisALaSuite.

On a choisi d'utiliser une pile plutôt que deux listes pour la pioche car c'est plus optimiser au niveau de la mémoire et également car on avais envie d'utiliser ce qu'on a vue en cours.

# 2. Modélisation des données et des associations

  
      

**Classe Partie :** 

L'associativité qui va de la classe Partie à la classe Joueur, cette association prends en compte tout les joueurs (listeJoueurs) qui seront au minimum de deux (car on ne peut pas jouer tout seul) à jouer la Partie, quand à la Partie, si il n'y en pas cela veut dire qu'elle est à 0 sinon elle est à 1.

La flèche d'association qui part de la classe Partie à la classe Pile, cette association prend en compte la pioche est dans une pile.

**Classe Pile :** 

La flèche d'association qui part de la classe Pile jusqu'à la classe carte, cette association prends en compte le nombre de carte présent dans la pile (elle en possède toujours).

**Classe Joueur :** 

La flèche d'association qui part de la classe Joueur jusqu'à la classe abstraite Carte, cette association prend le nombre de Carte dans sa main (main) où le joueur possédera au minimum une Carte.

**Classe Carte :** 

La flèche d'association qui part de la classe Joueur jusqu'à la classe abstraite Carte, cette association prend le nombre de Carte dans sa main (main) où la carte possédera de 0 jusqu'au maximum de carte disponible.

  
**listeJoueurs :** 

Cette liste permet d'identifier chaque joueurs sous forme d'une liste et ainsi pouvoir avoir son nombre tout en ayant des informations sur les joueurs

**main:**

Cette liste permet d'avoir les informations sur la main ( et ainsi avoir le nombre de carte total dans sa main disponible. 

# 3. La hiérarchie et le Polymorphisme 

La classe abstraite Classe est nécessaire car elle prend en compte toutes les cartes, sauf que celle-ci ont différentes fonctions qu'on spécialise en classe Numéro, classe abstraite Bonus, classe abstraite Special. 

La classe abstraite bonus est abstraite car elle se spécialise en deux classe, la classe Multiplication et la classe Addition afin de les regrouper en un type de Carte. 

C'est le même principe pour la classe abstraite Special, qui elle, est spécialisé en trois Classe: Stop, SecondeChance, TroisAlaSuite. 

Finalement, cette arborescence est un moyen de structurer et d'organiser un travail afin de ne pas se compliquer à faire des méthodes plus compliqués à coder, cetet srtucuturation permet la lisibilité du diagramme mais aussi de bien répartir chaque Classe.

## 4. Le Comportement

La partie commence avec la classe Partie, avec ces joueurs. Ensuite, chaque joueur pioche une carte qui peut être soit un Numero, soit un Bonus (Multiplication, Addition), soit une carte Special (Stop, SecondeChance, TroisALaSuite). Ensuite chaque joueur va piocher une seconde carte et si cette carte est un doublon ce que nous verront avec la méthode verifierDoublon de Joueur, le joueur en question est éliminer, chaque joueur à le choix a chaque tour de s’arrêter ou non. Au bout d'un temps, les joueurs arriverons possiblement à 7 cartes, si c'est le cas, le joueur si il n'a aucun doublon dans ses cartes recevra 15 points bonus et arretera la partie (Flip 7) .

Dans la classe Joueur, la méthode choisirActionTirerCarte sert à savoir si un joueur souhaite continuer ou bien s'arrêter et encaisser les points, elle return un boolean qui est true si le joueur continue et false sinon. La classe verifierDoublon quant à elle, vérifie si des doublons sont présent dans la liste des cartes du joueur, si c'est le cas, elle le fait mourir dans le jeu pour le tour. Elle vérifie également si un joueur a 7 cartes différentes, si c'est le cas, il lui donne 15 points bonus par le biais de la fonction updateScore. La méthode verifierDoublon est en quelque sorte le centre des méthodes de Joueur. 

**IMPORTANT : Notre structure a été fait avec IA (pas le contenue présent)**