
    class leetSol231 {
    public boolean isPowerOfTwo(int n) {
       return (n>0&&(n&n-1)==0);
        
        
    }
}
//Power of two 
//Brute force
// class Solution {
 //   boolean powerof2(int n){
//     if(n<=0){
//       return false;
//     }
//     int x=1;
//     while(x<=n){
//       if(x==n){
//        return true;
//       }
//       x=x*2;
//     }
//     return false;
//   }
//   public static void main(String args[]){
//     Solution sol=new Solution ();
//     System.out.print(sol.powerof2(7));
//   }
// }
//OPTIMAl
// class Solution{
//   boolean powerof2(int n){
//     return(n>0&&(n&n-1)==0);
//   }
//   public static void main(String args[]){
//         Solution sol=new Solution ();
//         System.out.print(sol.powerof2(2));
//       }
//     }

