import java.util.*;
public class classpractise {
    //Sorted array in ascending order
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("enter size");
    
    // int size = sc.nextInt();
    // System.out.println("enter array");
    // int arr[]  = new int[size];
    // for (int i = 0;i <size;i++){
    //     arr[i] = sc.nextInt();
    //     }
    // for(int i = 0 ; i<arr.length;i++){
    // if(arr[i]>arr[i+1]){
    //     System.out.println("array is not sorted");
    // }

    //     }

        

    // }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int exchange = 0;
//         System.out.println("size");
//         int size = sc.nextInt();
//         System.out.println("array");
//         int arr[] = new int[size];  
//         for(int i =0;i<size;i++){
//             arr[i]= sc.nextInt();
//         }
            
//         exchange=arr[0];
//         arr[0]=arr[size-1];
//         arr[size-1]=exchange;
        
//         for(int i=0;i<size;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }

  


     public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     int size = sc.nextInt();

     int arr[]  = new int[size];
     for(int i = 0;i<size;i++){
        arr[i] = sc.nextInt();
    }
    int min = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;

    for(int i = 0;i < arr.length;i++){
        if(arr[i]<min){
            min = arr[i];
        }
        if(arr[i]>max){
            max = arr[i];
        }

    }
        System.out.println("max value is :"+max);
        System.out.println("min value is:"+min);
}
}







    //  }
    
   





    

