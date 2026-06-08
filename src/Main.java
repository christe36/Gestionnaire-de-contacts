public class Main {

    public static void main(String[] args) {

        // Étape 1 : Créer l'objet ContactsManager
        ContactsManager myContactsManager = new ContactsManager();

        // Étape 2-5 : Contact 1
        Contact contact1 = new Contact();
        contact1.name = "Alice Koné";
        contact1.phoneNumber = "07 01 02 03 04";
        myContactsManager.addContact(contact1);

        // Contact 2
        Contact contact2 = new Contact();
        contact2.name = "Bruno Diallo";
        contact2.phoneNumber = "05 11 22 33 44";
        myContactsManager.addContact(contact2);

        // Contact 3
        Contact contact3 = new Contact();
        contact3.name = "Chloé Ouédraogo";
        contact3.phoneNumber = "01 55 66 77 88";
        myContactsManager.addContact(contact3);

        // Contact 4
        Contact contact4 = new Contact();
        contact4.name = "David Traoré";
        contact4.phoneNumber = "07 99 88 77 66";
        myContactsManager.addContact(contact4);

        // Contact 5
        Contact contact5 = new Contact();
        contact5.name = "Eva Mensah";
        contact5.phoneNumber = "05 44 33 22 11";
        myContactsManager.addContact(contact5);

        // Étape 7 : Rechercher un contact et afficher son numéro de téléphone
        Contact found = myContactsManager.searchContact("Bruno Diallo");

        if (found != null) {
            System.out.println("Contact trouvé : " + found.name);
            System.out.println("Numéro de téléphone : " + found.phoneNumber);
        } else {
            System.out.println("Contact introuvable.");
        }
    }
}
