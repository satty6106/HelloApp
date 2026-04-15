package org.example;

public class HelloApp3 {
    public static void main(String[] args) {
        String var1 = args[0];
        System.out.println("Hello, " + var1 + "!");
        String name="World";
        if (args.length >0){
            name=args[0];
        }
        System.out.println("Hello, "+name+"!");
    }
}

