import java.util.Objects;

public class Author {
    private String firsName;
    private String lastName;

    public Author(String firsName, String lastName) {
        this.firsName = firsName;
        this.lastName = lastName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirsName() {
        return firsName;
    }

    @Override
    public String toString() {
        return firsName + " " + lastName;
    }

    @Override
    public int hashCode() {
        return Objects.hash  (firsName, lastName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Author author = (Author) obj;

        return Objects.equals(firsName, author.firsName)
                && Objects.equals(lastName, author .lastName);
    }
}


