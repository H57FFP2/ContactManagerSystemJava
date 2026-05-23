public abstract class Contact implements ContactInterface {

    private String number;
    private String note;
    private boolean isFavorite;

    public Contact(String number, String note, boolean isFavorite) {
        this.number = number;
        this.note = note;
        this.isFavorite = isFavorite;
    }

    public boolean getIsFavorite() {
        return isFavorite;
    }

    public String getNote() {
        return note;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setIsFavorite(boolean isFavorite) {
        this.isFavorite = isFavorite;
    }

}
