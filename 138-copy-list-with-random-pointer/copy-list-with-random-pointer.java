
class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) return null;

        Node h = new Node(0);
        Node temp2 = h;
        Node temp1 = head;

        // 1. Creating a deep copy
        while (temp1 != null) {
            Node t = new Node(temp1.val);
            temp2.next = t;
            temp2 = t;
            temp1 = temp1.next;
        }

        h = h.next;

        // 2. Alternate connections
        Node temp = new Node(-1);
        temp1 = head;
        temp2 = h;

        while (temp1 != null && temp2 != null) {

            temp.next = temp1;
            temp = temp.next;
            temp1 = temp1.next;

            temp.next = temp2;
            temp = temp.next;
            temp2 = temp2.next;
        }

        // 3. Assign random pointers
        temp1 = head;
        temp2 = h;

        while (temp1 != null && temp2 != null) {

            if (temp1.random == null){
                temp2.random = null;
            }
            else{
                temp2.random = temp1.random.next;
            }

            temp1 = temp1.next.next;
            if(temp2.next==null){
                break;
            }
            temp2 = temp2.next.next;
        }

        // 4. Separating the lists
        temp1 = head;
        temp2 = h;

        while (temp1 != null && temp2 != null) {

            temp1.next = temp2.next;
            temp1 = temp1.next;

            if (temp1 == null) {
                temp2.next = null;
                break;
            }

            temp2.next = temp1.next;
            temp2 = temp2.next;
        }

        return h;
    }
}
