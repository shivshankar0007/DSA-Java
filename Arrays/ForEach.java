package Arrays;

// import javax.crypto.spec.PBEParameterSpec;

public class ForEach {
//    public static void main(String[] args) {
//       int[] arr= {5,6,3,-5,9};
//       for(int element:arr) {
// System.out.print(element+" ");
//       }
//    } 
// public static void main(String[] args) {
//     int[] arr = {4,5,6,56,45,74,86};
//     for(int ele:arr){
// System.out.print(ele+" ");
//     } 
//     int n = arr.length;
    //( int i=0; int j=arr.length-1;
    // while(i<j){
    //     int temp=arr[i];
    //     arr[i]=arr[j];
    //     arr[j]=temp;
    //     i++;
    //     j--;
    // )or(
        // for(int i=0; i<n; i++){
        // int temp = arr[i];
        // arr[i]=arr[n-1-i];
        // arr[n-1-i]=arr[i];
        // })
    
//     System.out.println(" ");
//     for(int element:arr){
//     System.out.print(element +" ");
// }
// }

 public static void main(String[] args){
int[] arr= {3,4,5,6,7};
    int n = arr.length;
    int d=n%2;
 
 reverse(arr,0,d-1);
reverse(arr,d-1,n-1);
reverse(arr,0,n-1);
for(int i=0; i<n; i++){
System.out.print(arr[i]);}
}
static void reverse(int[] arr, int i,int j){
   
    while(i<j){
        int temp = arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
    }
}
}