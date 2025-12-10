package uqac.dim.gestion;

public class User {

    private String login;
    private String userId;
    private String firstName;
    private String lastName;
    private String identifier;
    private String role; // Ajoutez le rôle ici

    // Constructeur avec toutes les données
    public User(String login, String userId, String firstName, String lastName, String identifier, String role) {
        this.login = login;
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.identifier = identifier;
        this.role = role;
    }

    // Getters et setters pour chaque champ
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

