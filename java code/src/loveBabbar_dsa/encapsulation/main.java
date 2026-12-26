package loveBabbar_dsa.encapsulation;

public class main {
    static void main() {
        studentEncapsulation s =new studentEncapsulation(20,"ronak");
        s.getAge();
        s.getName();
        System.out.println(s.getAge());
        System.out.println(s.getName());

        s.setAge(21);
        s.setName("Ronak Rai");
        System.out.println();
        System.out.println("Updated Value: "+ s.getName());
        System.out.println("Updated Value: "+ s.getAge());
    }
}
