public class Hierachical {
    public static void main(String[] args) {
    Dodge obj=new Dodge("Red","100000","Dodge","diesel",4);
    obj.d1();
    obj.c1();
    Mustang obj1=new Mustang("blue","1000000","mustang","diesel",4);
    obj1.m1();
    obj1.c1();
    }
}
class Car5{
    String fuel;
    int seat;
    Car5(String fuel,int seat){
        this.fuel=fuel;
        this.seat=seat;
    }
    public void c1(){
        System.out.println("Fuel type: "+fuel);
        System.out.println("No of Seats: "+seat);
        System.out.println("--------------------");
    }
}
class Dodge extends Car5{
    String color; String price; String model;
    Dodge(String color,String price,String model,String fuel,int seat){
        super(fuel,seat);
        this.color=color;
        this.price=price;
        this.model=model;
    }
    public void d1(){
        System.out.println("Car color: "+color);
        System.out.println("Car price: "+price);
        System.out.println("Car Model: "+model);
    }
}
class Mustang extends Car5{
    String color1; String price1; String model1;
    Mustang(String color1,String price1, String model1,String fuel,int seat){
        super(fuel, seat);
        this.color1=color1;
        this.price1=price1;
        this.model1=model1;
    }
    public void m1(){
        System.out.println("Car1 color: "+color1);
        System.out.println("Car1 price: "+price1);
        System.out.println("Car1 Model: "+model1);
    }
}

//public class Hierachical {
//    public static void main(String[] args) {
//        two obj=new two();
//        obj.child1();
//        obj.parent();
//        three obj1=new three();
//        obj1.child2();
//    }
//}
//class one{
//    public void parent(){
//        System.out.println("Parent");
//    }
//}
//class two extends one{
//    public void child1(){
//        System.out.println("child1");
//    }
//}
//class three extends one{
//    public void child2(){
//        System.out.println("child2");
//    }
//
//}
//child1
//Parent
//child2