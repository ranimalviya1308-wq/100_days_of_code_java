// public class Recursion {
//     //print no from n to 1 in decreasing order
//     public static void printDec(int n){
//         if(n==1){
//             System.out.println(n);
//             return;
//         }
//         System.out.print(n+" ");
//         printDec(n-1);
//     }
//     public static void main(String[] args){
//      int n = 10;
//      printDec(n);

//     }
// }

// //print no from n to 1 in increasing order
// public class Recursion{
// }
// public static void PrintInc(int n){
// if(n==10){
//     System.out.println(n);
//     return;
// }
// System.out.print(n+" ");
// PrintInc(n+1);
// }
//  public static void main(String[] args){
//     int n = 1;
//     PrintInc(n);
//     }
//
//ANOTHER WAY
// public class Recursion {
    //print no from n to 1 in increasing order
//     public static void printInc(int n){
//         if(n==1){
//             System.out.print(n+" ");
//             return;
//         }
//         printInc(n-1);
//         System.out.print(n+" ");
        
//     }
//     public static void main(String[] args){
//      int n = 10;
//      printInc(n);

//     }
// }

//CALCULATE FACTORIAL OF A NUMBER
// public class Recursion{
   
// public static int fact(int n){
//     if(n==0){//base class
//         return 1;
//     }
//     int fnm1 = fact(n-1);
//     int fn = n*fact(n-1);
//     return fn;
// }
//  public static void main(String []args){
//      int n = 5 ;
//     System.out.println(fact(n));
//     }

// }//time complexity --O(n) space is same

// //PRINT SUM OF FIRST N NATURAL NUMBER
// public class Recursion{
   
// public static int Sum(int n){
//     if(n==1){//base class
//         return 1;
//     }
//     int Snm1 = Sum(n-1);
//     int Sn = n+Sum(n-1);
//     return Sn;
// }
//  public static void main(String []args){
//      int n = 5 ;
//     System.out.println(Sum(n));
//     }
// }

//pRINT NTH FIBONACCI NUMBER
// public class Recursion{
    

// public static int fib(int n){
//     if(n==0 || n==1){
//         return n;
//     }
    
//     int fibnm1 = fib(n-1);
//     int fibnm2 = fib(n-2);
//     int fibn = fib(n-1)+fib(n-2);
//     return fibn;

// }
// public static void main(String[] args){
//        int n = 9;
       
//        System.out.println(fib(8));
//        System.out.println(fib(9));

//        System.out.println(fib(10));
//        System.out.println(fib(11));
//        System.out.println(fib(12));
//     }
// }

//CHECK IF A GIVEN ARRAY IS SORTED OR NOT
// public class Recursion{
//     public static boolean isSorted(int arr[] , int i){
//         if(i == arr.length-1){
//             return true;
//         }
//         if(arr[i]>arr[i+1]){
//             return false;
//         }return isSorted(arr, i+1);
//     }
//     public static void main(String[] args){
//         int arr[] = {1,2,3,4,5};
//         System.out.println(isSorted(arr, 0));
//   }
// }

//WAF TO FIIND OOUT THE FIRST OCCURENCE OF AN ELEMENT IN AN ARRAY
// public class Recursion{
//     public static int firstOccurence(int arr[],int key, int i){
//         if(i==arr.length){
//             return -1;
//         }
//         if(arr[i] == key){
//             return i;
//         }
//         return firstOccurence(arr, key, i+1);
//     }
//     public static void main(String[] args){
//     int arr[] ={3,5,4,2,5,6,6,31,3,5,6};
//     System.out.println(firstOccurence(arr, 4, 0));
//     }
// }

//WAF TO FIIND OOUT THE lasT OCCURENCE OF AN ELEMENT IN AN ARRAY
// public class Recursion{
//     public static int lastIndex(int arr[],int key,int i){
//         if(i==arr.length){
//             return -1;
//         }int isFound = lastIndex(arr,key,i+1);
//         if(isFound==-1 && arr[i]==key){
//             return i;
//         }
//         return isFound;
//     }
//         //esa bhi kr skte h
//         // if(isFound!=-1){
//         //     return isFound;
//         // }
//         // //check with self
//         // if(arr[i]==key){
//         //   return i;  
//         // }
    
