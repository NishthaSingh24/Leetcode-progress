class MyLinkedList {

    class Node{
        int val;
        Node next;

        Node(int val){
            this.val = val;
            this.next = null;
        }
    }
        Node head;
        int length;


    public MyLinkedList() {
        head = null;
        length = 0;
    }
    
    public int get(int index) {
        if(index < 0 || index >= length){
            return -1;
        }

        Node curr = head;

        for(int i = 0; i < index; i++){
            curr = curr.next;
        }

        return curr.val;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
        length++;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        Node curr = head;

        if(head == null){
            head = newNode;
            length++;
            return;
        }

        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = newNode;
        length++;
    }
    
    public void addAtIndex(int index, int val) {
        Node newNode = new Node(val);
        Node curr = head;

        if (index < 0 || index > length) {
            return;
        }

        if(index == 0){
            addAtHead(val);
            return;
        }

        if(index == length){
            addAtTail(val);
            return;
        }
        for (int i = 0; i < index - 1; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        length ++;
    }
    
    public void deleteAtIndex(int index) {

        if (index < 0 || index >= length) {
            return;
        }

        if (index == 0) {
            head = head.next;
            length--;
            return;
        }

        Node curr = head;

        for (int i = 0; i < index - 1; i++) {
            curr = curr.next;
        }

        curr.next = curr.next.next;
        length--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */