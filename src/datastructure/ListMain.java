package datastructure;
import javax.swing.JOptionPane;
import list.*;
public class ListMain {

    public static void main(String[] args) {
        
        String ch;
        boolean chRun = true;
        
        
        while(chRun){
        
            String o;
            boolean run = true;        
            String value;
            
            ch = JOptionPane.showInputDialog("""
                                             [1] Using Simple Linked List.
                                             [2] Using Circular Linked List.
                                             [3] Using Double Linked List.
                                             [E] Exit.""");
            switch (ch) {
                case "1":                    
                    LinkedList list = new LinkedList();                            
                    while(run){
                        o = JOptionPane.showInputDialog( """
                                                            [1] Add Data in Front.
                                                            [2] Add Data in Last.
                                                            [3] Add Data After Data.
                                                            [4] Remove Data from Front.
                                                            [5] Remove Data from Last.                                                
                                                            [P] Print All Data.
                                                            [E] Exit""");
                        switch (o) {
                            case "1":
                                list.addFirst( JOptionPane.showInputDialog("Enter Data to Add First:") );
                                break;

                            case "2":
                                list.addLast( JOptionPane.showInputDialog("Enter Data to Add Last:") );
                                break;

                            case "3":
                                list.addAfter( JOptionPane.showInputDialog("Enter Data to Add :") ,  JOptionPane.showInputDialog(list.getData() + "\nChoose Data to Add After:") );                    
                                break;

                            case "4":
                                value = list.removeFirst();
                                if(value != null)
                                    JOptionPane.showMessageDialog(null, value + " Has been Removed.");
                                else
                                    JOptionPane.showMessageDialog(null, "No Data to Remove.");                        
                                break;

                            case "5":
                                value = list.removeLast();
                                if(value != null)
                                    JOptionPane.showMessageDialog(null, value + " Has been Removed.");
                                else
                                    JOptionPane.showMessageDialog(null, "No Data to Remove.");                        
                                break;

                            case "6":
                                JOptionPane.showMessageDialog(null, "Not Developed Yet.");
                                break;

                            case "P","p":
                                JOptionPane.showMessageDialog(null, list.getData());
                                break;

                            case "e","E":
                                run = false;
                                break;

                            default:
                                JOptionPane.showMessageDialog(null, "Not A Choice");
                        }
                    }
                    break;                
                    
                case "2":
                    CircularLinkedList circularList = new CircularLinkedList();
                    while(run){
                        o = JOptionPane.showInputDialog( """
                                                            [1] Add Data in Front.
                                                            [2] Add Data in Last.
                                                            [3] Add Data After Data.
                                                            [4] Remove Data from Front.
                                                            [5] Remove Data from Last.                                                
                                                            [P] Print All Data.
                                                            [E] Exit""");
                        switch (o) {
                            case "1":
                                circularList.addFirst(JOptionPane.showInputDialog("Enter Data to Add First:"));
                                break;
                            case "2":
                                circularList.addLast(JOptionPane.showInputDialog("Enter Data to Add Last:"));
                                break;
                            case "3":
                                if (circularList.addAfter( JOptionPane.showInputDialog("Enter Data to Add :") ,  JOptionPane.showInputDialog(circularList.getData() + "\nChoose Data to Add After:") ))
                                    JOptionPane.showMessageDialog(null, "Data Added Successfully");
                                else
                                    JOptionPane.showMessageDialog(null, "Data Not Added");
                                break;
                            case "4":
                                value = circularList.removeFirst();
                                value = (value == null)?"No Data to Remove":value + " Removed";
                                JOptionPane.showMessageDialog(null, value);
                                break;
                            case "5":
                                value = circularList.removeLast();
                                value = (value == null)?"No Data to Remove":value + " Removed";
                                JOptionPane.showMessageDialog(null, value);
                                break;
                           
                            case "p","P":
                                value = circularList.getDataWithDetails();
                                value = (value == null )? "No Data to Print.":"Data:\n" + value;
                                JOptionPane.showMessageDialog(null, value);
                                break;
                            case "e","E":
                                run = false;
                                break;
                            
                            default:
                                JOptionPane.showMessageDialog(null, "Not A Choice");
                        }
                    }
                    
                    break;
                
                    
                case "3":
                    JOptionPane.showMessageDialog(null, "Not Developed Yet..");
                    break;
                    
                case "e","E":
                    chRun = false;
                    break;
            
            }
        }
        
    }
    
}
