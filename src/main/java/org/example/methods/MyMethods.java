package org.example.methods;

public class MyMethods {
    int multipleByTwo(int a){
        int b = 5;
        return a * b;
    }

    static void main(String[] args) {
        MyMethods my =  new  MyMethods();

        int result = my.multipleByTwo(100);

        System.out.println(result);
    }
}
