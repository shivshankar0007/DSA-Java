package Arrays;

public class WaveArray {
    public static void main(String[] args) {
        int [] arr = {1,4,5,6,8,9,11,45,57};
        int n = arr.length;
        for(int i=0; i<n; i+=2){
           if( arr[i+1] >= n)
            break;
           
            int temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1] = temp;
        }
        for(int Shiv:arr){
            System.out.print(Shiv +" ");
        }
    }
}
