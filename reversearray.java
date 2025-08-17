import java.util.Arrays;
class arrreverse{
    public static void main(String args[]){

       
        

        int arr[] = {1,2,3,4,5};
        for(int i=0; i<=5; i++){
           /*  System.out.println(arr[i]); */

        }
        swaparr(arr);
        System.out.println(Arrays.toString(arr));

        // swap idx 1 and idx 2
     
 }
   
 public static void swaparr(int arr[]){
        int temp = arr[0];
        arr[0] = arr[4];
        arr[4] = temp;
         }

       
}