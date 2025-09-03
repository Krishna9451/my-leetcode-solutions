
//MERGE K SORTED LIST
import java.util.*;
 public class leetSol23{
 class ListNode{
  int val;
  ListNode next;
  ListNode(int val){
    this.val=val;
    this.next=null;
  }
}
  ListNode mergeKLists( ListNode lists[]){
    if(lists==null||lists.length==0){
      return null;
    }
    PriorityQueue<ListNode> minHeap=new PriorityQueue<>((a,b)->a.val-b.val);
    for(int i=0;i<lists.length;i++){
      if(lists[i]!=null){
       minHeap.add(lists[i]);
    }
    }
    ListNode dummy=new ListNode(-1);
    ListNode curr=dummy;
    while(!minHeap.isEmpty()){
      ListNode minNode=minHeap.poll();
      curr.next=minNode;
      curr=curr.next;
      if(minNode!=null){
        minHeap.add(minNode.next);
              }
    }
    return dummy.next;
      }
  public static void main (String args[]){
    leetSol23 sol=new leetSol23();
  }
}
    

