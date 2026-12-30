package week7;

interface Flyable{
    void fly();
}

class Robo implements Flyable{

    @Override
    public void fly() {
        System.out.println("Robo Can Fly");
    }
}

class PakshiRaja implements Flyable{
    @Override
    public void fly() {
        System.out.println("Pakshi-Raja Can Fly");
    }
}

public  class interfaceEX {
    public static void main(String[] args) {
        Flyable R = new Robo();
        Flyable P = new PakshiRaja();

        R.fly();
        P.fly();
    }
}