package week4;
 class father{
     void land(){
         System.out.println("farm");
     }

 }
 class Brother extends father{

 }
 class sister extends father{

 }
public class HierarEx {
    public static void main(String[] args) {
        sister obj = new sister();
        System.out.println("cotten farm");
        Brother obj1 = new Brother();
        System.out.println("corn farm");
    }
}
