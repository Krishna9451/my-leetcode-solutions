
   class leetSol912 {
    public int[] sortArray(int[] nums) {
        mergesort(nums, 0, nums.length - 1);
        return nums;
    }

    void mergesort(int[] nums, int low, int high) {
        if (low >= high) return;

        int mid = low + (high - low) / 2;
        mergesort(nums, low, mid);
        mergesort(nums, mid + 1, high);
        merge(nums, low, mid, high);
    }

    void merge(int[] nums, int low, int mid, int high) {
        int left = low;
        int right = mid + 1;
        int[] temp = new int[high - low + 1];
        int k = 0;

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                temp[k++] = nums[left++];
            } else {
                temp[k++] = nums[right++];
            }
        }

        while (left <= mid)
        temp[k++] = nums[left++];
        ;
        while (right <= high) 
            temp[k++] = nums[right++];

        for (int i = 0; i < temp.length; i++) {
            nums[low + i] = temp[i];
        }
    }
}
 
//merge sort Time complexity o(nlogn)
// public class Solution {
//   int []arraySort(int []nums){
//     int low=0;
//     int high=nums.length-1;
//     mergeSort(nums,low,high);
//     return nums;
//   }
//   void mergeSort(int[]nums,int low,int high){
//     if(low>=high){    //Base case
//       return;
//     }
//      int mid=low+(high-low)/2;     
//       mergeSort(nums,low,mid);
//       mergeSort(nums,mid+1,high);
//       merge(nums,low,mid,high);
//     }
  //   void merge(int nums[],int low,int mid,int high){
//        int left=low;
//        int right=mid+1;
//        int temp[]=new int[high-low+1];
//        int k=0;
//        while(left<=mid&&right<=high){
//         if(nums[left]<=nums[right]){
//           temp[k]=nums[left];
//           k++;
//           left++;
//         }
//         else{
//           temp[k]=nums[right];
//           right++;
//           k++;
//         }
//        }
//        while(left<=mid){
//           temp[k]=nums[left];
//           k++;
//           left++;
//        }
//        while(right<=high){
//         temp[k]=nums[right];
//         k++;
//         right++;
//        }
//        for(int i=0;i<temp.length;i++){
//          nums[low+i]=temp[i];
//        }
//   }
//   public static void main (String args[]){
//     Solution sol=new Solution ();
//     int [] input={9,8,7,5};
//     int k[]=sol.arraySort(input);
//     for(int i=0;i<k.length;i++){
//       System.out.println(k[i]);
//     }
//   }
// }
