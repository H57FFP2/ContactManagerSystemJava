import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte action;

        // contact arrays
        ArrayList<Contact> contacts = new ArrayList<>();
        ArrayList<ContactPerso> contactsPerso = new ArrayList<>();
        ArrayList<ContactPro> contactsPro = new ArrayList<>();

        // Favorites arrays
        ArrayList<Contact> favorites = new ArrayList<>();
        ArrayList<ContactPerso> favoritesPerso = new ArrayList<>();
        ArrayList<ContactPro> favoritesPro = new ArrayList<>();

        while (true) {
            System.out.println("##############################");
            System.out.println("### Contact Manager System ###");
            System.out.println("##############################\n");

            System.out.println("1. Add a new contact.");
            System.out.println("2. Remove a contact from the contact list.");
            System.out.println("3. Show contact list.");
            System.out.println("4. Show favorite contact list.");
            System.out.println("5. Modify a contact.");
            System.out.println("6. Quit program.\n");

            while (true) {
                System.out.print("Action: ");

                if (!sc.hasNextByte()) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.next();
                    continue;
                }

                action = sc.nextByte();
                sc.nextLine();

                if (action < 1 || action > 6) {
                    System.out.println("Invalid action. Please choose between 1 and 6.");
                    continue;
                }

                break;
            }

            switch (action){
                case 1:
                    addContact(sc, contacts, contactsPerso, contactsPro, favorites, favoritesPerso, favoritesPro);
                    break;
                case 2:
                    removeContact(sc, contacts, contactsPerso, contactsPro, favorites, favoritesPerso, favoritesPro);
                    break;
                case 3:
                    showContacts(sc, contacts, contactsPerso, contactsPro);
                    break;
                case 4:
                    showFavorites(sc, favorites, favoritesPerso, favoritesPro);
                    break;
                case 5:
                    modifyContact(sc, contacts, contactsPerso, contactsPro, favorites, favoritesPerso, favoritesPro);
                    break;
                case 6:
                    sc.close();
                    System.exit(0);
            }
        }
    }

    public static void modifyContact(Scanner sc, ArrayList<Contact> contacts, ArrayList<ContactPerso> contactsPerso, ArrayList<ContactPro> contactsPro, ArrayList<Contact> favorites, ArrayList<ContactPerso> favoritesPerso, ArrayList<ContactPro> favoritesPro) {
        System.out.println("### Contacts to display. ###");
        System.out.println("1. All contacts");
        System.out.println("2. Personal contacts only");
        System.out.println("3. Professional contacts only");
        System.out.println("4. Favorites contacts only");
        System.out.println("5. Cancel\n");

        String choice;
        while (true) {
            System.out.print("Choice: ");
            choice = sc.nextLine().trim();
            if (choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4") || choice.equals("5")) {
                break;
            }
            System.out.println("Invalid choice. Please enter 1, 2, 3, 4 or 5.");
        }

        if (choice.equals("5")) return;

        Contact toModify = null;

        if (choice.equals("1")) {
            if (contacts.isEmpty()) {
                System.out.println("No contacts found.\n");
                return;
            }
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contacts.get(i).showContactInfo();
                System.out.println();
            }
            while (true) {
                System.out.print("Enter contact number to modify: ");
                try {
                    int index = sc.nextInt();
                    sc.nextLine();
                    if (index >= 1 && index <= contacts.size()) {
                        toModify = contacts.get(index - 1);
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + contacts.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        } else if (choice.equals("2")) {
            if (contactsPerso.isEmpty()) {
                System.out.println("No personal contacts found.\n");
                return;
            }
            for (int i = 0; i < contactsPerso.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contactsPerso.get(i).showContactInfo();
                System.out.println();
            }
            while (true) {
                System.out.print("Enter contact number to modify: ");
                try {
                    int index = sc.nextInt();
                    sc.nextLine();
                    if (index >= 1 && index <= contactsPerso.size()) {
                        toModify = contactsPerso.get(index - 1);
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + contactsPerso.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        } else if (choice.equals("3")) {
            if (contactsPro.isEmpty()) {
                System.out.println("No professional contacts found.\n");
                return;
            }
            for (int i = 0; i < contactsPro.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contactsPro.get(i).showContactInfo();
                System.out.println();
            }
            while (true) {
                System.out.print("Enter contact number to modify: ");
                try {
                    int index = sc.nextInt();
                    sc.nextLine();
                    if (index >= 1 && index <= contactsPro.size()) {
                        toModify = contactsPro.get(index - 1);
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + contactsPro.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        } else {
            if (favorites.isEmpty()) {
                System.out.println("No favorite contacts found.\n");
                return;
            }
            for (int i = 0; i < favorites.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                favorites.get(i).showContactInfo();
                System.out.println();
            }
            while (true) {
                System.out.print("Enter contact number to modify: ");
                try {
                    int index = sc.nextInt();
                    sc.nextLine();
                    if (index >= 1 && index <= favorites.size()) {
                        toModify = favorites.get(index - 1);
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + favorites.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        }

        // Menu de modification en fonction du type
        // ##### CONTACT #####
        if (contactsPerso.contains(toModify)) {
            // cast toModify de Contact à ContactPerso
            ContactPerso contact = (ContactPerso) toModify;
            System.out.println("1. First name");
            System.out.println("2. Last name");
            System.out.println("3. Phone number");
            System.out.println("4. Note");
            System.out.println("5. Favorite");
            System.out.println("6. Cancel\n");

            String field;
            while (true) {
                System.out.print("Field to modify: ");
                field = sc.nextLine().trim();
                if (field.equals("1") || field.equals("2") || field.equals("3") || field.equals("4") || field.equals("5") || field.equals("6")) {
                    break;
                }
                System.out.println("Invalid choice. Please enter 1, 2, 3, 4, 5 or 6.");
            }

            if (field.equals("1")) {
                while (true) {
                    System.out.print("New first name: ");
                    String value = sc.nextLine().trim();
                    if (!value.isEmpty() && value.matches("[a-zA-ZÀ-ÿ\\-']+")) {
                        contact.setFirstName(value);
                        break;
                    }
                    System.out.println("Invalid first name. Letters only, cannot be empty.");
                }
            } else if (field.equals("2")) {
                while (true) {
                    System.out.print("New last name: ");
                    String value = sc.nextLine().trim();
                    if (!value.isEmpty() && value.matches("[a-zA-ZÀ-ÿ\\-']+")) {
                        contact.setLastName(value);
                        break;
                    }
                    System.out.println("Invalid last name. Letters only, cannot be empty.");
                }
            } else if (field.equals("3")) {
                while (true) {
                    System.out.print("New phone number (10 digits): ");
                    String value = sc.nextLine().trim().replaceAll("[\\s\\-()]", "");
                    if (value.matches("\\d{10}")) {
                        contact.setNumber(value);
                        break;
                    }
                    System.out.println("Invalid number. Please enter 10 digits.");
                }
            } else if (field.equals("4")) {
                System.out.print("New note (or press Enter to clear note): ");
                contact.setNote(sc.nextLine());
            } else if (field.equals("5")) {
                while (true) {
                    System.out.print("Add to favorites? (yes/no): ");
                    String fav = sc.nextLine().trim().toLowerCase();
                    if (fav.equals("yes") || fav.equals("y") || fav.equals("ye") || fav.equals("oui") || fav.equals("o")) {
                        if (!contact.getIsFavorite()) {
                            contact.setIsFavorite(true);
                            favorites.add(contact);
                            favoritesPerso.add(contact);
                        }
                        break;
                    } else if (fav.equals("no") || fav.equals("n") || fav.equals("non")) {
                        if (contact.getIsFavorite()) {
                            contact.setIsFavorite(false);
                            favorites.remove(contact);
                            favoritesPerso.remove(contact);
                        }
                        break;
                    }
                    System.out.println("Invalid answer. Please enter yes or no.");
                }
            } else {
                return;
            }
        } else {
            // #### ContactPro #####
            ContactPro contact = (ContactPro) toModify;
            System.out.println("1. First name");
            System.out.println("2. Last name");
            System.out.println("3. Phone number");
            System.out.println("4. Note");
            System.out.println("5. Favorite");
            System.out.println("6. Company");
            System.out.println("7. Rank");
            System.out.println("8. Cancel\n");

            String field;
            while (true) {
                System.out.print("Field to modify: ");
                field = sc.nextLine().trim();
                if (field.equals("1") || field.equals("2") || field.equals("3") || field.equals("4") || field.equals("5") || field.equals("6") || field.equals("7") || field.equals("8")) {
                    break;
                }
                System.out.println("Invalid choice. Please enter 1 to 8.");
            }

            if (field.equals("1")) {
                while (true) {
                    System.out.print("New first name: ");
                    String value = sc.nextLine().trim();
                    if (!value.isEmpty() && value.matches("[a-zA-ZÀ-ÿ\\-']+")) {
                        contact.setFirstName(value);
                        break;
                    }
                    System.out.println("Invalid first name. Letters only, cannot be empty.");
                }
            } else if (field.equals("2")) {
                while (true) {
                    System.out.print("New last name: ");
                    String value = sc.nextLine().trim();
                    if (!value.isEmpty() && value.matches("[a-zA-ZÀ-ÿ\\-']+")) {
                        contact.setLastName(value);
                        break;
                    }
                    System.out.println("Invalid last name. Letters only, cannot be empty.");
                }
            } else if (field.equals("3")) {
                while (true) {
                    System.out.print("New phone number (10 digits): ");
                    String value = sc.nextLine().trim().replaceAll("[\\s\\-()]", "");
                    if (value.matches("\\d{10}")) {
                        contact.setNumber(value);
                        break;
                    }
                    System.out.println("Invalid number. Please enter 10 digits.");
                }
            } else if (field.equals("4")) {
                System.out.print("New note (press Enter to clear): ");
                contact.setNote(sc.nextLine());
            } else if (field.equals("5")) {
                while (true) {
                    System.out.print("Add to favorites? (yes/no): ");
                    String fav = sc.nextLine().trim().toLowerCase();
                    if (fav.equals("yes") || fav.equals("y") || fav.equals("ye") || fav.equals("oui") || fav.equals("o")) {
                        if (!contact.getIsFavorite()) {
                            contact.setIsFavorite(true);
                            favorites.add(contact);
                            favoritesPro.add(contact);
                        }
                        break;
                    } else if (fav.equals("no") || fav.equals("n") || fav.equals("non")) {
                        if (contact.getIsFavorite()) {
                            contact.setIsFavorite(false);
                            favorites.remove(contact);
                            favoritesPro.remove(contact);
                        }
                        break;
                    }
                    System.out.println("Invalid answer. Please enter yes or no.");
                }
            } else if (field.equals("6")) {
                while (true) {
                    System.out.print("New company: ");
                    String value = sc.nextLine().trim();
                    if (!value.isEmpty()) {
                        contact.setCompany(value);
                        break;
                    }
                    System.out.println("Invalid company. Cannot be empty.");
                }
            } else if (field.equals("7")) {
                while (true) {
                    System.out.print("New rank: ");
                    String value = sc.nextLine().trim();
                    if (!value.isEmpty()) {
                        contact.setRank(value);
                        break;
                    }
                    System.out.println("Invalid rank. Cannot be empty.");
                }
            } else {
                return;
            }
        }

        System.out.println("Contact modified successfully!\n");
    }

    public static void removeContact(Scanner sc, ArrayList<Contact> contacts, ArrayList<ContactPerso> contactsPerso, ArrayList<ContactPro> contactsPro, ArrayList<Contact> favorites, ArrayList<ContactPerso> favoritesPerso, ArrayList<ContactPro> favoritesPro) {
        System.out.println("### Contacts to display. ###");
        System.out.println("1. All contacts");
        System.out.println("2. Personal contacts only");
        System.out.println("3. Professional contacts only");
        System.out.println("4. Favorites contacts only");
        System.out.println("5. Cancel\n");

        String choice;
        while (true) {
            System.out.print("Choice: ");
            choice = sc.nextLine().trim();
            if (choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4") || choice.equals("5")) {
                break;
            }
            System.out.println("Invalid choice. Please enter 1, 2, 3, 4 or 5.");
        }

        if (choice.equals("5")) return;

        if (choice.equals("1")) {
            if (contacts.isEmpty()) {
                System.out.println("No contacts found.\n");
                return;
            }
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contacts.get(i).showContactInfo();
                System.out.println();
            }
            int index;
            while (true) {
                System.out.print("Enter contact number to remove: ");
                try {
                    index = sc.nextInt();
                    if (index >= 1 && index <= contacts.size()) {
                        Contact toRemove = contacts.get(index - 1);
                        contacts.remove(toRemove);
                        contactsPerso.remove(toRemove);
                        contactsPro.remove(toRemove);
                        favorites.remove(toRemove);
                        favoritesPerso.remove(toRemove);
                        favoritesPro.remove(toRemove);
                        System.out.println("Contact removed successfully!\n");
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + contacts.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        } else if (choice.equals("2")) {
            if (contactsPerso.isEmpty()) {
                System.out.println("No personal contacts found.\n");
                return;
            }
            for (int i = 0; i < contactsPerso.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contactsPerso.get(i).showContactInfo();
                System.out.println();
            }
            int index;
            while (true) {
                System.out.print("Enter contact number to remove: ");
                try {
                    index = sc.nextInt();
                    if (index >= 1 && index <= contactsPerso.size()) {
                        ContactPerso toRemove = contactsPerso.get(index - 1);
                        contacts.remove(toRemove);
                        contactsPerso.remove(toRemove);
                        favorites.remove(toRemove);
                        favoritesPerso.remove(toRemove);
                        System.out.println("Contact removed successfully!\n");
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + contactsPerso.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        } else if (choice.equals("3")) {
            if (contactsPro.isEmpty()) {
                System.out.println("No professional contacts found.\n");
                return;
            }
            for (int i = 0; i < contactsPro.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contactsPro.get(i).showContactInfo();
                System.out.println();
            }
            int index;
            while (true) {
                System.out.print("Enter contact number to remove: ");
                try {
                    index = sc.nextInt();
                    if (index >= 1 && index <= contactsPro.size()) {
                        ContactPro toRemove = contactsPro.get(index - 1);
                        contacts.remove(toRemove);
                        contactsPro.remove(toRemove);
                        favorites.remove(toRemove);
                        favoritesPro.remove(toRemove);
                        System.out.println("Contact removed successfully!\n");
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + contactsPro.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        } else {
            if (favorites.isEmpty()) {
                System.out.println("No favorite contacts found.\n");
                return;
            }
            for (int i = 0; i < favorites.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                favorites.get(i).showContactInfo();
                System.out.println();
            }
            int index;
            while (true) {
                System.out.print("Enter contact number to remove: ");
                try {
                    index = sc.nextInt();
                    if (index >= 1 && index <= favorites.size()) {
                        Contact toRemove = favorites.get(index - 1);
                        contacts.remove(toRemove);
                        contactsPerso.remove(toRemove);
                        contactsPro.remove(toRemove);
                        favorites.remove(toRemove);
                        favoritesPerso.remove(toRemove);
                        favoritesPro.remove(toRemove);
                        System.out.println("Contact removed successfully!\n");
                        break;
                    }
                    System.out.println("Invalid number. Please choose between 1 and " + favorites.size() + ".");
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        }
    }

    public static void showFavorites(Scanner sc, ArrayList<Contact> favorites, ArrayList<ContactPerso> favoritesPerso, ArrayList<ContactPro> favoritesPro) {
        System.out.println("1. All favorites");
        System.out.println("2. Personal favorites only");
        System.out.println("3. Professional favorites only");
        System.out.println("4. Cancel\n");

        String choice;
        while (true) {
            System.out.print("Choice: ");
            choice = sc.nextLine().trim();
            if (choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4")) {
                break;
            }
            System.out.println("Invalid choice. Please enter 1, 2, 3 or 4.");
        }

        if (choice.equals("4")) return;

        System.out.println("##############################");
        System.out.println("###     Favorite List      ###");
        System.out.println("##############################\n");

        if (choice.equals("1")) {
            if (favorites.isEmpty()) {
                System.out.println("No favorite contacts found.\n");
                return;
            }
            for (int i = 0; i < favorites.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                favorites.get(i).showContactInfo();
                System.out.println();
            }
        } else if (choice.equals("2")) {
            if (favoritesPerso.isEmpty()) {
                System.out.println("No personal favorite contacts found.\n");
                return;
            }
            for (int i = 0; i < favoritesPerso.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                favoritesPerso.get(i).showContactInfo();
                System.out.println();
            }
        } else {
            if (favoritesPro.isEmpty()) {
                System.out.println("No professional favorite contacts found.\n");
                return;
            }
            for (int i = 0; i < favoritesPro.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                favoritesPro.get(i).showContactInfo();
                System.out.println();
            }
        }
    }

    public static void showContacts(Scanner sc, ArrayList<Contact> contacts, ArrayList<ContactPerso> contactsPerso, ArrayList<ContactPro> contactsPro) {
        System.out.println("1. All contacts");
        System.out.println("2. Personal contacts only");
        System.out.println("3. Professional contacts only");
        System.out.println("4. Cancel\n");

        String choice;
        while (true) {
            System.out.print("Choice: ");
            choice = sc.nextLine().trim();
            if (choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4")) {
                break;
            }
            System.out.println("Invalid choice. Please enter 1, 2, 3 or 4.");
        }

        if (choice.equals("4")) return;

        System.out.println("##############################");
        System.out.println("###      Contact List      ###");
        System.out.println("##############################\n");

        if (choice.equals("1")) {
            if (contacts.isEmpty()) {
                System.out.println("No contacts found.\n");
                return;
            }
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contacts.get(i).showContactInfo();
                System.out.println();
            }
        } else if (choice.equals("2")) {
            if (contactsPerso.isEmpty()) {
                System.out.println("No personal contacts found.\n");
                return;
            }
            for (int i = 0; i < contactsPerso.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contactsPerso.get(i).showContactInfo();
                System.out.println();
            }
        } else {
            if (contactsPro.isEmpty()) {
                System.out.println("No professional contacts found.\n");
                return;
            }
            for (int i = 0; i < contactsPro.size(); i++) {
                System.out.println("--- Contact " + (i + 1) + " ---");
                contactsPro.get(i).showContactInfo();
                System.out.println();
            }
        }
    }


    public static void addContact(Scanner sc, ArrayList<Contact> contacts, ArrayList<ContactPerso> contactsPerso, ArrayList<ContactPro> contactsPro, ArrayList<Contact> favorites, ArrayList<ContactPerso> favoritesPerso, ArrayList<ContactPro> favoritesPro) {
        System.out.println("##############################");
        System.out.println("###  Adding a new contact  ###");
        System.out.println("##############################\n");

        String type;
        while (true) {
            System.out.print("Contact type (personnel/professionnel): ");
            try {
                type = sc.next().toLowerCase();
                if (type.equals("personnel") || type.equals("professionnel") || type.equals("perso") || type.equals("pro")) {
                    break;
                }
                System.out.println("Invalid type. Please enter 'personnel' or 'professionnel'.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }

        // clear buffer
        sc.nextLine();

        // First name
        String firstName;
        while (true) {
            System.out.print("First name: ");
            try {
                firstName = sc.nextLine().trim();
                // first name a la plage a-z, A-Z, les lettre avec accent et symbol bizz et les tirret
                // si le nom ne match pas la range elle est refuser puis try again..
                if (!firstName.isEmpty() && firstName.matches("[a-zA-ZÀ-ÿ\\-']+")) {
                    break;
                }
                System.out.println("Invalid first name. Letters only, cannot be empty.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Last name
        String lastName;
        while (true) {
            System.out.print("Last name: ");
            try {
                lastName = sc.nextLine().trim();
                // meme pattern que first name
                if (!lastName.isEmpty() && lastName.matches("[a-zA-ZÀ-ÿ\\-']+")) {
                    break;
                }
                System.out.println("Invalid last name. Letters only, cannot be empty.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Number
        String number;
        while (true) {
            System.out.print("Phone number (10 digits): ");
            try {
                // permet plusieurs format pour le phone number mais garde seulement les chiffre a la fin
                number = sc.nextLine().trim().replaceAll("[\\s\\-()]", "");
                if (number.matches("\\d{10}")) {
                    break;
                }
                System.out.println("Invalid number. Please enter 10 digits.");
            } catch (Exception e) {
                System.out.println("Error reading input: " + e.getMessage());
            }
        }

        // Note
        String note = "";
        System.out.print("Note (optional, press Enter to skip): ");
        try {
            note = sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error reading note, defaulting to empty: " + e.getMessage());
        }

        // Favorite
        boolean isFavorite = false;
        while (true) {
            System.out.print("Add to favorites? (yes/no): ");
            try {
                String fav = sc.nextLine().trim().toLowerCase();
                if (fav.equals("yes") || fav.equals("y") || fav.equals("ye") || fav.equals("oui") || fav.equals("o")) {
                    isFavorite = true;
                    break;
                } else if (fav.equals("no") || fav.equals("n") || fav.equals("non")) {
                    isFavorite = false;
                    break;
                }
                System.out.println("Invalid answer. Please enter yes or no.");
            } catch (Exception e) {
                System.out.println("Error reading input: " + e.getMessage());
            }
        }

        // Creer le contact en fonction du type
        if (type.equals("personnel") || type.equals("perso")) {
            ContactPerso contact = new ContactPerso(number, note, isFavorite, firstName, lastName);
            contacts.add(contact);
            contactsPerso.add(contact);
            if (isFavorite) {
                favorites.add(contact);
                favoritesPerso.add(contact);
            }
            contact.showContactInfo();
        } else {
            // Champs supplémentaires pour le contact pro
            String company;
            while (true) {
                System.out.print("Company: ");
                try {
                    company = sc.nextLine().trim();
                    if (!company.isEmpty()) {
                        break;
                    }
                    System.out.println("Invalid company. Cannot be empty.");
                } catch (Exception e) {
                    System.out.println("Error reading input: " + e.getMessage());
                }
            }

            String rank;
            while (true) {
                System.out.print("Rank: ");
                try {
                    rank = sc.nextLine().trim();
                    if (!rank.isEmpty()) {
                        break;
                    }
                    System.out.println("Invalid rank. Cannot be empty.");
                } catch (Exception e) {
                    System.out.println("Error reading input: " + e.getMessage());
                }
            }

            ContactPro contact = new ContactPro(number, note, isFavorite, firstName, lastName, company, rank);
            contacts.add(contact);
            contactsPro.add(contact);
            if (isFavorite) {
                favorites.add(contact);
                favoritesPro.add(contact);
            }
            contact.showContactInfo();
        }
        System.out.println("\nContact added successfully!\n");
    }
}