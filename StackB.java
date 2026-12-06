import java.util.*;
// import java.util.ArrayList;
// public class Stacks {
    
//         static class Stack {
//             //Aasan bhasha mein kahein toh, static class ka matlab hai yeh Stack class ab ekdum azaad hai. Isse use karne ke liye aapko bahar wali 'StackB' class ka object banane ki zarurat nahi padegi. Yeh bas ek helper tool ki tarah hai jo main class ke andar rakha gaya hai taaki sab kuch ek saath organized rahe.
//             static ArrayList<Integer> list = new ArrayList<>();
//             public static boolean isEmpty() {
//                 return list.size() == 0;
//             }

//             //push
//             public static void push(int data) {
//                 list.add(data);
//             }

//             //pop
//             public static int pop() {
//                 if (isEmpty()) {
//                     return -1;
//                 }
//                 int top = list.get(list.size() - 1);
//                 list.remove(list.size() - 1);
//                 return top;
//             }
//             //peek
//             public static int peek() {
//                 if (isEmpty()) {
//                     return -1;
//                 }
//                 return list.get(list.size() - 1);
//             }

//         }public static void main(String[]args){
//             Stack s = new Stack();
//             //Kyunki Stack class static hai, isliye humein StackB sb = new StackB(); karke bahar wali class ka object nahi banana pada. Humne seedha Stack s = new Stack(); likh diya.
//             s.push(1);
//             s.push(2);
//             s.push(3);
//             while (!s.isEmpty()) {
//                 System.out.println(s.peek());
//                 s.pop();
//             }
//         }
// }

//STACK IMPLEMENTATION USING LINKED LIST
// public class Stacks {
//     static class Node {
//         int data;
//         Node next;

//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     static class Stack {
//          static Node head = null;
    
//         public static boolean isEmpty() {
//             return head == null;
//         }

//         //push
//         public static void push(int data) {
//             Node newNode = new Node(data);
//             if (isEmpty()) {
//                 head = newNode;
//                 return;
//             }
//             newNode.next = head;
//             head = newNode;
//         }

//         //pop
//         public static int pop() {
//             if (isEmpty()) {
//                 return -1;
//             }
//             int top = head.data;
//             head = head.next;
//             return top;
//         }

//         //peek
//         public static int peek() {
//             if (isEmpty()) {
//                 return -1;
//             }
//             return head.data;
//         }
//     }
    // public static void main(String[] args) {
    //     Stack s = new Stack();
    //     s.push(1);
    //     s.push(2);
    //     s.push(3);
    //     while (!s.isEmpty()) {
    //         System.out.println(s.peek());
    //         s.pop();
    //     }
    // }
// }

//STACK IMPLEMENTATION USING JAVA COLLECTIONS FRAMEWORK
    // public static void main(String[] args) {
    //     // Stack s = new Stack();
    //     Stack<Integer> s = new Stack<>();//this is we used in coding interview and dsa rounds
    //     s.push(1);
    //     s.push(2);
    //     s.push(3);
    //     while (!s.isEmpty()) {
    //         System.out.println(s.peek());
    //         s.pop();
    //     }
    // }

    //PUSH AT THE BOTTOM OF THE STACK
    // public class StackB {
        // public static void pushAtBottom(Stack<Integer> s, int data) { //O(n)

        //     if (s.isEmpty()) {//4 ko push kr dege
        //         s.push(data);
        //         return;
        //     }
        //     //kaam
        //     int top = s.pop();
        //     pushAtBottom(s, data);
        //     s.push(top);
        // }

    //     public static void main(String[] args) {
    //         Stack<Integer> s = new Stack<>();
    //         s.push(1);
    //         s.push(2);
    //         s.push(3);
        
    //         System.out.println(s);

    //         pushAtBottom(s, 4);
    //         while (!s.isEmpty()) {
    //             System.out.println(s.pop());
    //         }
    //     }
    // }

    //REVERSE A STRING USING A STACK
    // public class StackB {
        
    //     public static String reverseString(String str) {
    //         Stack<Character> s = new Stack<>();
    //         int idx = 0;
    //         while (idx < str.length()) {
    //             s.push(str.charAt(idx));
    //             idx++;
    //         }
    //         StringBuilder result = new StringBuilder();//for less time complexity we use string builder instead of string concatenation
    //         while (!s.isEmpty()) {
    //             char curr = s.pop();
    //             result.append(curr);
    //     }
    //     return result.toString();
    // }
    //     public static void main(String[] args) {
    //         String str = "Hello";
    //        String result = reverseString(str);
    //        System.out.println(result);
    //     }
    // }

    //REVERSING A STACK USING RECURSION
//     public class StackB {
//         public static void pushAtBottom(Stack<Integer> s, int data) { //O(n)

