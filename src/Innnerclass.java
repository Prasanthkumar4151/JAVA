public class Innnerclass {
    public static void main(String[] args) {
      outer obj=new outer();
      obj.details();
    }
}
class outer{
    private class inner
    {
        public void innermethod()
        {
            System.out.println("Inner class data");
        }
    }
    void details(){
        inner obj=new inner();
        obj.innermethod();
    }
}