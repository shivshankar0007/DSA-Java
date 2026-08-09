package Arrays;

public class RotateArray {
   public static void main(String[] args) {
     int[] arr = {6,8,1,2,4,9,0};
  //   int n = arr.length;
//    int d = 3;
//      for(int i=0; i<d; i++){
//         int temp = arr[i];
//         arr[i]= arr[d-1];
//         arr[d-1]=temp;
//         d--;       
//    }    
//    d = 3; 
//      for(int i=d; i<n; i++ ){
//         int temp=arr[i];
//         arr[i]=arr[n-1];
//         arr[n-1]= temp;
//         n--;
//    } 
//    n= arr.length;
//    for(int i=0; i<n; i++ ){
//         int temp=arr[i];
//         arr[i]=arr[n-1];
//         arr[n-1]= temp;
//         n--;
// }  
    
 int d=3; int n = arr.length; 
 d%=n;
    Reverse(arr,0,d-1);
   Reverse(arr,d,n-1);
    Reverse(arr,0,n-1);
for(int ele:arr){
    System.out.print(ele +" ");
}
}
public static void Reverse(int[] arr,  int i ,int j){
while(i<j){
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
    i++;
    j--;
}
}
}
