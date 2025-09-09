package CloningExample;

public class DeepCopy {

    public static void main(String[] args) throws CloneNotSupportedException {
         Contacts contacts=new Contacts("pankaju713@gmail.com","813280");
    Users user1=new Users("Pankajk", contacts);

    System.out.println("User1 before cloning: "+user1);
    Users user2=(Users) user1.clone();
    user2.username="Allien";
    user2.contacts.email="example.gmail.com";
    user2.contacts.phone="123456";
    System.out.println("User1 after cloning: "+user1);
    System.out.println("User2 after cloning: "+user2);
    }
   
}
