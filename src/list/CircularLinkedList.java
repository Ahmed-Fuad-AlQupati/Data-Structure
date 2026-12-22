package list;

public class CircularLinkedList {

    private Node head = null;
    private Node tail = null;
    
    public void addFirst(String data){
        Node temp = new Node(data, head);
        
        if(head == null){
            head = tail = temp;             
        }
        else{
            head = temp;
        }
        tail.next = head;
    }

    public void addLast(String data){
        Node temp = new Node(data, head);
        
        if(tail == null){
            head = tail = temp;
        }
        else{
            tail.next = temp;
            tail = temp;
        }
        tail.next = head;
    }        
    
    public String removeFirst(){
        if(head == null)
            return null;
        
        Node temp = head;
        
        if(head == tail){
            head = tail = null;
        }
        else{
            head = head.next;         
            tail.next = head;
        }        
        
        temp.next = null;
        return temp.data;
    }
    
    public boolean addAfter(String data, String afterData){
        if(head == null)
            return false;
        
        Node temp = new Node(data);
        Node after = head;
        do{
            if(after.data.equalsIgnoreCase(afterData)){                                
                temp.next = after.next;
                after.next = temp;
                if(tail == after)
                    tail = temp;
                return true;
            }
            after = after.next;
        }
        while(after != head);
        return false;
    }
    
    public String removeLast(){
        if(tail == null)
            return null;
        
        Node temp = head;
        if(head == tail){
            head = tail = null;
        }
        else{
            while(temp.next != tail)
                temp = temp.next;            
            tail = temp;
            temp = temp.next;
            tail.next = head;
        }
        temp.next = null;
        return temp.data;
    }
    
    public String getData(){
        if(head == null)
            return null;
        
        Node temp = head;
        String s = "";
        do{
            s += temp.data + "  ";
            temp = temp.next;
        }while(temp != head);
        
        return s;
    }
    
    public String getDataWithDetails(){
        if(head == null)
            return null;
        
        Node temp = head;
        String s = "";
        do{
            s += temp.data + "  ";
            temp = temp.next;
        }while(temp != head);
        
        s += "\n\nhead.data = " + head.data + "    tail.data = " + tail.data;
        s += "\n\nhead = " + head + "\ntail.next = " + tail.next;
        return s;
    }
    
////////////////////
    private class Node{
        private String data;
        private Node next;

        public Node(String data, Node next) {
            this.data = data;
            this.next = next;
        }
        public Node(String data) {
            this.data = data;
            this.next = null;
        }
        
    }
////////////////////    

}
