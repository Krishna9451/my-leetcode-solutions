public class leetSol4 {
    double medOfSortedArrays(int nums1[],int nums2[]){
      int low=0;
      int right=0;
      int high=nums1.length+nums2.length;
      
      
      
      int temp[]=new int[high];
      int k=0;
      while(low<nums1.length&&right<nums2.length){
        if(nums1[low]<nums2[right]){
           temp[k++]=nums1[low++];
        }
        else{
            temp[k++]=nums2[right++];
        }
      }
      while(low<nums1.length){
        temp[k++]=nums1[low++];
      }
      while (right<nums2.length){
        temp[k++]=nums2[right++];
      }
      for(int i=0;i<temp.length;i++){
        System.out.print(temp[i]+" ");
      }
      //now median
      int loww=0;
      int highh=temp.length-1;
      int mid=temp.length/2;
      double median;
      if(temp.length%2==0){
         median=(temp[mid-1]+temp[mid])/2;
      }
      else{
        median=temp[mid];
      }
      System.out.println("median"+median);
      return median;
      

    }
    public static void main(String args[]){
        leetSol4 sol=new leetSol4();
        int num1[]={1,4,8};
        int num2[]={3,5,9};
        sol.medOfSortedArrays(num1,num2);
        

    }
}
