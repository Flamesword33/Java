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
        String current_hex;
        Boolean isDone = false;
        while(isDone == false){
            
            current_hex = read_input(counter);
            counter = counter + 3;
            //read 2 hex
            //if instruction needs, get 4 Hex
            //output instruction
            
            //end condition
            if(counter == Pep_File.length()){
                isDone = true;
            }
        }
    }
    
    public static String read_input(int cursor){
        char current_char = Pep_File.charAt(cursor);
        char second_char = Pep_File.charAt(cursor +1);
        String hex = new StringBuilder().append(current_char).append(second_char).toString();
        return hex;
    }//read_input
    
    public static String interpet_hex(String hex){
        String code = "";
        //switch here to read 00 to FF
        return code;
    }//interpret_hex
}
