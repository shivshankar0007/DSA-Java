package MergeSort;

public class SimpleMerge {
    public static void main(String[] args) {
        int[] a = {1,5,9,34,67,79,157};
        int[] b = {2,5,7,8,35,60,410,557};
        int[] c = new int[a.length+b.length];
        merge(a,b,c);
        for(int ele:c){
            System.out.print(ele+" ");
        }
    }
    private static void merge(int[] a, int[] b, int[] c){
    int i=0,j=0,k=0;
    while(i<a.length && j<b.length){
        if(a[i]<=b[j]) {
            c[k]=a[i];
            k++;i++;
        }
        else{
        c[k] = b[j];
        k++; j++;
        }
    }
    while(i<a.length) {
         c[k]=a[i];
            k++;i++;
    }
    while(j<b.length){
        c[k] = b[j];
        k++; j++;
    }
    }
}
