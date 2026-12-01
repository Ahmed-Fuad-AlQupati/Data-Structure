package datastructure;
import javax.swing.JOptionPane;
import list.*;
public class ListMain {

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        String o;
        boolean run = true;
        String value;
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
    }
    
}
