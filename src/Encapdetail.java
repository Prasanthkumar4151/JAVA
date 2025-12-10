public class Encapdetail {
    public static void main(String[] args) {
        Detail obj=new Detail();
        obj.setName("Kumar");
        obj.setRoll(26);
        obj.setDepart("IT");
        obj.setAddress("Namakkal");
        System.out.println("Name: "+obj.getName()+", "+"Rollno: "+obj.getroll()+", "+"Department: "+obj.getDepart()+", "+"Address: "+obj.getAddress());
    }
}
class Detail{
    private String name="Prasanth";
    private int roll=24;
    private String depart= "ECE";
    private String address="Erode";
    public void setName(String name1){
        name=name1;
    }
    public void setRoll(int roll1){
        roll=roll1;
    }
    public void setDepart(String depart1){
        depart=depart1;
    }
    public void setAddress(String address1){
        address=address1;
    }
    public String getName(){
        return name;
    }
    public int getroll(){
        return roll;
    }
    public String getDepart(){
        return depart;
    }
    public String getAddress(){
        return address;
    }

}