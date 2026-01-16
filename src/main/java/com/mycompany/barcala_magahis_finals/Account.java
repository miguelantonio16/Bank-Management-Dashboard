/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.barcala_magahis_finals;

import javax.swing.JOptionPane;

/**
 *
 * @author student
 */
public class Account {
    static int minBal = 5000;
    int aNum;
    double aBal;
    String aN;
    
    public Account(){
        aBal = minBal;
        aN = "";
        aNum = 0;
    }

    public Account(int aNumber, String aName, double aBalance){
        if (aBalance < minBal){
            
            return ("Minimum balance of 5000 is required.");
           
            
        }
        else{
            aBal = aBalance;
            aN = aName;
            aNum = aNumber;
        }
       return "Invalid Input";
    }
    public void setAccountNumber (int num){
        aNum = num;
    }
    public int getAccountNumber(){
        return aNum;
    }
    public void setAccountName (String acc){
        aN = acc;
    }
    public String getAccountName(){
        return aN;
    } 
    public void setAccountBalance (double num){
        aBal = num;
    }
    public double getAccountBalance(){
        return aBal;
    } 
    public void printAccountInformation(int num, String acc, double num1){
        aNum = num;
        aN = acc;
        aBal = num1;
    }
    public double deposit(double dep, double bal){
        return bal + dep;
        
        
        
    }
    public double withdraw(double dep, double bal){
        return bal - dep;
        
        
}
}
