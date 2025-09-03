//Remove Elements From LinkedList
public class leetSol203{
  class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
      this.val=val;
      this.next=null;
    }
  }
  ListNode delEl(ListNode head,int val){
    ListNode dummy=new ListNode(-1);
    dummy.next=head;
    ListNode curr=dummy;
    while(curr.next!=null){
      if(curr.next.val==val){
        curr.next=curr.next.next;
      }
      else{
        curr=curr.next;
      }
    }
    return dummy.next;
  }
  void printList(ListNode head){
    ListNode curr =head;
      if(head==null){
        System.out.println("List iS empty");
      }
      while(curr.next!=null){
        System.out.print(curr.val+"-> ");
        curr=curr.next;
      }
  }
  public static void main(String args[]){
    leetSol203 sol=new leetSol203();
    ListNode head=sol.new ListNode (1);
    head.next=sol.new ListNode(2);
    head.next.next=sol.new ListNode(3);
    head.next.next.next=sol.new ListNode(4);
    head.next.next.next.next=sol.new ListNode(5);
    sol.printList(head);
    sol.delEl(head,3);
    System.out.println();
    sol.printList(head);
  }
} 

