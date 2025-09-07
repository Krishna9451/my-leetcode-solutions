// import java.util.*;
// public class leetSol1304 {
//     public int[] sumZero(int n) {
//         int x[]=new int[n];
//         int k=0;
//         if(n%2!=0){
//         int start=-((n)/2);
//         for(int i=0;i<n;i++){
            
//             x[k++]=start++;
            
//         }
//       }   
//             else{
//                int start=-(n/2);
                
//                 for(int i=0;i<n;i++){
//                     if(start==0){
//                         start++;
//                     }
//                     x[k++]=start++;
                   
                    
                
//                 }

//             }

//       return x;
//         }
        
        

    
//     public static void main (String args[]){
//         leetSol1304 sol=new leetSol1304();

//        System.out.print(Arrays.toString(sol.sumZero(4)));
//     }

// }
//OPTIMAL IN MEMORY
 import java.util.*;
 public class leetSol1304{
    int[]sumZero(int n){
       int result[]=new int[n];
       int k=0;
       
       for(int i=1;i<=n/2;i++){
         result[k++]=i;
         result[k++]=-i;

         

       }
       if(n%2!=0){
         result[k]=0;
       }
       
        return result; 
    }
    public static void main (String args[]){
      leetSol1304 sol=new leetSol1304();

        System.out.print(Arrays.toString(sol.sumZero(8)));
     }


 }

