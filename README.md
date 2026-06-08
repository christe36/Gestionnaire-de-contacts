# Contacts Manager

## Description

Projet Java — **Exercice 1 : Le monde des objets**

Un gestionnaire de contacts qui permet d'ajouter et de rechercher des contacts par nom.

---


## Comment ça fonctionne

J'ai créé deux classes :

Contact : représente un contact avec un nom et un numéro de téléphone
ContactsManager : gère une liste de contacts dans un tableau de 500 éléments

Dans le main, j'ai créé 5 contacts, je les ai ajoutés avec addContact(),
puis j'ai recherché un contact par son nom avec searchContact() et affiché son numéro.

---

## Structure du projet

```
ContactsManager/
├── src/
│   ├── Contact.java          # Classe Contact (name, phoneNumber)
│   ├── ContactsManager.java  # Classe avec tableau myFriends + addContact + searchContact
│   └── Main.java             # Méthode main : création et recherche de contacts
└── README.md
```

---

## Classes

### `Contact`
| Attribut | Type | Description |
|---|---|---|
| `name` | String | Nom du contact |
| `phoneNumber` | String | Numéro de téléphone |

### `ContactsManager`
| Attribut / Méthode | Description |
|---|---|
| `myFriends` | Tableau de 500 contacts |
| `friendsCount` | Nombre de contacts ajoutés |
| `addContact(Contact)` | Ajoute un contact au tableau |
| `searchContact(String)` | Recherche un contact par nom |

---

## Exécution

```bash
cd src
javac Contact.java ContactsManager.java Main.java
java Main
```

### Résultat attendu
```
Contact trouvé : Bruno Diallo
Numéro de téléphone : 05 11 22 33 44
```
