
 class leetSol342 {
    public boolean isPowerOfFour(int n) {
        return (n>0&&(n&n-1)==0&&(n&0x55555555)!=0);
        
    }
}
//Powerof4 //BruteForce
// public class Solution{
//   boolean powerof4(int n){
//     if(n<=0){
//       return false;
//     }
//     int x=1;
//     while(x<=n){
//       if(x==n){
//         return true;
//       }
//       x=x*4;
      //     }
//     return false;
//   }
//   public static void main(String args[]){
//     Solution sol=new Solution();
//     System.out.print(sol.powerof4(8));
//   }
// }
//OptiMALONe
// public class Solution {
//   boolean powerofFour(int n){
//     return (n>0&&(n&n-1)==0&&(n&0x55555555)!=0);
//   }
//   public static void main(String args[]){
//         Solution sol=new Solution();
//        System.out.print(sol.powerofFour(64));
    // }
// }

