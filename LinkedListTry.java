class Node{
    Node next;
    int data;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
class LinkedList{
    Node head;
    void addFirst(int data){
        if(head==null){
            Node newNode = new Node(data);
            head = newNode;
        }else{
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }
    print();
    }
    void addLast(int data){
        if(head==null){
            Node newNode = new Node(data);
            head = newNode;
        }else{
            Node temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            Node newNode = new Node(data);
            temp.next = newNode;
        }
        print();
    }
    void addAt(int index, int data){
        Node temp = head;
        for(int i=0; i<index; i++){
            temp = temp.next;
        }
        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;
        print();
    }
    void removeFirst(){
        head = head.next;
        print();
    }
    void removeLast(){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = temp.next.next;
    }
    void remove(int key){
        Node temp = head;
        while(temp.next!=null && temp.next.data !=key){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        print();
    }
    void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    void reverse() {
        Node prev = null;
        Node curr = head;
        Node next = null;

        while (curr != null) {
            next = curr.next;   // 1. Save the rest of the list before breaking the link
            curr.next = prev;   // 2. Reverse the current node's pointer to point backward
            prev = curr;        // 3. Move prev one step forward
            curr = next;        // 4. Move curr one step forward
        }

        head = prev;            // 5. prev ends up at the old tail, which is the new head
        print();
    }
}
public class LinkedListTry{
    public static void main(String [] args){
        LinkedList l = new LinkedList();
        l.addLast(10);
        l.addFirst(11);
        l.addLast(20);
        l.addFirst(5);
        l.addAt(2,26);
        l.addAt(1,4);
        l.addAt(3,56);
        l.remove(56);
        l.reverse();
    }
}