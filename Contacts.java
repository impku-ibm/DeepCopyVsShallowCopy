package CloningExample;

public class Contacts implements Cloneable {
    String email;
    String phone;

    Contacts(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Contacts{email='" + email + "', phone='" + phone + "'}";
    }
    
}
