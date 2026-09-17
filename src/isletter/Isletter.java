/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package isletter;

/**
 *
 * @author Contributor
 */
public class Isletter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        char a = 'A';
        char b = ' ';
        
        System.out.println(Character.isLetter(a));
        System.out.println(Character.isLetter(b));
        System.out.println(Character.isLetter('9'));
     Character.toString(a);
        String x= a + "9=10=21";
        System.out.println(x);
        
        System.out.println(Character.isWhitespace(b));
           System.out.println(Character.isWhitespace(a));
        
        
    }
    
}
