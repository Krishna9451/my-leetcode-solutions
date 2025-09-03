class leetSol326 {
    public boolean isPowerOfThree(int n) {
     return (n>0&&(1162261467%n)==0);
        
    }
}
//POwerof THree //BruteForce
// public class Solution{
//    boolean powerOf3(int n){
//     if(n<=0){
//       return false;
//     }
//     int x=1;
//     while(x<=n){
//        if(x==n){
//         return true;
//        }
//        x=x*3;
//     }
//     return false;
//    }
//    public static void main(String args[]){
//     Solution sol=new Solution ();
//     System.out.print(sol.powerOf3(81));
//    }
// }
//OPTIMAl
// public class Solution {
//   boolean power0f3(int n){
//      return (n>0&&(1162261467%n)==0);
//   }
//   public static void main(String args[]){
//         Solution sol=new Solution ();
//         System.out.print(sol.power0f3(1162261467));
//         }
// }

