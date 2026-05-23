public class ContactPerso extends Contact {
    private String firstName;
    private String lastName;

    public ContactPerso(String number, String note, boolean isFavorite, String firstName, String lastName) {
        super(number, note, isFavorite);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public void showContactInfo() {
        System.out.println("Fist name: " + getFirstName() + "\nLast name: " + getLastName() +
                           "\nNumber: " + getNumber() + "\nnote: " + getNote() + "\nFavorite: " + getIsFavorite()
        );
    }
}