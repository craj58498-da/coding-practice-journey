// import java.util.Scanner;
// public class Function {


//     public static int multiply(int a, int b){
//         int product = a*b;
//         return product;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();


//         final int product = multiply(a, b);
//         System.out.println("product of 2 no. is:" + product);
//     }
    
// }



// import java.util.Scanner;    
// public class Function {

//     public static void checkPrime(int n) {
//         if (n < 2) {
//             System.out.println("Not Prime");
//             return;
//         }

//         for (int i = 2; i <= n / i; i++) {
//             if (n % i == 0) {
//                 System.out.println("Not Prime");
//                 return;
//             }
//         }

//         System.out.println("Prime");
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         checkPrime(n);
//     }
// }



// import java.util.Scanner;
// public class Function {
//     public static int checkEvenOdd(int n){
//         if(n%2==0){
//             System.out.println("Even");
//         }else{
//             System.out.println("Odd");
//         }
//         return n;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         checkEvenOdd(n);
//     }
// }

// import java.util.Scanner;
// public class Function {
//     public static int table(int n){
//         for(int i = 1; i <= 10; i++){
//             System.out.println(n*i);
//         }
//         return n;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         table(n);
//     }
// }

// import java.util.Scanner;
// public class Function {
//     public static float average(float a, float b, float c){
//         return (a+b+c)/3;
        
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         float a = sc.nextInt();
//         float b = sc.nextInt();
//         float c = sc.nextInt();
//         float avg = (float)average(a, b, c);
//         System.out.println("Average: " + avg);
//     }
// }
    

// import java.util.*;


// public class Function {
//    public static void printSum(int n) {
//        int sum = 0;


//       for(int i=1; i<=n; i++) {
//         if(i % 2 != 0) {
//             sum = sum + i;
//         }
//       }


//       System.out.println(sum);
//    }
//    public static void main(String args[]) {
//       Scanner sc = new Scanner(System.in);
//       int n = sc.nextInt();
//       printSum(n);
//    }   
// }


// import java.util.*;


// public class Function {
//    public static int getGreater(int a, int b) {
//       if(a > b) {
//           return a;
//       } else {
//           return b;
//       }
//    }
//    public static void main(String args[]) {
//       Scanner sc = new Scanner(System.in);
//       int a = sc.nextInt();
//       int b = sc.nextInt();
//       System.out.println(getGreater(a, b));
//    }   
// }



// import java.util.*;


// public class Function {
//    public static Double getCircumference(Double radius) {
//        return 2 * 3.14 * radius;
//    }
//    public static void main(String args[]) {
//       Scanner sc = new Scanner(System.in);
//       Double r = sc.nextDouble();
//       System.out.println(getCircumference(r));
//    }   
// }


// import java.util.*;


// public class Function {
//    public static boolean isElligible(int age) {
//        if(age > 18) {
//            System.out.println("Elligible");
//            return true;
//        }
//        System.out.println("Not Elligible");
//        return false;
//    }
//    public static void main(String args[]) {
//       Scanner sc = new Scanner(System.in);
//       int age = sc.nextInt();
//       isElligible(age);
//    }   
// }




// public class Function {
//    public static void main(String args[]) {
//       do {


//       } while(true);
//    }   
// }




// import java.util.*;


// public class Function {
//    public static void main(String args[]) {
//        int positive = 0, negative = 0, zeros = 0;
//        System.out.println("Press 1 to continue & 0 to stop");
//        Scanner sc = new Scanner(System.in);
//        int input = sc.nextInt();


//        while(input == 1) {
//            System.out.println("Enter your number : ");
//            int number = sc.nextInt();
//            if(number > 0) {
//                positive++;
//            } else if(number < 0) {
//                negative++;
//            } else {
//                zeros++;
//            }


//            System.out.println("Press 1 to continue & 0 to stop");
//            input = sc.nextInt();
//        }


//        System.out.println("Positives : "+ positive);
//        System.out.println("Negatives : "+ negative);
//        System.out.println("Zeros : "+ zeros);
//    }   
// }



// import java.util.*;


// public class Function {
//     public static int power(int x, int n) {
//         int result = 1;
//         for(int i=0; i<n; i++) {
//             result = result * x;
//         }
//         return result;
//     }
//    public static void main(String args[]) {
//        System.out.println("Enter x");
//        Scanner sc = new Scanner(System.in);
//        int x = sc.nextInt();
//        System.out.println("Enter n");
//        int n = sc.nextInt();


//        int result = power(x, n);
      


//        System.out.println("x to the power n is : "+ result);
//    }   
// }



// import java.util.*;


// public class Function {
//     public static int gcd(int n1, int n2) {
//         while(n1 != n2) { 
//             if(n1>n2) {
//                 n1 = n1 - n2;
//             } else {
//                 n2 = n2 - n1;
//             }
//         }
//         return n1;
//     }
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        int n1 = sc.nextInt();
//        int n2 = sc.nextInt();


//        int result = gcd(n1, n2);
//        System.out.println("GCD is : "+ result);
//        sc.close();
//    }   
// }



import java.util.*;


public class Function{
    public static void fibonacci(int n) {
        
        if(n <= 0) {
            System.out.println("Please enter a positive integer");
            return;
        }
        int a = 0, b = 1;
        for(int i=2; i<=n; i++) {
            System.out.print(a+" ");
               
            int temp = a+b;
            a = b;
            b = temp;
        }
        System.out.println();
            
    }
    public static void main(String args[]) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       fibonacci(n);
      
     
       
    }   
}



