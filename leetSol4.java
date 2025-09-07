// public class leetSol4 {
//     double medOfSortedArrays(int nums1[],int nums2[]){
//       int low=0;
//       int right=0;
//       int high=nums1.length+nums2.length;
      
      
      
//       int temp[]=new int[high];
//       int k=0;
//       while(low<nums1.length&&right<nums2.length){
//         if(nums1[low]<nums2[right]){
//            temp[k++]=nums1[low++];
//         }
//         else{
//             temp[k++]=nums2[right++];
//         }
//       }
//       while(low<nums1.length){
//         temp[k++]=nums1[low++];
//       }
//       while (right<nums2.length){
//         temp[k++]=nums2[right++];
//       }
//       for(int i=0;i<temp.length;i++){
//         System.out.print(temp[i]+" ");
//       }
//       //now median
//       int loww=0;
//       int highh=temp.length-1;
//       int mid=temp.length/2;
//       double median;
//       if(temp.length%2==0){
//          median=(temp[mid-1]+temp[mid])/2;
//       }
//       else{
//         median=temp[mid];
//       }
//       System.out.println("median"+median);
//       return median;
      

//     }
//     public static void main(String args[]){
//         leetSol4 sol=new leetSol4();
//         int num1[]={1,4,8};
//         int num2[]={3,5,9};
//         sol.medOfSortedArrays(num1,num2);
        

//     }
// }
public class leetSol4{
    double medOfSortedArrays(int[] nums1,int[] nums2){
        //to avoid binary search in nums2 change nums2 to nums1 
        //if length of nums2 is greater
        int n1=nums1.length;
        int n2=nums2.length;
        if(n2>n1){
            return medOfSortedArrays(nums2,nums1);
        }
        int start=0;
        int end=n1;
        while(start<=end){
        
        int N=n1+n2;
        int cut1=start+(end-start)/2;
        int cut2=N/2-cut1;
        int l1=(cut1==0)?Integer.MIN_VALUE:nums1[cut1-1];
        int l2=(cut2==0)?Integer.MIN_VALUE:nums2[cut2-1];
        int r1=(cut1==n1)?Integer.MAX_VALUE:nums1[cut1];
        int r2=(cut2==n2)?Integer.MAX_VALUE:nums2[cut2];
        //VALID PARTIONING CONDITION 
        if(l1<=r2&&l2<=r1){
            //now median
            if(N%2==0){
                return (double) (Math.min(l1,l2)+Math.max(r1,r2))/2;
                
            }
            else{
                return (double)(Math.min(r1,r2));
            }
        }
        else if(l1>r2){
            end=cut1-1;
        }
        else{
            start=cut1+1;
        }
    }
    return 0.0;

  }
  public static void main(String args[]){
    leetSol4 sol=new leetSol4();
    int input1[]={4,6,8,13};
    int input2[]={3,5,7,11};

    System.out.println(sol.medOfSortedArrays(input1,input2));
  }
}
