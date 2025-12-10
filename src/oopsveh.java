class car{
    String name="BMW";
    long price=3000000L;
    String colour="Blue";
    String model="Sport M4";
    String reg= "TN 24 AW 0003";
}
class bike{
    String name="RX100";
    long price=150000L;
    String colour="Red";
}
public class oopsveh {
    static void main(String[] args) {
        car obj=new car();
        bike obj1=new bike();
        System.out.println("Name: "+obj.name+", "+"Price: "+obj.price+", "+"Colour: "+obj.colour+", "+"Model: "+obj.model+", "+"Reg: "+obj.reg);
        System.out.println("Name: "+obj1.name+", "+"Price: "+obj1.price+", "+"Colour: "+obj1.colour);
    }
}
