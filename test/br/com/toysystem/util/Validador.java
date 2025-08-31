
package br.com.toysystem.util;


public class Validador {
    
     public static boolean cpfValido(String cpf) {
        return cpf != null && cpf.matches("\\d{11}");
    
     }
}
