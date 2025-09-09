package CloningExample;

public class ShallowCopy {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address addr=new Address("Gurgaon");
        Person p1=new Person("Pankaj", addr);
        System.out.println(p1.toString());

        Person p2=(Person) p1.clone();

        p2.name="Allien";
        p2.address.city="Noida";
        System.out.println(p1.toString());
        System.out.println(p2.toString());

    }
    
}
