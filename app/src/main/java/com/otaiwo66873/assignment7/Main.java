package com.otaiwo66873.assignment7;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Test Function 1
        int[] arr1 = {1,4,6,2,7,9};
        System.out.println("Second greatest: " + secondGreatest(arr1));

        // Test Function 2
        String text = "Hello my name is Mike";
        System.out.println("Reversed: " + reverseString(text));

        // Test Function 3
        int[] arr2 = {0,4,15,0,7,0,1,6,0,0};
        System.out.println(Arrays.toString(moveZeros(arr2)));
    }

    // Function #1
    public static int secondGreatest(int[] arr) {
        int largest = arr[0];
        int secondLargest = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < largest && arr[i] > secondLargest){
                secondLargest = arr[i];
            }
        }

        if(arr.length == 2){
            return Math.min(arr[0], arr[1]);
        }

        return secondLargest;
    }

    // Function #2
    public static String reverseString(String input){
        String[] characters = input.split("");
        String reversed = "";

        for(int i = characters.length - 1; i >= 0; i--){
            reversed += characters[i];
        }

        return reversed;
    }

    // Function #3
    public static int[] moveZeros(int[] arr){
        int position = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0){
                arr[position] = arr[i];
                position++;
            }
        }

        while(position < arr.length){
            arr[position] = 0;
            position++;
        }

        return arr;
    }
}