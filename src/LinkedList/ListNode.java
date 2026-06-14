package LinkedList;

public class ListNode {
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
    }
    public static void main(String[] args) {
        ListNode first = new ListNode(4);
        ListNode second = new ListNode(1);
        ListNode third = new ListNode(9);
        ListNode fourth = new ListNode(2);
        first.next = second;
        second.next = third;
        third.next = fourth;
        // head of the list
        ListNode head = first;
        // Insert 0 at beginning
        ListNode node = new ListNode(0);
        node.next = head;
        head = node;
        // Print list
        ListNode current = head;
        while(current != null){
            System.out.println(current.val);
            current = current.next;
        }
        ListNode current1 = first;
        int sum = 0;
        while(current1 != null){
            sum+=current1.val;
            current1 = current1.next;
        }
        ListNode node1 = new ListNode(4);
        ListNode current2 = head;

        while(current2.next != null){
            current2 = current2.next;
        }

        current2.next = node;
        int count=0;
        while(current != null){
            count++;
            current = current.next;
        }
        System.out.println(findMax(first));
        System.out.println(sum+""+count);
        System.out.println(search(first,9));
        System.out.println(search(first,5));

    }
    static boolean search(ListNode head, int target){
        ListNode current = head;
        int max=head.val;
        while(current != null){
            if(current.val==target){
                return true;
            }
            current = current.next;
        }
        return false;
    }
    static int findMax(ListNode head){
        int max=head.val;
        ListNode current = head;
        while(current != null){
            if(current.val>max){
                max=current.val;
            }
            current = current.next;
        }
        return max;
    }

}
