// import java.util.*;

// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int number_of_line = 1;
//         int st = 1;
//         int sp = 2 * n - 2;

//         while (number_of_line <= n) {
//             // print st
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             // print spaces
//             for (int i = 0; i < sp; i++) {
//                 System.out.print("  ");
//             }

//             // print st again
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             // move to next line
//             System.out.println();

//             if (number_of_line < n) {
//                 st++;
//                 sp = sp - 2;
//             } else if (number_of_line > n) {
//                 st--;
//                 sp = sp *2;
//             }

//             number_of_line++;
//         }

//         sc.close();
//     }
// }

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scn = new Scanner(System.in);
//         int n = scn.nextInt();

//         int number_of_line = 1;
//         int st = 1;
//         int sp = 2 * n - 2;

//         while (number_of_line <= 2 * n - 1) {
//             // print stars
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             // print spaces
//             for (int i = 0; i < sp; i++) {
//                 System.out.print("  ");
//             }

//             // print stars again
//             for (int i = 0; i < st; i++) {
//                 System.out.print("* ");
//             }

//             System.out.println(); // move to next line

//             // upper half logic
//             if (number_of_line < n) {
//                 st++;
//                 sp -= 2;
//             } else {
//                 st--;
//                 sp += 2;
//             }

//             number_of_line++;
//         }

//         scn.close();
//     }
// }




// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scn = new Scanner(System.in);
//         int n = scn.nextInt(); // size of rhombus

//         int number_of_line =1;
//         int sp = n-1;
//         int st = 1;

    //     while(number_of_line<=n) {
    //         //space
    //         for(int i=0; i<sp; i++){
    //             System.out.print(" ");
    //         }
    //     }
    // }}

//         for (int i = 1; i <= n; i++) {
//             // print leading spaces
//             for (int j = 1; j <= n - i; j++) {
//                 System.out.print("  ");
//             }

//             // print stars and inner spaces
//             for (int j = 1; j <= n; j++) {
//                 if (i == 1 || i == n || j == 1 || j == n) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }

//         scn.close();
//     }
// }
//number printing
// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scn = new Scanner(System.in);
//         int n = scn.nextInt(); 
        
//         int number_of_line = 1;
//         int sp = n-1;
//         int st = 1;
//         while(number_of_line<=n) {
//             //print spaces
//             for(int i=0; i<sp; i++){
//                 System.out.print( "  ");
//             }

//             //print star
//            for(int i = 0; i<st; i++){
//             System.out.print(number_of_line+"   ");
//            }
//             //prepare for next line
//             System.out.println();
//             sp--;
//             st++;
//             number_of_line++;
//         }
//     }
// }
// function testing

// import java.io.*;
// import java.lang.*;
// import java.util.*;


// class Solution {
//     public static boolean isEven( int x)
    // {
    //     if(x%2 == 0)
    //     {
    //       return true;
    //     }
    //       return false;
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner (System.in);
    //     int x = sc.nextInt();
//         if(isEven(x))
//         {
//             System.out.println(" the number is Even");
//         }
//         else{
//             System.out.println(" tne number is odd");
//         }
//         if(isEven(8)){
//             System.out.println("function is ok");
//         }
//         else{
//             System.out.println(" show error");
//         }
//     }
// }





// Java program to check if a number is a palindrome
// import java.util.*;

// class Solution {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();   // input number
//         int temp = num;
//         int rev_num = 0;

//         while (temp != 0) {
//             rev_num = rev_num * 10 + (temp % 10);
//             temp = temp / 10;
//         }

//         if (num == rev_num) {
//             System.out.println("The number is a palindrome");
//         } else {
//             System.out.println("The number is not a palindrome");
//         }
//     }
// }

    
 
  // Java program to compute the sum of digits in an integer
// import java.util.*;

// class Solution {

//     // Method to compute sum of digits
//     public static int sumOfDigits(int num) {
//         int sum = 0;
//         while (num != 0) {
//             sum = sum + (num % 10);  // get last digit and add to sum
//             num = num / 10;          // remove last digit
//         }
//         return sum;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();  // Input number
//         int result = sumOfDigits(num);
//         System.out.println("Sum of digits: " + result);
//     }
// }
  
      

// import java.util.*;
// class Solution {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         for(int i = 1; i<=num; i++)
//         {
//             for(int j=0;j<2*num-i;j++){
//                 System.out.print("  ");
//             }
//             for(int j=0; j<2*i-1; j++){
//                 if(j%2==0)
//                 {
//                     System.out.print(i);

//                 }
//                 else{
//                     System.out.print( "  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }
  

// import java.util.*;
// class Solution {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
// for(int i = 0;i<num;i++)
// {
//     for(int j=0; j<num; j++){
//         System.out.print('*');
//     }
//     System.out.println();
//    }   
//        }
//     }


// class Main {
//     public static void swap(int a, int b){
//         int temp = a;
//         a = b;
//         b = temp;
//     }
//      public static void swap2(int[] arr){
//         int temp = arr[0];
//          arr[0] = arr[1];
//           arr[1] = temp;
//      }

//     public static void main(String[] args){
//         int[] arr = new int[2];
//      arr [0] = 2;
//      arr [1] = 3;
//      swap2(arr);
    

//      System.out.println(arr[0]);
//       System.out.println(arr[1]);
//     }
// }
  
public class Main {

    // binary search
    public static int binarySearch(int[] arr, int searchValue) {
        int si = 0;
        int ei = arr.length - 1;

        while (si <= ei) {
            int mid = (si + ei) / 2;

            if (arr[mid] == searchValue) {
                return mid;
            } else if (arr[mid] < searchValue) {
                si = mid + 1;
            } else {
                ei = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {12, 13, 16, 18, 27, 87, 92}; // correct array
        int searchValue = 27;

        System.out.println(binarySearch(arr, searchValue)); // correct call
    }
}
