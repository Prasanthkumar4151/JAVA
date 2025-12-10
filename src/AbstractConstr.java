public class AbstractConstr {
    public static void main(String[] args) {
        Bc obj=new Bc("krish");
        obj.display();
    }
}
abstract class Ab{
    String name;
    Ab(String name){
        this.name=name;
    }
    abstract void display();
}
class Bc extends Ab{
    Bc(String name){
        super(name);
    }
    void display(){
        System.out.println(name);
    }

}
