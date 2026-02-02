
package com.example.ClassesWrapper;

public class App {
  
    

    public static void main(String[] args) {
       //Um tipo primitvo não tem como transformar em objeto a menos que se use a classe wrapper
       
       
       Boolean bolWrapped = true;
        System.out.println(bolWrapped.getClass());
        
        Character chWrapped = 'a';
        System.out.println(chWrapped.getClass());
        
        Byte byteWrapped = 1;
        System.out.println(byteWrapped.getClass());
        
        Short shoWrapped = 'B';
        System.out.println(shoWrapped.getClass());
        
        int numero = Integer.parseInt("1");
        numero = numero = 1;
        System.out.println(numero);
    }
}
