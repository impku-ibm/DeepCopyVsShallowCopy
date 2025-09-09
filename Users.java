package CloningExample;

public class Users implements Cloneable {
    String username;
    Contacts contacts;

    Users(String username, Contacts contacts) {
        this.username = username;
        this.contacts = contacts;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Users clonedUser = (Users) super.clone();
        clonedUser.contacts = (Contacts) contacts.clone();
        return clonedUser;
    }

    @Override
    public String toString() {
        return "Users{username='" + username + "', contacts=" + contacts + '}';
    }
    
}
