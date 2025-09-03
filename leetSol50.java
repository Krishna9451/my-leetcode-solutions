
class leetSol50 {
    public double myPow(double x, int n) {
        double ans=1;
        long power=n;
        if(power<0){
            x=1/x;
            power=-power;
        }
        while(power>0){
            if(power%2==1){
                ans=ans*x;
                power=power-1;
            }
            power=power/2;
            x=x*x;

        }
        
        return ans;
    }
}
//pOWER(x,n)
// public class Solution{
//   public double myPow (double x,int n){
//     double result=1;
//     for(int i=0;i<n;i++){
//         result=result*x;
//     }
//     return result;
//   }
//   public static void main(String args[]){
//     Solution sol=new Solution ();
//     System.out.println(sol.myPow(5,2));
//   }
// }
//optimal
// public class Solution{
//  double powxofn(double x,int n){
//   double ans=1;
  //   long power=n;
//   if(power<0){
//  x=1/x;
//   power=-power;
//   }
//   while(power>0){
//     if(power%2==1){
//       ans=ans*x;
//       power=power-1;
//     }
//     x=x*x;
//     power=power/2;
//   }
//   return ans;
//  }
//  public static void main (String args[]){
//   Solution sol=new Solution ();
//  double res=sol.powxofn(8,1);
//   System.out.println(res);
//  }
// }

