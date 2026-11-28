// // public class Backtracking{
// //     public static void changeArr(int arr[],int i ,int val){

// //         //base case
// //         if(i==arr.length){
// //             printArr(arr);
// //             return;
// //         }
// //         //recursion
// //         arr[i] = val;
// //         changeArr(arr,i+1, val+1);//func call step
// //         arr[i] = arr[i] - 2;//backtracking step
// //     }
// //     public static void printArr(int arr[]){
// //         for(int i =0 ;i<arr.length;i++){
// //             System.out.print(arr[i] + " ");
// //         }System.out.println();
// //     }
// //         public static void main(String[]args){
// //             int arr[] = new int[5];
// //             changeArr(arr,0,1);
// //             printArr(arr);
// // }
// // }//tc - O(n) sc - O(n)

// // //find subsets
// // public class Backtracking{

// //     public static void findSubsets(String str, String ans, int i){
// //         //base case
// //         if(i==str.length()){
// //             if(ans.length()==0){
// //                 System.out.println("null");
// //             }else{
// //             System.out.println(ans);}
// //             return;
// //         }

// //         //YES choice
// //         findSubsets(str, ans+str.charAt(i),i+1);
// //         //noo choice
// //         findSubsets(str, ans, i+1);
        
// //     }
// //     public static void main(String[]args){
// //         String str = "abc";
// //         findSubsets(str, "", 0);
// //     }
// // }tc  -- O(n * 2n)
// //sc - O(n)

// //FIND PERMUTATION
// // public class Backtracking{
// //     public static void findPermutation(String str, String ans){
// //         //base case
// //         if(str.length() == 0){
// //             System.out.println(ans);
// //         }

// //         //recursion
// //         for(int i =0 ;i<str.length();i++){
// //             char curr = str.charAt(i);
// //             //"abcde" => "ab" + "de" = abde
// //          String Newstr = str.substring(0,i) + str.substring(i+1);
// //             findPermutation(Newstr, ans+curr);

// //         }
// //     }
// //     public static void main(String[]args){
// //      String str = "abc";
// //    findPermutation(str, "");
// //     }
// // }//tc - O(n*n!)

// //N QUEENS
// public class Backtracking{
//     public static boolean isSafe(char board[][],int row , int col){
//         //vertically up
//         for(int i = row -1 ;i>=0 ;i--){
//             if(board[i][col] == 'Q'){
//                 return false;
//             }
//         }

//         //diagonal left up
//         for(int i = row -1 , j= col-1 ;i>=0 && j>=0 ;i-- ,j--){
//             if(board[i][j] == 'Q'){
//                 return false;
//             }
//         }

//         //diag right up
//         for(int i = row - 1, j= col+1 ; i>=0 && j<board.length;i--,j++){
//             if(board[i][j] == 'Q'){
//                 return false;
//             }
//         }return true;
//     }

//     // public static void nQueens(char board[][] , int row){
//     //     //base
//     //     if(row == board.length){
//     //         printBoard(board);
//     //         count++;//to total ways
//     //         return;
//     //     }

//     //print 1 soln
//     public static boolean nQueens(char board[][], int row){
//         //base
//         if(row == board.length){
//             count++;
//             return true;
//         }

//         //print 1 soln
//         //column loop
//         for(int j =0 ;j<board.length;j++){
//            if(isSafe(board, row, j)){
//             board[row][j] = 'Q';
//             if(nQueens(board,row+1)){
//                 return true;
//             }
//             board[row][j] = 'X';//backtracking step
//            }
//         }return false;
//     }
//     //     //column loop
//     //     for(int j = 0 ;j<board.length;j++){
//     //         if(isSafe(board, row, j)){
//     //             board[row][j] = 'Q';
//     //             nQueens(board, row+1 ); //function call
//     //             board[row][j] = 'X';

//     //         }
//     //     }
//     // }

//     public static void printBoard(char board[][]){
//         System.out.println("------- chess board-------");
//         for(int i = 0;i<board.length;i++){
//             for(int j = 0 ; j< board.length ;j++){
//                 System.out.print(board[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     //to count no of ways
//     static int count = 0;
// //     public static void main(String[]args){
// //       int n = 5;
// //       char board[][] = new char[n][n];
// //       //initialize
// //       for(int i = 0 ;i<n;i++){
// //         for(int j = 0 ;j<n; j++){
// //             board[i][j] = 'x';
// //         }
// //     //   } nQueens(board, 0);
// //     //   System.out.println("total no of ways to solve n queens = "+count);
// //     }
// // }
// // }
//   public static void main(String[]args){
//       int n = 5;
//       char board[][] = new char[n][n];
//       //initialize
//       for(int i = 0 ;i<n;i++){
//         for(int j = 0 ;j<n; j++){
//             board[i][j] = 'x';
//         }
//     }
//     if(nQueens(board, 0)){
//         System.out.println("Solution is possible");
//         printBoard(board);
//     }else{
//         System.out.println("Solution is not possible");
//     }
// }
// }

// //grid ways
// public class Backtracking{
//     public static int gridWays(int i , int j , int n , int m){
//         //base case
//         if(i == n-1 && j == m-1){ //cond for last cell
//             return 1;
//         }else if(i == n || j==n){//boundary cross cond
//             return 0;
//         }
//        int w1 = gridWays(i+1, j, n, m);
//        int w2 = gridWays(i, j+1, n, m);
//        return w1+ w2;
//     }
//     public static void main(String[]args){
//         int n = 3 , m = 3;
//         System.out.println(gridWays(0, 0, n, m));
//     }
// }

//SUDOKU SOLVER
public class Backtracking{
    public static boolean sudokuSolver(int sudoku[][] , int row, int col){
        //base case
        if(row== 9 && col==9){
            return true;
        }else if(row ==9){
            return false;
        }

        //recursion
        
        int nextRow = row, nextCol = col+1;
        if(col+1 == 9){
            nextRow = row+1;
            nextCol = 0 ;

        }
        if(sudoku[row][col]!= 0){
            return sudokuSolver(sudoku, nextRow, nextCol);
        }
        for(int digit = 1 ;digit<=9 ;digit++){
            if(isSafe(sudoku,row,col,digit)){
                sudoku[row][col] = digit;
              if(sudokuSolver(sudoku, nextRow, nextCol)){//soln exist
                return true;
              }sudoku[row][col]= 0;
            }
        }
         return false;
    }
    public static void main(String[]args){
        int sudoku[][] = {{0,0,8,0,0,0,0,0,0},
    {4,9,0,1,5,7,0,0,2},
    {0,0,3,0,0,4,1,9,0},
    {1,8,5,0,6,0,0,2,0},
    {0,0,0,0,2,0,0,6,0},
    {9,6,0,4,0,5,3,0,0},
    {0,3,0,0,7,2,0,0,4},
    {0,4,9,0,3,0,0,5,7},
    {8,2,7,0,0,9,0,1,3}};
}
    
}