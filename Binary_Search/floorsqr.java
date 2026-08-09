package Binary_Search;

public class floorsqr {
   public static void main(String[] args) {
     int  n=10000;
       int root=0;
//   for(int i=1; i<=n; i++){
//   //i*i<=n && (i+1)*(i+1)>n
//   //or
//     if( i*i>n)
//     break;
//     root = i;
  
//   }
//   System.out.println(root+" ");
//   System.out.println(" ");

//or
int low = 0, high=n;
while(low<=high){
    int mid = (low+high)/2;
    if(mid*mid > n) high=mid-1;
    else if(mid*mid < n) {
    root=mid;
    low = mid+1;
    }
    else
    {
    root=mid;
   break;
    }
}
  System.out.println(root+" ");
  System.out.println(" ");
} 
}
