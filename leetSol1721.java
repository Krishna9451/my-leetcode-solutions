
    
// * Definition for singly-linked list.

class leetSol1721 {
  public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
 
 
    public ListNode swapNodes(ListNode head, int k) {
    int length=0;
    ListNode temp=head;
    while(temp!=null){
        length++;
        temp=temp.next;
    }
    
    
    int n=length;
    if(n<k){
        return null;
    }
    //fromStart
    ListNode first=head;
    for(int i=1;i<k;i++){
        first=first.next;
    }
    //from last
    ListNode last=head;
    for(int i=0;i<n-k;i++){
        last=last.next;
    }
    int tempval=first.val;
    first.val=last.val;
    last.val=tempval;
    return head;

}
}
//Swapping Nodes in linked List
// public class Solution{
//   class ListNode{
//     int val;
//     ListNode next;
//     ListNode(int val){
//       this.val=val;
//       this.next=null;
//     }
    //   }
//   ListNode swap(ListNode head,int k){
//   ListNode temp=head;
//   int length=0;
//   while(temp!=null){
//     length++;
//     temp=temp.next;
//   }
//   int n=length;
//   if(n<k){
//     return head;
//   }
//   //from start
//   ListNode first=head;
//   for(int i=0;i<k-1;i++){
//     first=first.next;
//   }
//   //From last
//   ListNode last=head;
//   for(int i=0;i<=length-k-1;i++){
//     last=last.next;
//   }
//   int tempp=first.val;
//   first.val=last.val;
//   last.val=tempp;
//   return head;
// }
// public static void main (String args[]){
//   Solution sol=new Solution ();
  // }
// }



