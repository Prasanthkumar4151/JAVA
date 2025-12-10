public class ArrayChar {
    public static void main(String[] args) {
        char arr[]={'P','R','A','S','A','N','T','H'};
        for(char n:arr){
            System.out.print(n);
        }
        System.out.println(" ");
        arr[2]='a';
        for (char n:arr){
            System.out.println(n);
        }
    }
}
