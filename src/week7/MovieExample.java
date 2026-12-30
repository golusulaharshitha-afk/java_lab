package week7;
abstract class RanbirKapoor{
    abstract void outfit();
}
class Nagachaitanya extends  RanbirKapoor{

    @Override
    void outfit() {
        System.out.println("i know outfit");
    }
}

public class MovieExample {
    public static void main(String[] args) {
        RanbirKapoor obj = new Nagachaitanya();
        obj.outfit();

    }
}
