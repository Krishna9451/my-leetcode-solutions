import java.util.*;
class leetSol3683{
    public int  earlyTask(int tasks[][]){
        Set <Integer> set=new HashSet<>();
        int row=tasks.length; //task.length ,for colmn=task[0].length;
         for(int i=0;i<row;i++){
            int sum=0;
            for(int j=0;j<tasks[i].length;j++){
              sum=sum+tasks[i][j];
                }
               set.add(sum);
        }
        int min=Collections.min(set);
        set.remove(min);
         
        return min;
    }
    public static void main (String args[]){
        leetSol3683 sol =new leetSol3683 ();
        int [][]input={{1,6},{2,3},{200,600}};
       System.out.println( sol.earlyTask(input));

    }
}

//optimal one with 
//Time Complexity 0(n);
//space 0(1);
// class Solution{
//     public int earliestTime(int tasks[][]){
//         int k=Integer.MAX_VALUE;
//         for(int i=0;i<tasks.length;i++){
//             int start=tasks[i][0];
//             int end=tasks[i][1];
//             int total=start+end;
//             if(total<k){
//                 k=total;
//             }
           
//         }
//          return k;
//     }
// }