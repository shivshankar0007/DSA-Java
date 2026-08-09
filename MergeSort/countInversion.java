package MergeSort;

public class countInversion {
    static int count;
   public static void main(String[] args) {
       count = 0;
       int[] nums = { 2,4,1,3,4,6,9,4};
       mergeSort(nums);
        System.out.println(count+" ");
   }  
   public static void mergeSort(int[] nums){
    int n = nums.length;
    if(n<=1) return;
    int[] a = new int[n/2];
    int[] b = new int[n-n/2];
    int idx =0;
    for(int i=0; i<a.length; i++) {a[i]= nums[idx++]; 
    }
    for(int j=0; j<b.length; j++){ b[j]= nums[idx++];
    }
    mergeSort(a); mergeSort(b);
    merge(a,b,nums);
   }
   public static void merge(int[] a, int[] b, int[] c){
    int i=0,j=0,k=0;
    while(i<a.length && j<b.length){
        if(a[i]<=b[j]) {
            c[k++] = a[i++];
        }
        else{
             count+=(a.length-i);
            c[k++] = b[j++];
        }
    }
    while(i<a.length){
        c[k++]=a[i++];
    }
    while(j<b.length){
        c[k++]= b[j++];
    }    
    
   }
}
