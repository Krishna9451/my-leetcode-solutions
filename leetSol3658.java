class leetSol3658{
    int gcdOfOddEvenSums(int n){
        return n;  //as oddsum=n^2 and evensum=n(n+1) and their common factor is n
    }
}
//gcd of oddsum and even sum
// public class Solution {
//   public static void main (String args[]){
//     int n;
//     int odd=1;
//     int even=2;
//     int sumOdd=0;
//     int sumEven=0;
//     int count=0;
//     while(count<n){
//       sumOdd=sumOdd+odd;
//       sumEven=sumEven+even;
//       odd+=2;
//       even+=2;
//       count++;
//     }
//     int gcd=1;
//     for(int j=Math.min(sumOdd,sumEven);j>0;j--){
//       if(sumEven%j==0&&sumOdd%j==0){
//         gcd=j;
//         break;
        //       }
//     }
//     System.out.println(gcd);
//   }
// }
//Greatest common divisor of odd and even sum
// class Solution {
//   public int gcdOfOddEvenSums(int n) {
//     int odd=1;
//     int even=2;
//     int sumOdd=0;
//     int sumEven=0;
//     int count=0;
//     while(count<n){
//       sumOdd=sumOdd+odd;
//       sumEven=sumEven+even;
//       odd+=2;
//       even+=2;
//       count++;
//     }
//     int gcd=1;
//     for(int j=Math.min(sumOdd,sumEven);j>0;j--){
//       if(sumEven%j==0&&sumOdd%j==0){
//         gcd=j;
//         break;
//       }
//     }
//     return gcd;
//   }
//   public static void main (String args[]){
//     Solution sol=new Solution ();
//    int res= sol.gcdOfOddEvenSums(4);
//    System.out.println(res);
//   }
// }
//different appraoch Unreal one 
// public class Solution{
//    int gcdOddEven(int n){
//     return n;
//   }
//   public static void main (String[] args){
//     Solution sol=new Solution ();
//     System.out.println(sol.gcdOddEven(4));
    //   }
// }
