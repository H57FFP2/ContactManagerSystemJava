public class ContactPro extends Contact {
    private String company;
    private String rank;
    private String firstName;
    private String lastName;

    public ContactPro(String number, String note, boolean isFavorite, String firstName, String lastName,
                      String company, String rank) {

        super(number, note, isFavorite);

        this.firstName = firstName;
        this.lastName = lastName;
        this.company = company;
        this.rank = rank;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCompany() {
        return company;
    }

    public String getRank() {
        return rank;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    @Override
    public void showContactInfo() {
        System.out.println("Fist name: " + getFirstName() + "\nLast name: " + getLastName() +
                "\nCompany: " + getCompany() + "\n Rank: " + getRank() +
                "\nNumber: " + getNumber() + "\nnote: " + getNote() + "\nFavorite: " + getIsFavorite()
        );
    }
}