package week4;

class Grandmother{
    void chubby(){
        System.out.println("chubby");
    }

}

class Mother extends Grandmother{

}

class Ashmitha extends Mother{

}
public class familyex {
    public static void main(String[] args) {
        Ashmitha obj = new Ashmitha();
        System.out.println("more chubby");

    }
}
