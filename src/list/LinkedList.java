package list;

public class LinkedList {
    
    private Node head;
    private Node tail;

    public LinkedList() {
        head = null;
        tail = null;
    }
    
    public void addFirst(String data){
        Node temp = new Node(data, head);        
        head = temp;
        if(tail == null)
            tail = temp;
    }
    
    public void addLast(String data){
        Node temp = new Node(data);        
        if(tail == null){
            tail = temp;
            head = temp;
        }
        else{
            tail.next = temp;
            tail = temp;
        }
    }
    
    public void addAfter(String data, String afterData){
        Node temp = new Node(data);
        Node after = head;
        while(after != null){
            if(after.data.equalsIgnoreCase(afterData)){                
                temp.next = after.next;
                
                after.next = temp;
                if(tail == after)
                    tail = temp;
                after.next = temp;                
                break;
            }
            after = after.next;
        }
    }
    
    public String removeFirst(){
        if(head == null)
            return null;
        else if(head == tail){
            String data = head.data;
            head = null;
            tail = null;
            return data;            
        }
        else{            
            Node temp = head;
            String data = head.data;            
            head = head.next;
            temp.next = null;
            return data;
        }
    }
    
    public String removeLast(){
        if(head == null)
            return null;
        else if(head == tail){
            String value = head.data;
            head = null;
            tail = null;
            return value;
        }
        else{
            Node temp = head;            
            while(temp.next != tail){                
                temp = temp.next;
            }            
            String data = tail.data;
            tail = temp;            
            tail.next = null;             
            return data;
        }
    }
        
    
    public String getData(){
        String s = "";
        Node temp = head;
        while(temp != null){
            s += temp.data + "  ";
            temp = temp.next;
        }
        return s;            
    }
    
    ///////////////////////
    private class Node{
        private String data;
        private Node next;

        public Node(String data, Node next) {
            this.data = data;
            this.next = next;
        }
        Node(String data) {
            this.data = data;
            this.next = null;
        }        
    }
    ///////////////////////
    
}
