//SWAp Nodes in pairs(VALUE-EXCHANGE)
class leetSol24 {
  class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
      this.val=val;
      this.next=null;
    }
  }
  public ListNode swapPairs(ListNode head) {
    ListNode temp=head;
        ListNode curr=head;
    while(curr!=null&&curr.next!=null){
      int tempp=curr.val;
      curr.val=curr.next.val;
      curr.next.val=tempp;
      curr=curr.next.next;
          }
    return head;
  }
  public static void main (String args[]){
    leetSol24 sol=new leetSol24 ();
  }
}

//NODES SWAP
// public class Solution{
//   class ListNode{
//     int val;
//     ListNode next;
//     ListNode(int val){
//       this.val=val;
//       this.next=null;
//     }
    //   }
//  ListNode swap(ListNode head){
//   ListNode dummy=new ListNode(-1);
//   dummy.next=head;
//   ListNode prev=dummy;
  //   while(prev!=null&&prev.next!=null){
//     ListNode first=head.next;
//   ListNode second=head.next.next;
//    first.next=second.next;
//    second.next=first;
//    prev.next=second;
//    prev=first;
//   }
//   return dummy.next;
  //   }
// }

    

