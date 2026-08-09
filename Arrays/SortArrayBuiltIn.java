package Arrays;
import java.util.Arrays;
public class SortArrayBuiltIn {
  public static void main(String[] args) {
      int[] Shiv = {4,5,9,6,7,1,4,3};
      Shivs(Shiv);
      Arrays.sort(Shiv);
      Shivs(Shiv);
  }  
  public static void Shivs(int[] Shiv){
    for(int i=0; i<Shiv.length; i++){
        System.out.print(Shiv[i]+" ");
    }
    System.out.println(" ");
  }
}
