package Arrays;

public class Segregate0sAnd1s {
    public static void main(String[] args) {
        int[] brr = {0,0,0,1,0};
        int n = brr.length;
        
//         for(int i=0; i<n/2; i++){
//            if(brr[i]==1){
//             for(int j=n-1; j>=0; j--){
//                if(brr[j]==0){
            
//               int temp = brr[i];
//               brr[i]=brr[j];
//               brr[j]=temp;
//            } 
//         }
//     }
// }
//         for(int ele:brr){
//         System.out.print(ele+" ");
//     }
//     
// int noz=0; int noo=0;
// for(int i=0; i<n; i++){
//   if(brr[i]==0) noz+=1;
//   else noo+=1;
// }
// for(int i= 0; i<noz; i++){
//     brr[i]=0;
// }
// for(int i=noz; i<n; i++){
//     brr[i]=1;
// }
// for(int i=0; i<n; i++){
//      System.out.print(brr[i]+" ");
//  }
 int i=0; int j=n-1;
 while(i<j){
    if(brr[i]==0) i++;
   else if(brr[j]==1) j--;
   else if(brr[i]==1 && brr[j]==0){
        brr[i]=0; brr[j]=1;
    }   
 }
 for(int arr:brr){
System.out.print(arr+ " ");
 }
}
}