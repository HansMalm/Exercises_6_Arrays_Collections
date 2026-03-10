package Lexicon.Hans;

import java.util.Arrays;

public class Main {
    static void main() {
        //Exercise 1: Store int elements in an array and print it out.
        int[] intArray = new int[] {11, 23, 39};
        System.out.println(Arrays.toString(intArray));

        //Exercise 2: Create a method named "indexOf" that return the specified index of an array.
        /*
        Code for the method here. See actualized code below main method.
        public static int indexOf() {

        }
         */
        int[] indexOfArray = new int[] {2,3,5,6,7};
        System.out.println(indexOf(indexOfArray, 5));
    }

    //Exercise 2: indexOf Method.
    public static int indexOf(int[] arrayOf, int index) {
        int returnValue = 0;
        for (int number : arrayOf){
            if (number == index) {
                returnValue = arrayOf[number];
            }
            else {
                returnValue = -1;
            }
        }
        return returnValue;
    }
}
