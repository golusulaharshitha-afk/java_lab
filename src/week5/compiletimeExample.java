package week5;
class child{
    String eat(){
        return "kumba karnudila thinta nenu";
    }
    String eat(String biscuit){
        return biscuit;
    }
}

public class compiletimeExample {
    public static void main(String[] args) {
        child obj = new child();
        String res1 = obj.eat();
        String res2 = obj.eat("biryani");
        System.out.println(res1);
        System.out.println(res2);

    }
}
