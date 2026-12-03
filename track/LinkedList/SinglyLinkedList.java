// To overcome the arrays limitations like size  we will go for the arraylist --> dinamic size predefined methods
// frequent operatins are serching and sorting is easy through the indexbased in arraylist, but insertion and deletion is not efficient 


// To overcome the limitations of arraylist we will go for the linked list
// efficient in insertion and deletion operations.
// LinkedList is a linear data structure which is use to store the data.
// node is a object
// LinkedList is a collection of nodes.
// node has two parts: data part and next node address(reference for the next node)
// head pointing the first node
// last node holds the null


class LinkNode{
    int val;
    LinkNode next ;
    public LinkNode(int val){
        this.val = val;
        next = null;
    }
}
public class SinglyLinkedList {
    public static void main(String[] args){
        // Creating Nodes

        LinkNode first = new LinkNode(10);
        LinkNode second = new LinkNode(20);
        LinkNode third = new LinkNode(30);

        // Linking nodes
        first.next = second;
        second.next = third;
        
        // head node pointing
        LinkNode head = first;

        // current node pointing
        LinkNode current = head;

        // fetch the values
        while(current != null){
            System.out.print(current.val+" --> ");
            current = current.next;
        }
        System.out.println("null");

        // Inserting 25 => 20-30
        ListNode newNode = new ListNode(25);
        second.next = newNode;
        newNode.next = third;
        System.out.println();
        System.out.println("After Inserting 25: ");
        ListNode.printNode(head);

        // Removeing 25 
        second.next = third;
        newNode.next = null;
        System.out.println();
        System.out.println("After Deleting 25: ");
        ListNode.printNode(head);
    }
    
}
