
package palindromo;

import java.util.Scanner;


public class Palindromo {

 
    public static void main(String[] args) {
        Scanner leer =new Scanner(System.in);
        System.out.println("Ingrese una cadena:");
        String cadena= leer.nextLine();
        if(esPalindromo(cadena)){
            System.out.println("=================================");
            System.out.println("Es palíndromo");
            System.out.println("=================================");
        }else{
            System.out.println("=================================");
            System.out.println("NO es palíndromo");
            System.out.println("=================================");
        }
    }
    
    static boolean esPalindromo(String cadena){
        cadena= cadena.replace(" ", "");
        cadena=cadena.toLowerCase();
        
        StringBuilder cadenaInvertida= new StringBuilder();
        
        for(int i = cadena.length()-1; i>=0;i--){
            cadenaInvertida.append(cadena.charAt(i));
        }
        return cadena.equals(cadenaInvertida.toString());
    }
    
}
