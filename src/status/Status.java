/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package status;

/** This class uses Enum to print the 
 * status of User-Rejected,Pending,Processing and Approved.
 * Uses type-safe enum instead of String input.
 * @author srinivsi 
 * @author kallusa@sheridancollege.ca
 */
public class Status {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
    StausUser t= new StausUser();
    t.printAllStatuses(); 
    }
    
}