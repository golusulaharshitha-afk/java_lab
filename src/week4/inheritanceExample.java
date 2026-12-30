package week4;

class HarshithaDad{
    int height(){
        return 6;
    }

}
class Harshitha extends HarshithaDad{
    int height(){
        return  5;
    }

}

public class inheritanceExample {

    public static void main(String[] args) {

        Harshitha obj = new Harshitha();
        System.out.println(obj.height());

    }

}
/*
Inheritance
acquiring properties & methods from 1 class to another class

total 5
single
multi level
hierarchial
java doesn't support multiple & hybrid
 */
