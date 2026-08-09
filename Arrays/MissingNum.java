package Arrays;

public class MissingNum {
 public static void main(String[] args) {
     long[]srr ={2,1,4,5,6,3,7,8};
     long n = srr.length+1;
     long sum1 = n*(n+1)/2;
     int sum2  = 0;
     for(int i =0; i<n-1; i++){
       sum2+=srr[i];
     }
     int missing_num = (int)(sum1-sum2);
     System.out.println(missing_num);
 }   
}
