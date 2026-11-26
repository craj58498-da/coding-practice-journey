// import java.util.*;

// public class first {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int age = sc.nextInt();
        
//         if (age >= 18){
//             System.out.println("adult");
//         }else{
//             System.out.println("not adult");
//         }
//         sc.close();
//     }   
// }




//  import java.util.*;

// public class first {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int x = sc.nextInt();
        
//         if (x%2 == 0){
//             System.out.println("even");
//         }else{
//             System.out.println("odd");
//         }
//         sc.close();
//     }   
// }





// import java.util.*;

// public class first {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
        
//         if (a == b){
//             System.out.println("equal");
//         }else{
//             if (a >b){
//                 System.out.println("a is greater");
//             }else{
//                 System.out.println("a is lesser");
//             }
//         }
//         sc.close();
//     }   
// }



// import java.util.*;

// public class first {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
        
//         if (a == b){
//             System.out.println("equal");
//         }else if (a > b){
//             System.out.println("a is greater");
//         }else{
//             System.out.println("a is lesser");
//         }
        
//         sc.close();
//     }   
// }




// import java.util.*;

// public class first {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int button = sc.nextInt();
   
//         switch (button){
//             case 1: System.out.println("hello");
//             break;
//             case 2:System.out.println("namaste");
//             break;
//             case 3:System.out.println("bonjour");
//             break;  
//             default:System.out.println("invalid button");
//         }
        
//         sc.close();
//     }   
// }



// import java.util.Scanner;

// public class first {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter month number: ");
//         int month = sc.nextInt();

//         switch (month) {
//             case 1:
//                 System.out.println("January");
//                 break;

//             case 2:
//                 System.out.println("February");
//                 break;

//             case 3:
//                 System.out.println("March");
//                 break;

//             case 4:
//                 System.out.println("April");
//                 break;

//             case 5:
//                 System.out.println("May");
//                 break;

//             case 6:
//                 System.out.println("June");
//                 break;

//             case 7:
//                 System.out.println("July");
//                 break;

//             case 8:
//                 System.out.println("August");
//                 break;

//             case 9:
//                 System.out.println("September");
//                 break;

//             case 10:
//                 System.out.println("October");
//                 break;

//             case 11:
//                 System.out.println("November");
//                 break;

//             case 12:
//                 System.out.println("December");
//                 break;

//             default:
//                 System.out.println("Invalid month number");
//         }

//         sc.close();
//     }
// }

// import java.util.Scanner;

// public class first {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a: ");
//         int a = sc.nextInt();

//         System.out.print("Enter b: ");
//         int b = sc.nextInt();

//         System.out.print("Enter operator: ");
//         char op = sc.next().charAt(0);

//         if (op == '+') {
//             System.out.println("Result = " + (a + b));
//         }
//         else if (op == '-') {
//             System.out.println("Result = " + (a - b));
//         }
//         else if (op == '*') {
//             System.out.println("Result = " + (a * b));
//         }
//         else if (op == '/') {
//             System.out.println("Result = " + (a / b));
//         }
//         else if (op == '%') {
//             System.out.println("Result = " + (a % b));
//         }
//         else {
//             System.out.println("Invalid operator");
//         }

//         sc.close();
//     }
// }