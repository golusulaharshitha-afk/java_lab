package week7;

abstract class virat{
    abstract void helicoptershort();
}
class Dhoni extends  virat{

    @Override
    void helicoptershort() {
        System.out.println("i know helicoptershort");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        virat obj = new Dhoni();
        obj.helicoptershort();

    }
}
/*
Abstraction
abstract class
interface
hiding implementation, showing only essential parts
Note:
if there is 1 abstract class or 1 interface there should be atleast 1 class which
implements it
 */