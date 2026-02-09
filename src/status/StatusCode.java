/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package status;

/**
 * Enum for status codes - provides type safety and loose coupling.
 * @author kallusa@sheridancollege.ca
 */
public enum StatusCode 
{
    ZERO("REJECTED"),
    ONE("PENDING"),
    TWO("PROCESSING"),
    THREE("APPROVED");
    
    private String statusDetail;
    
    StatusCode(String statusDetail)
    {
        this.statusDetail = statusDetail;
    }
    
    public String getStatusDetail()
    {
        return statusDetail;
    }
}