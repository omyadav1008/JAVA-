import java.util.*;
public class functions {

//     public static int Product(int a, int b){
//         int Product = a * b;
//         return Product;
        
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int Product= Product(a,b);
//         System.out.println("the product of the two no are:"+ Product);

//     }
// }















    //     public static int addSum( int a, int b){
//         int sum = a+b;
//         return sum;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = addSum(a,b);
//         System.out.println(sum);
            
        
        
        
//     }
    
// }



public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
    String s = sc.nextLine();

    // int count = 0;
    int [] arr = new int[26];
    for (int i = 0 ; i < name.length();i++){
        char ch = name.charAt(i);
        arr [ch - 97]++;
        // System.out.println(i);


    }
    int [] arrr = new int[26];
    for (int i = 0 ; i < s.length();i++){
        char ch = s.charAt(i);
        arrr[ch - 97]++;
        }
    if (Arrays.equals(arr,arrr)){
        System.out.println("anagram");;

    }else{
        System.out.println("not an anagram");
        
    }








    // for(int i = 0;i<26;i++){
    //     int count = arr[i];
    //     char ch =(char)(i+97);
    //     if (count!=0){
            // System.out.println(ch +" "+count);
        // }
        // }
    // System.out.println();


    
    // for(int i = 0;i<26;i++){
    //     int counting = arrr[i];
    //     char ch =(char)(i+97);
    //     // if (count!=0){
    //     //     System.out.println(ch +" "+count);
    //     }
    

    //     System.out.println("anagram");
    // }

        }
}