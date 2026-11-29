import java.util.ArrayList;
import java.util.Collections;

import javax.print.attribute.standard.NumberUpSupported;
public class Main{
// public static void swap(ArrayList<Integer>list, int idx1, int idx2){
//         int temp = list.get(idx1);
//         list.set(idx1 , list.get(idx2));
//         list.set(idx2 , temp);
//        }
    // public static void main(String[]args){
        // ArrayList<Integer>list = new ArrayList<>();

        // //add element
        // list.add(1);//O(1)
        // list.add(3);
        // list.add(3);
        // list.add(1,8);//O(n)
        // System.out.println(list);

    //     //get operation
    //     int element = list.get(2);//index wala element dega ye
    //     System.out.println(element);//O(1)

    //     //remove element //delete
    //     list.remove(2);//index wala element dega ye
    //     System.out.println(list);//O(n)
        
    //     //set element at index
    //     list.set(1,10); //index wala element dega ye or phir vo value bhi
    //     System.out.println(list);//O(n)

    //     //contains element
    //     //true false return karega
    //     System.out.println(list.contains(1));
    //     System.out.println(list.contains(3));
    //     System.out.println(list.contains(2));//O(n)

    //     System.out.println(list.size());

    //     //print the arraylist
    //     for(int i =0 ;i<list.size();i++){
    //         System.out.print(list.get(i)+" ");
    //     }System.out.println();

    //     //print reverse of an arraylist
    //     for(int i = list.size()-1;i>=0 ;i--){
    //         System.out.print(list.get(i) + " ");
    //     }System.out.println();

    //    //find maximum in an arraylist
    //    int max = Integer.MIN_VALUE;
    //    for(int i = 0 ;i<list.size();i++){
    //     // if(max<list.get(i)){
    //     //     max = list.get(i);
    //     // }
    //      max = Math.max(max,list.get(i));
    //    }
    //    System.out.println("max element = " + max);

    //    SWAP TWO NumberS
        // int idx1 = 1 , idx2 = 2;
        // System.out.println(list);
        // swap(list,idx1,idx2);
        // System.out.println(list);

        //SORTING AN ARRAYLIST in ascending order
        // Collections.sort(list);
        // System.out.println(list);

        // //in descending order
        // Collections.sort(list,Collections.reverseOrder());
        // System.out.println(list);

        // //MULTIDIMENSIONAL ARRAYLIST
        // ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();
        // ArrayList<Integer>list = new ArrayList<>();
        // list.add(1) ;
        // list.add(2);
        // mainlist.add(list);

        // ArrayList<Integer> list2 = new ArrayList<>();
        // list2.add(3);
        // list2.add(3);
        // mainlist.add(list2);

        // for(int i = 0 ;i<mainlist.size();i++){
        //     ArrayList <Integer>currlist = mainlist.get(i);
        //     for(int j = 0 ;j<currlist.size();j++){
        //         System.out.print(currlist.get(j) + " ");
        //     }System.out.println();
        //  }System.out.println(mainlist);

         //just another
        // ArrayList<ArrayList<Integer>>mainlist = new ArrayList<>();
        // ArrayList<Integer> list1 = new ArrayList<>();
        // ArrayList<Integer> list2 = new ArrayList<>();
        // ArrayList<Integer> list3 = new ArrayList<>();

        // for(int i= 1;i<=5 ;i++){
        //     list1.add(i*1);
        //     list2.add(i*2);
        //     list3.add(i*3);
        // }
        // mainlist.add(list1);
        // mainlist.add(list2);
        // mainlist.add(list3);
       
        // System.out.println(mainlist);
        // //nested loops
        // for(int i =0 ;i<mainlist.size();i++){
        //     ArrayList<Integer>currlist = mainlist.get(i);
        //     for(int j = 0;j<currlist.size();j++){
        //         System.out.print(currlist.get(j) + " ");
        //     }System.out.println();
        // }
        
