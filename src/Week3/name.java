package week3;

public final class name {
    private final String firstname;
    private final String lastname;

    public name(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public String getfirstname() {
        return firstname;
    }

    public String getlastname() {
        return lastname;
    }

    public String getfullname() {
        return firstname + " " + lastname;
    }

    @Override
    public String toString() {
        return getfullname();
    }
}