/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ice_4_showcollege;

/**
 *
 * @author lab_services_student
 */
public class ICE_4_showCollege {
    
    public static void showCollege(){
        System.out.println("Emeris Ruimsig");

}
    public static void calculateSum(int num1, int num2){
        System.out.println("Answer = "+(num1 + num2));
    
}
    public static int multiplyNumbers(int a, int b){
        return a*b;
    
}

    public static void main(String[] args) {
        
        showCollege();
        
        calculateSum(7,4);
        
        int results = multiplyNumbers(5,9);
        System.out.println("Answer : " + results);
        
    }
}
