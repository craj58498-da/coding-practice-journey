// import java.util.*;
// public class Loops {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
        
        
        
//         for(int i = 1; i < 11; i++){
//             System.out.println(n*i);
//         }
        
//     }
// }


// import java.util.*;

// public class Loops {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
        
//         for(int i=2; i<=n; i=i+2){
//             System.out.println(i);
//         }
//         sc.close();
//     }
// }



//  public class Loops {
//      public static void main(String args[]){
         
//         for( ; ; ){
//             System.out.println("Apna college");
//         }
        
//     }
// }             

// public class Loops {
//     public static void main(String args[]){

//         for(int i = 1; i <= 5; i++){
//              for(int j = 1; j <= 4; j++){
//                  System.out.print("*");
//              }
//              System.out.println();
//          }
         
//     }
// }


// public class Loops {
//     public static void main(String args[]){

//         for(int i = 1; i <= 5; i++){
//              for(int j = 1; j <= 4; j++){
//                 if(i == 1 || j == 1 || i == 5 || j == 4){
//                  System.out.print("*");
//                 }else{
//                     System.out.print(" ");
//                 }
//              }
//             System.out.println();
//         }
         
//     }
// }
         


// public class Loops {
//     public static void main(String args[]){
//         int n = 4;
//         for(int i = 4; i >= 1; i--){
//             for(int j = 1; j <= i; j++){
                
//                  System.out.print("*");
                
                   
                
//             }
//             System.out.println();
//         }
         
//     }
// }
         

// public class Loops {
//     public static void main(String args[]){
//         int n = 4;
//         for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= i; j++){
                
//                  System.out.print("*");
                
                   
                
//             }
//             System.out.println();
//         }
         
//     }
// }


// public class Loops {
//     public static void main(String args[]){
//         int n = 4;
//         for(int i = n; i >= 1; i--){
//             for(int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }
//             for(int j = 1; j<= i; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
         
//     }
// }


// public class Loops {
//     public static void main(String args[]){
//         int n = 4;
//         for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }
//             for(int j = 1; j<= i; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
         
//     }
// }


// public class Loops {
//     public static void main(String args[]){

//         for(int i = 5; i >= 1; i--){
//              for(int j = 1; j <= i; j++){
//                  System.out.print(j + " ");
//              }
//              System.out.println();
//          }
         
//     }
// }



// public class Loops {
//     public static void main(String args[]){
//         int n = 5;
//         for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }
//             for(int j = 1; j<= n; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
         
//     }
// }



// public class Loops {
//     public static void main(String args[]){
//         int n = 5;
//         for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }
//             for(int j = 1; j<= i; j++){
//                 System.out.print(i + " ");
//             }
//             System.out.println();
//         }
         
//     }
//}


// public class Loops {
//     public static void main(String args[]){
//        int n = 4;
//        //upper part
//        for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= i; j++){
//                 System.out.print("*");
//             }

//             int spaces = 2*(n - i);
//             for(int j = 1; j <= spaces; j++){
//                 System.out.print(" ");
//             }

//             for(int j = 1; j <= i; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//        }

//        //Lower part
//        for(int i = n; i >= 1; i--){
//             for(int j = 1; j <= i; j++){
//                 System.out.print("*");
//             }

//             int spaces = 2*(n - i);
//             for(int j = 1; j <= spaces; j++){
//                 System.out.print(" ");
//             }

//             for(int j = 1; j <= i; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//        }
//     }
// }



// public class Loops {
//     public static void main(String args[]){
//        int n = 4;
//        //upper part
//        for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }
//             for(int j = 1; j <= 2*i-1; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//        }

//        //Lower part
//        for(int i = n; i >= 1; i--){
//             for(int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }
//             for(int j = 1; j <= 2*i-1; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//        }
//     }
// }





// public class Loops {
//     public static void main(String[] args) {

//         int n = 5;
//         int m = 5;

//         // Upper half
//         for (int i = 1; i <= n; i++) {

//             // Left side
//             for (int j = 1; j <= i; j++) {
//                 if (j == 1 || j == i) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             // Middle spaces
//             for (int j = 1; j <= 2 * (n - i); j++) {
//                 System.out.print("  ");
//             }

//             // Right side
//             for (int j = 1; j <= i; j++) {
//                 if (j == 1 || j == i) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }

//         // Lower half
//         for (int i = m; i >= 1; i--) {

//             // Left side
//             for (int j = 1; j <= i; j++) {
//                 if (j == 1 || j == i) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             // Middle spaces
//             for (int j = 1; j <= 2 * (m - i); j++) {
//                 System.out.print("  ");
//             }

//             // Right side
//             for (int j = 1; j <= i; j++) {
//                 if (j == 1 || j == i) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }
//     }
// }




// public class Loops {
//     public static void main(String[] args) {

//         int n = 5;

//         for (int i = 1; i <= n; i++) {

//             // Spaces before stars
//             for (int j = 1; j <= n - i; j++) {
//                 System.out.print("  ");
//             }

//             // Print stars
//             for (int j = 1; j <= n; j++) {
//                 if (i == 1 || i == n || j == 1 || j == n) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }
//     }
// }


// public class Loops {
//     public static void main(String[] args) {
//         int n = 5;

//         for (int i = 0; i < n; i++) {
//             int num = 1;

//             for (int j = 0; j <= i; j++) {
//                 System.out.print(num + " ");
//                 num = num * (i - j) / (j + 1);
//             }
//             System.out.println();
//         }
//     }
// }


// public class Loops {
//     public static void main(String[] args) {
//         int n = 5;

//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print(j + " ");
//             }
//             System.out.println();
//         }
//     }
// }




// public class Loops {
//     public static void main(String[] args) {
//         int n = 4;

//         for (int i = 1; i <= n; i++) {
//             for (int j = n; j >= i; j--) {
//                 System.out.print(i);
//             }
//             System.out.println();
//         }
//     }
// }