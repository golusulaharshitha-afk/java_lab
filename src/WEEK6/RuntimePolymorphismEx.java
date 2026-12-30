package WEEK6;
class harshithaFather {
    void laddu(){
        System.out.println("harshithaFather won");
    }

}
class harshitha extends harshithaFather{
    void laddu(){
        System.out.println("harshitha won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {
//        harshithaFather obj = new harshithaFather();
//        harshitha obj1 = new harshitha();

        harshithaFather obj = new harshitha();
        obj.laddu();

    }
}
/*
harshithaFather obj = new harshitha();
Reference               actual object
 */