//     public static void main(String[]args){
//        int arr[] ={3,4,64,2,3,4,2};
//        System.out.println(lastIndex(arr, 4, 0));
//     }
// }

//POWER X^N
// public class Recursion{
//     public static int power(int x,int n){
//         if(n==0){
//             return 1;//base case
//         }
//         return x * power(x,n-1);//recursion line
//     }
//     public static void main(String[]args){
  
//     System.out.println(power(2,10));
//     }
// }//tc - O(n)
// // sc - O(n)

//optimized approach
// public class Recursion{
//     public static int optimizedPower(int a,int n){
//         if(n==0){
//             return 1;
//         }
//         int halfPowerSq = optimizedPower(a, n/2) * optimizedPower(a, n/2);
//         //n is odd
//         if(n%2 !=0){
//             halfPowerSq = a * halfPowerSq;
//         }
//         return halfPowerSq;
//     }
//     public static void main(String[]args){
//     System.out.println(optimizedPower(2, 5));
//     }
// }//O(n) - tc

//ANOTHER SOLUTION
// public class Recursion{
//     public static int optimizedPower(int a,int n){
//         if(n==0){
//             return 1;
//         }
//         int halfPower = optimizedPower(a, n/2) ;
//         int halfPowerSq = halfPower * halfPower;
//         //n is odd
//         if(n%2 !=0){
//             halfPowerSq = a * halfPowerSq;
//         }
//         return halfPowerSq;
//     }
//     public static void main(String[]args){
//     System.out.println(optimizedPower(2, 5));
//     }//O(log n)
// }

// //TILING PROBLEM
// public class Recursion{
//     public static int tilingProblem(int n){  //2 * n floor size
//         //base case 
//         if(n==0 || n==1){
//             return 1;
//         }
        
//         //kaam 
//         //vertical choice
//         int fnm1 = tilingProblem(n-1);

//         //horizontal choice 
//         int fnm2 = tilingProblem(n-2);

//         int totWays = fnm1 + fnm2;
//         return totWays;

//     }
//     public static void main(String[]args){
//         System.out.println(tilingProblem(4));

//     }
// }

// //REMOVE DUPLICATES IN A STRING
// public class Recursion{
//     public static void removeDuplicate(String str, int idx, StringBuilder newStr, boolean[] map){
//      if(idx == str.length()){
//         System.out.println(newStr);
//         return;
//      }   

//      //kaam
//      char currChar = str.charAt(idx);
//      if(map[currChar-'a'] == true){
//         //duplicate
//         removeDuplicate(str, idx+1, newStr,map);
//      }else{
//         map[currChar-'a'] = true;
//         removeDuplicate(str, idx+1, newStr.append(currChar),map);
//      }
//     }
//     public static void main(String[]args){
//         String str = "appnnacollege";
//         removeDuplicate(str, 0, new StringBuilder(""),new boolean[26]);
//     }
// }

//FRIEND PAIRING PROBLEM
// public class Recursion{
//     public static int frienPairing(int n){
//         if( n == 1 || n==2){
//             return n;
//         }

//         // //choice 
//         // //single
//         // int fnm1 = frienPairing(n-1);

//         // //pair
//         // int fnm2 = frienPairing(n-2);
//         // int pairWays = (n-1) * fnm2;

//         // //tot ways
//         // int totWays = fnm1 + pairWays;
//         // return totWays;

//         //one line stt
//         return frienPairing(n-1) + (n-1) * frienPairing(n-2);
//     }
//     public static void main(String[]args){
//      System.out.println(frienPairing(3));    }
// }

//BINARY STRINGS PROBLEM
public class Recursion{
    public static void printBinaryStrings(int n, int lastPlace, String str){
        //base case
        if(n==0){
            System.out.println(str);
            return;
        }

        //kaam 
        printBinaryStrings(n-1, 0,str+"0");
        if (lastPlace ==0 ){
        printBinaryStrings(n-1, 1, str+"1");
    }  
}
    public static void main(String[] args){
        printBinaryStrings(5, 0, "");
    }
}