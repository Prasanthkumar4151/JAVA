public class ArrayLargeNum {
    public static void main(String[] args) {
        int arr[]={9,5,4,54,3};
        int large=arr[0];
        for(int i=1;i< arr.length;i++)
        {
        if(arr[i]>large)
        {
            large=arr[i];
        }
        }
        System.out.println("Large num: "+large);
    }
}
