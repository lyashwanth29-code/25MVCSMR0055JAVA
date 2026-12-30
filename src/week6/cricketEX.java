package week6;

abstract class vijashankar{
    abstract void helicoptershot();

    void drive(){
        System.out.println("i know drive");
    }

}
class Dhoni extends vijashankar{

    @Override
    void helicoptershot() {
        System.out.println("i know helicoptershot");
    }
}
public class cricketEX {
    public static void main(String[] args) {

        vijashankar obj = new Dhoni();
        obj.helicoptershot();
        obj.drive();

    }
}