        //CONTAINER WITH MOST WATER
    //     public static int storeWater(ArrayList<Integer>height){
    //         int maxWater = 0;
    //         //brute force --O(n^2)
    //         for(int i = 0 ;i<height.size();i++){
    //             for(int j = i+1;j<height.size();j++){
    //                 int ht = Math.min(height.get(i),height.get(j));
    //                 int width = j-i;
    //                 int currWater = ht * width;
    //                 maxWater = Math.max(maxWater,currWater);
    //             }
    //         }
    //         return maxWater;
    // }
    
    //optimized soln = O(n)
//     public static int storeWater(ArrayList<Integer>height){
//         int maxWater = 0;
//         int lp = 0;
//         int rp =height.size()-1 ;

//         while(lp<rp){
//             //calculate water area
//             int ht = Math.min(height.get(lp),height.get(rp));
//             int width = rp -lp;
//             int currWater = ht* width;
//             maxWater = Math.max(maxWater,currWater);

//             //update ptr
//             if(height.get(lp) < height.get(rp)){
//                 lp++;
//             }else{
//                 rp--;
//             }
//         }return maxWater;
//     }
//     public static void main(String[]args){
//         ArrayList<Integer> height = new ArrayList<>();
//         height.add(1);
//          height.add(8);
//           height.add(6);
//            height.add(2);
//           height.add(5);
//           height.add(4);
//           height.add(8);
//           height.add(3);
//           height.add(7);
            
//                 System.out.println(storeWater(height));

//     }
// }

// PAIR SUM 1 BRUTE FORCE APPROACH
// public static boolean pairSum1(ArrayList<Integer>list, int target){
//     for(int i = 0 ;i<list.size() ;i++){
//         for(int j = i+1;j<list.size();j++){
//             if(list.get(i) + list.get(j) ==  target){
//                 return true;
//             }
//         }
//     }return false;
// }

//    public static void main(String[]args){
//     ArrayList<Integer>list = new ArrayList<>();
//     //1,2,3,4,5,6
//     list.add(1);
//     list.add(2);
//     list.add(3);
//     list.add(4);
//     list.add(5);
//     list.add(6);
//     int target = 5;//50

//     System.out.println(pairSum1(list, target));
// }

// //OPTIMIZED SOLUTION
// public static boolean pairSum1 (ArrayList<Integer>list, int target){
//     int lp = 0 ;
//     int rp = list.size()-1;

//     while(lp!=rp){
//         //case 1 
//         if(list.get(lp) + list.get(rp) == target){
//             return true;
//         }
//         //case 2 
//         if(list.get(lp) + list.get(rp) <target ){
//             lp++;
//         }else{
//             //case 3
//             rp--;
//         }
//     }return false;
// }}

// //PAIR SUM 2
// PAIR SUM 2 BRUTE FORCE APPROACH
// public static boolean pairSum2(ArrayList<Integer>list, int target){
//     for(int i = 0 ;i<list.size() ;i++){
//         for(int j = i+1;j<list.size();j++){
//             if(list.get(i) + list.get(j) ==  target){
//                 return true;
//             }
//         }
//     }return false;
// }


//2 pointer approach//O(n) tc
public static boolean pairSum2(ArrayList<Integer>list, int target){
    int bp = -1;
    int n = list.size();
    for(int i =0 ;i<list.size();i++){
        if(list.get(i) > list.get(i+1)){
            //breaking point
            bp  = i;
            break;
        }
    }
    int lp = bp+1;//smallest
    int rp = bp;//largest

    while(lp!= rp){
        //case 1
        if(list.get(lp) + list.get(rp) == target){
            return true;
        }
        //case 2
        if(list.get(lp) + list.get(rp)< target){
            lp = (lp+1)%n;
        }else{
            //case 3
            rp = (n+rp-1)%n;
        }
    }return false;
}

   public static void main(String[]args){
    ArrayList<Integer>list = new ArrayList<>();
    
    list.add(11);
    list.add(15);
    list.add(6);
    list.add(8);
    list.add(9);
    list.add(10);
    int target = 16;//50

    System.out.println(pairSum2(list, target));
}
}