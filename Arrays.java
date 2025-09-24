import java.util.*;
public class Arrays {

// }




//    public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     int size = sc.nextInt();
//     int arr[]  = new int[size];
//     for (int i = 0;i <size;i++){
//         arr[i] = sc.nextInt();
//         }
//     for(int i = 0 ; i<arr.length;i++){
//     if(arr[i]>arr[i+1]){
//         System.out.println("array is not sorted");
//     }

        // }
    // }
    
//    }
// }






    //  public static void main(String[] args){
    //  Scanner sc = new Scanner(System.in);
    //  int size = sc.nextInt();

    //  int arr[]  = new int[size];
    //  for(int i = 0;i<size;i++){
    //     arr[i] = sc.nextInt();
    // }
    // int min = Integer.MAX_VALUE;
    // int max = Integer.MIN_VALUE;

    // for(int i = 0;i < arr.length;i++){
    //     if(arr[i]<min){
    //         min = arr[i];
    //     }
    //     if(arr[i]>max){
    //         max = arr[i];
    //     }

    // }
    //     System.out.println("max value is :"+max);
    //     System.out.println("min value is:"+min);







//      }





// }








//     String arr[] = new String[5];
//     Scanner sc = new Scanner(System.in);
//     for (int i =0;i<5;i++){
//         arr[i] = sc.nextLine();
       
//     }
//     for(int i =0 ; i<arr.length;i++){
//         System.out.println("name "+(i+1) +"is " +arr[i]);
//     }
//     //  System.out.println(arr);

// }










    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int size = sc.nextInt();
    //     int numbers[] = new int[size];
    //     for(int i = 0; i<size;i++){
    //     numbers[i] = sc.nextInt();
    //  }
    //     System.out.println("type the value of x");
    //     int x = sc.nextInt();
    //     for(int i = 0;i<numbers.length;i++){
    //     if (numbers[i]==x){
    //         System.out.println("x found at:"+i);
            
        
    //     }

    //     }
       
    // }
    
   
    







    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int size  = sc.nextInt();
    //     int marks[] = new int[size];
    //     for(int i = 0 ;i<size;i++){
    //         marks[i] =sc.nextInt();

    //     }
    //     // marks[0] = 97;
    //     // marks[1] = 78;
    //     // marks[2] = 90;
    //     // System.out.println(marks[0]);
    //     for(int i=0;i<size;i++){
    //         System.out.println(marks[i]);
    
//     public static void update(int marks[]){
//         for (int i =0;i<marks.length;i++){
//             marks[i]=marks[i]+1;

//         }

//     }
//     public static void main(String[] args) {
    
//     int marks[] = {97,98,99};
//     update(marks);
//     for(int i =0;i<marks.length;i++){
       
//         System.out.println(marks[i]+"");
//     }
//     System.out.println();
//   }



  //------Linear Search--------//
// public static int linearSearch(int numbers[],int key) {
//     for (int i =0;i<numbers.length;i++){
//         if(numbers[i]==key){
//             return i;
//         }
        

//     }
//     return -1;
    
// }
//   public static void main(String[] args) {
//     int numbers[] = {2,4,6,8,10,12,14,16};
//     int key = 20;
//     int index = linearSearch(numbers,key);
//     if (index == -1){
//         System.out.println("key not found");
//     }else{
//             System.out.println("key found at "+ index);
//         }
//     }


    //------Largest and Smallest  number--------//
    // public static int GetLargest(int number[]) {
        
    //         int largest = Integer.MIN_VALUE;
    //         int smallest = Integer.MAX_VALUE; //-infinity
    //         for(int i =0;i<number.length;i++){
    //             if(number[i]>largest){
    //                 largest = number[i];

    //             }
    //             if(number[i]<smallest){
    //                 smallest = number[i];
    //             }


    //     }
    //     System.out.println(smallest);
    //     return largest;
        
    // }
    // public static void main(String[] args) {
    //     int number[] = {1,3,4,6,9};
    //     // int largest = Integer.MAX_VAlUE;
    //     System.out.println("largest value is "+ GetLargest(number));
        


    // }
    

    //--------Binary Search-------//
    // public static int binary(int number[],int key) {
    //     int start = 0;
    //     int end = number.length-1;
       
    //     while(start<=end){
    //        int mid = (start+end)/2;
    //        if(number[mid]==key){
    //         return mid;
    //        }
    //        if (number[mid]<key){
    //         start = mid + 1;
    //        }else{
    //         end = mid-1;

