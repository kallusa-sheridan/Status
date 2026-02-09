/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package status;

/**
 * MidTerm-Exam
 * @author srinivsi
 * @author kallusa@sheridancollege.ca
 */
public class StausUser 
{
   public void statusDetail(StatusCode code)
{
    System.out.println(code.getStatusDetail());
}

   public void printAllStatuses()
{
    for(StatusCode code : StatusCode.values())
    {
        System.out.println(code + ": " + code.getStatusDetail());
    }
}
 
}