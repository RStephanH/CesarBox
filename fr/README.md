# CesarBox - Fonctionnement du code (Français)

Ce document explique le **fonctionnement du code** (pas l'interface terminal).

## Flux d'exécution

1. `Main` crée `AppController` avec la clé par défaut `3`.
2. `AppController` crée :
   - `CipherEngine` (modèle, logique de chiffrement)
   - `TuiView` (vue, entrées/sorties uniquement)
3. `AppController.run()` lance la boucle principale :
   - lit l'action utilisateur
   - redirige vers chiffrer / déchiffrer / changer la clé
   - appelle le modèle puis renvoie le résultat

## Responsabilités par couche

- `model/CipherEngine.java` : algorithme de César et normalisation de clé.
- `controller/AppController.java` : orchestration de l'application.
- `view/TuiView.java` : entrées/sorties terminal uniquement.

Le contrôleur ne fait pas les calculs de chiffrement, et le modèle n'affiche rien.

## Algorithme de chiffrement

`CipherEngine` conserve la clé `k` normalisée dans `[0..25]` :

`normalizeShift(k) = ((k % 26) + 26) % 26`

Cela garantit un comportement correct pour :
- les clés négatives (`-1 -> 25`)
- les grandes clés (`299 -> 13`)

Règles de traitement :
- décale `A-Z` dans la plage majuscule
- décale `a-z` dans la plage minuscule
- conserve les caractères non alphabétiques (espaces, chiffres, ponctuation)

Le déchiffrement applique le décalage inverse :

`decrypt(text) = process(text, 26 - k)`

## Comportement de validation

- Un texte vide ou nul est rejeté dans `CipherEngine.process(...)` via `IllegalArgumentException`.
- `AppController` intercepte cette exception et transmet le message à la vue.
- Chaque changement de clé passe par la normalisation avant stockage.
