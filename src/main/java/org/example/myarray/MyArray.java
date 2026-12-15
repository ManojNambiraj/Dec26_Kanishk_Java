package org.example.myarray;

import java.util.Arrays;

public class MyArray {
    static void main(String[] args) {
//    Array Declaration Types:
//        int[] marks = {85, 90, 75, 95, 80};
       //  index -->   0    1   2   3.......

//        int[] marks = new int[10];
//
//        marks[0] = 85;
//        marks[1] = 90;
//        marks[2] = 75;
//        marks[3] = 95;
//        marks[4] = 80;

//        int[] marks = new int[]{85, 90, 75, 95, 80};

//        for(int i = 0; i < marks.length; i++){
//            System.out.println(marks[i]);
//        }

//  Enhanced For Loop
//        for(int value : marks){
//            System.out.println(value);
//        }

        int[] marks = new int[]{85, 90, 75, 95, 80};

//        int[] copyMarks = Arrays.copyOf(marks, marks.length);
//        int[] copyMarks = Arrays.copyOfRange(marks, 1, 3);

        System.out.println(Arrays.toString(marks));
//        System.out.println(Arrays.toString(copyMarks));
//        System.out.println(Arrays.stream(marks).sum());

//        Arrays.sort(marks);
//
//        for (int i = marks.length - 1; i >= 0; i--){
//            System.out.print(marks[i] + " ");
//        }
    }
}