    //        }
    //     }
    //     return -1;
            
    //     }
    //     public static void main(String[] args) {
    //         int number[] = {1,2,3,7,8,9,0,4};
    //         int key = 9;
    //         System.out.println("key found at "+binary(number,key));
        
    //     }



    ///// reverse an array /////
    // public static void reverse(int numbers[]) {
    //     int first = 0;
    //     int end = numbers.length-1;
    //     while(first<end){
    //         int temp = numbers[end];
    //         numbers[end]= numbers[first];
    //         numbers[first]=temp;


    //         first++;
    //         end--;

    //     }

        
    // }
    // public static void main(String[] args) {
    //     int numbers[]={2,4,6,8,10};
    //     reverse(numbers);
    //     for(int i = 0;i<numbers.length;i++){
    //         System.out.println( numbers[i]);
    //     }
    //     System.out.println();
    // }

    //----Pairs in an Array----//


    // public static void pairs(int number[]) {
        // int tp = 0;
        // for(int i =0 ; i<number.length;i++){
        //     for(int j=i+1;j<number.length;j++){
        //         int current = number[i];
        //         System.out.println("("+current+","+number[j]+")");
        //         tp++;
        //     }
        //     System.out.println();
        // }
        // System.out.println(tp);



        //    }
        //    public static void main(String[] args) {
        //     int number[]={2,4,6,8,10};
        //     pairs(number);
        
    //     }

    //----Sub Array---//

    // public static void subArray(int number[]) {
    //     int sum = 0;
    //     int maxSum = Integer.MIN_VALUE;
    //     int minSum = Integer.MAX_VALUE; 
    //     // int ts =0 ;
        
    //     for(int i =0;i<number.length;i++){
    //         int start = i;
    //         for(int j = i;j<number.length;j++){
    //             int end = j;
    //             sum = 0;
    //             // int sum = 0;
    //             for(int k = start;k<=end;k++){
                   
    //                 // System.out.print(number[k]);
    //                  sum =  sum +number[k];
                    
                    // System.out.println(sum);
            //         int min = Integer.MAX_VALUE;
            // int max = Integer.MIN_VALUE;
            // if(max>sum){
            //     max = sum;
            //     System.out.println("max sum is"+max)
                
            // }
            // if(min<sum){
            //     min = sum;

            // } 
            // ;
            // System.out.println("min sum is "+min);      
                
               
    
                // }
                // System.out.println(sum);
                // if (maxSum <sum){
                //     maxSum = sum;
                // }
                // if(minSum>sum){
                //     minSum = sum;

                // }
            
            //     System.out.print(" sum is "+ sum);
            // }

                
               
                // ts++;
                

            // }
            
        //     System.out.println("max sum is " +maxSum);
        //    System.out.println("minimum sum is "+minSum);
        // }
    
      
        // System.out.println("total subarrays:"+ts);

    // public static void main(String[] args) {
    //     int number[]={2,4,6,8,10};
    //     subArray(number);
    // }



    //Kadane's Algorithm//


    //Dsa Sheet Q no -22 ,Trapping RainWater----//
    //With Auxiallary Array//

    



// public static void reverse(int number[]) {
//     int start = 0;
//     int end = number.length;
//     while(start<end){
//         int temp = number[end];
//         number[end]=number[start];
//         number[start]=temp;
//     start++;
//     end--;
//     }
   
    

    
// }
// public static void main(String[] args) {
//     int number[]= {1,2,3,4,5,6};
//     for(int i =0;i<number.length;i++){
//         reverse(number);
//         System.out.print(number[i]);

//     }
//     System.out.println();
    
// }
// }


 public static int encode(int number[]){
        int diff = 0;
        for(int i =0;i<number.length-1;i++){
           if (i==number.length-1) {
            diff = diff + number[i];
            System.out.println(diff+" ");
            
            
            
           }

           for(int i =0;i<number.length;i++){
            number[i]=number[i]

           }
           
         System.out.println();
        }
        
        return 1;
        // int newno = 0;
        // // int orr[]=new int orr[size];
        // for (int i=size;i>=0;i++){
        //     newno=number[i]-diff;
        //     // for(int j =0;j<size;j++){
        //     //     orr[j]=number[i];
        //     // }
         
        // System.out.println(newno);
        // }
        
    }
        
        
         

    
   
    public static void main(String[] args) {
        int number[] ={1,2,3,4,5};
        // int size = 6;
        encode(number);
        // System.out.println("the difference is"+encode{number});
    
    }
}
    
        
   
    
   









    

