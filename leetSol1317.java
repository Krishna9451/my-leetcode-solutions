import java.util.*;
public class leetSol1317{
    public int[] intTo2intSum0(int n){
        int a=1;int b=n-1;
        while(!isNoZero(a)||!isNoZero(b)){
            a++;
            b--;
        }
        return new int[]{a,b};
    }
        
       boolean isNoZero(int num){
       while(num>0){
            if( num%10==0 ){
            return false;
            }
            num=num/10;
    }
    return true;
    }

    public static void main (String args[]){
        leetSol1317 sol=new leetSol1317();
        System.out.print(Arrays.toString(sol.intTo2intSum0(90)));
    }
}