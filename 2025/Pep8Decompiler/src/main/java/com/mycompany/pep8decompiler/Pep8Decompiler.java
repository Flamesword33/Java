/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pep8decompiler;

/**
 * Pep8Decompiler.java
 * @date November 11, 2025
 * @author Nathan Pelletier
 * 
 * Program takes a string of hex from pep8 and converts it to readable assembly
 * Current version will stick to:
 *   inline string input
 *   print output
 */
public class Pep8Decompiler {
    static String Pep_File = "";

    public static void main(String[] args) {
        int counter = 0;
        Boolean isDone = false;
        while(isDone == false){
            //get 2 Hex
            //read 2 hex
            //if instruction needs, get 4 Hex
            //output instruction
            
            //end condition
            if(counter == Pep_File.length()){
                isDone = true;
            }
        }
    }
    
    public static char read_input(int cursor){
        return Pep_File.charAt(cursor);
    }//read_input
    
    public static String interpet_hex(String hex){
        String code = "";
        //switch here to read 00 to FF
        return code;
    }//interpret_hex
}