//             if (s.isEmpty()) {//4 ko push kr dege
//                 s.push(data);
//                 return;
//             }
//             //kaam
//             int top = s.pop();
//             pushAtBottom(s, data);
//             s.push(top);
//         }

//         public static void printStack(Stack<Integer> s) {
      
//             while (!s.isEmpty()) {
//               System.out.println(s.pop());
//             }
//         }
//         public static void reverseStack(Stack<Integer> s) {
//             if (s.isEmpty()) {
//                 return;
//             }
//             int top = s.pop();
//             reverseStack(s);
//             pushAtBottom(s, top);
//         }
//         public static void main(String[] args) {
//             Stack<Integer> s = new Stack<>();
//             s.push(1);
//             s.push(2);
//             s.push(3);
//             //3 2 1
           
//             reverseStack(s);
//             printStack(s);
// //1 2 3
//         }}

//STOCK SPAN PROOBLEM
// public class StackB{
//     public static void stockSpan(int stocks[], int span[]) {
//         Stack<Integer> s = new Stack<>();
//         span[0] = 1;
//         s.push(0);
//         for (int i = 1; i < stocks.length; i++) {
//             int currPrice = stocks[i];
//             while (!s.isEmpty() && currPrice > stocks[s.peek()]) {
//                 s.pop();
//             }
//             if (s.isEmpty()) {
//                 span[i] = i + 1;
//             } else {
//                 int prevHigh = s.peek();
//                 span[i] = i - prevHigh;
//             }
//             s.push(i);
//         }
//     }
//     public static void main(String[]args){
//         int stocks[] = {100, 80, 60, 70, 60, 85, 100};
//         int span[] = new int[stocks.length];
//         stockSpan(stocks, span);
     
//         for (int i = 0; i < span.length; i++) {
//             System.out.println(span[i] + " ");
//         }
//     }
// }


//VALID PARENTHESIS PROBLEM
// public class StackB {
//     public static boolean isValid(String str) {
//         Stack<Character> s = new Stack<>();

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

//             if (ch == '(' || ch == '{' || ch == '[') {
//                 s.push(ch);
//             } else {
//                 if (s.isEmpty()) {
//                     return false;
//                 }
//                 if ((s.peek() == '(' && ch == ')') ||
//                     (s.peek() == '{' && ch == '}') ||
//                     (s.peek() == '[' && ch == ']')) {
//                     s.pop();
//                 } else {
//                     return false;
//                 }
//             }
//         }
//         return s.isEmpty();
//     }

//     public static void main(String[] args) {
//         String str = "{[()]}";
//         System.out.println(isValid(str)); // Output: true
//     }
// }

// //DUPLICATE PARENTHESES PROBLEM
// public class StackB {

//     public static boolean duplicateParentheses(String str) {//O(n)
//         Stack<Character> s = new Stack<>();

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

        //     //closing
        //     if (ch == ')') {
        //         int count = 0;
        //         while (s.peek() != '(') {
        //             s.pop();
        //             count++;
        //         }

        //         if (count < 1) {
        //             return true; // Duplicate parentheses found
        //         }
        //          else {
        //         s.pop(); //opening pair
        //     }
        // }else {
        //         s.push(ch); //opening
        //     }
        // }

//         if(ch==')'){
//             int count=0;
//             while(s.peek()!='('){
//                 s.pop();
//                 count++;
//             }
//             if(count<1){
//                 return true;
//         }    }else{
//             //opening
//             s.push(ch);
              
//             }
       
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         String str = "((a+b))";
//         System.out.println(duplicateParentheses(str)); // Output: true
//     }
// }

//MAXIMUM AREA OF HISTOGRAM
public class StackB {
    public static void maxArea(int arr[]) { //O(n)
        int maxArea = 0;
        int nsr [] = new int[arr.length];
        int nsl [] = new int[arr.length];

        //next smaller right O(n)
        Stack<Integer> s = new Stack<>();
      
        for(int i=arr.length-1;i>=0;i--){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=arr.length;
            }else{
                nsr[i]=s.peek();
            }
            s.push(i);
        }

        //next smaller left O(n)
        s = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i]=-1;
            }else{
                nsl[i]=s.peek();
            }
            s.push(i);
        }
       
        //current Area : width = j-i-1 = nsr[i]-nsl[i]-1
        for(int i=0;i<arr.length;i++){
            int height = arr[i];
            int width = nsr[i]-nsl[i]-1;
            int currArea = height*width;
            maxArea=Math.max(maxArea,currArea);
        }
        System.out.println("max area in histogram is : "+maxArea);}

    public static void main(String[] args) {
        int arr[] = {2, 1, 5, 6, 2, 3};
    maxArea(arr); // Output: 10
    }
}