package Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[] Adarsh = { -67,56,45,34,87,11};
        int target = 45;
        
        boolean flag = false;
        for(int i=0; i<Adarsh.length; i++){
            for(int j= i+1; j<Adarsh.length; j++){
              if(Adarsh[i]+Adarsh[j]==target){
                flag = true;
                System.out.print("Two Sum of Array: "+Adarsh[i]+ "+" +Adarsh[j] +"= " +target);
               System.out.println(" ");
                break;
              }
            }
        }
        if(flag==false)
        System.out.println("Not Find twoSum ");
    }
    
}
