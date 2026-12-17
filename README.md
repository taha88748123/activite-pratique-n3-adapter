# Activité Pratique N°3 – Design Pattern Adapter

> Module Design Patterns – ENSET Mohammedia – Implémentation inspirée du TP
> `TP3-Design-Pattern-Adapter` de charly-zoungrana et de la vidéo
> *Pattern Adapter* du Pr. Mohamed YOUSSFI.

## 1. Objectif

Faire collaborer des composants aux interfaces incompatibles : une **Unité Centrale**
qui ne connaît que l'interface **VGA** (`print(String)`) et des périphériques **HDMI**
(`view(byte[])`). L'adaptateur convertit `String` → `byte[]` et délègue l'appel.

## 2. Diagramme de classes

![Diagramme de classes](docs/diagramme-classes.png)

| Élément | Rôle GoF |
|---|---|
| `VGA` | Interface cible (*Target*) : `print(String message)`. |
| `HDMI` | Interface de l'adaptee : `view(byte[] data)`. |
| `UniteCentrale` | Client couplé uniquement à `VGA`. |
| `Ecran`, `VideoProjecteur` | Périphériques VGA natifs. |
| `TV` | Périphérique HDMI (adaptee). |
| `SuperVP` | Périphérique hybride VGA + HDMI. |
| `VGAHDMIAdapter` | **Adaptateur d'objet** (composition) : implémente `VGA` et référence un `HDMI` (changeable via `setHdmi`). |
| `VGAHDMIAdapterH` | **Adaptateur de classe** (héritage) : hérite de `TV` et implémente `VGA`. |

### Comparaison des deux variantes

| Critère | `VGAHDMIAdapter` (composition) | `VGAHDMIAdapterH` (héritage) |
|---|---|---|
| Mécanisme | `has-a` : possède un `HDMI` | `is-a` : hérite de `TV` |
| Couplage | Faible (interface `HDMI`) | Fort (classe concrète `TV`) |
| Polymorphisme | Adapte `TV`, `SuperVP`, tout `HDMI` | Limité à `TV` et ses sous-classes |
| Changement à chaud | Oui (`setHdmi`) | Non |
| Objets en mémoire | 2 | 1 |

## 3. Structure

```text
Activite_Pratique_N3_Adapter/
├── pom.xml
├── README.md
├── docs/diagramme-classes.png
└── src
    ├── main/java/ma/enset
    │   ├── Main.java
    │   ├── adapter/VGAHDMIAdapter.java, VGAHDMIAdapterH.java
    │   └── computer/VGA.java, HDMI.java, UniteCentrale.java, Ecran.java,
    │                VideoProjecteur.java, TV.java, SuperVP.java
    └── test/java/ma/enset/AdapterTest.java
```

## 4. Exécution

```bash
mvn compile
java -cp target/classes ma.enset.Main
```

Le `Main` enchaîne : `Ecran`, `VideoProjecteur`, `TV` via l'adaptateur de composition,
`SuperVP` en VGA direct, `SuperVP` via l'adaptateur (preuve du polymorphisme sur `HDMI`),
puis `VGAHDMIAdapterH`.

Extrait :

```text
*************************************
........................... Adapter .....................
?????????????????? TV ????????????????????????
Bonjour
??????????????????? TV ?????????????????????????
........................... Adapter .....................
*************************************
```

## 5. Tests

```bash
mvn test
```

6 tests vérifient : adaptation d'une TV par composition, polymorphisme sur `HDMI`
(`SuperVP`), adaptation par héritage (`instanceof TV` et `VGA`), conversion
`String → byte[]` sans altération (UTF-8), erreurs de configuration et dépendance
du client à la seule interface `VGA`.
