/**
 * Java program to create Stream, add elements to it and print them.
 */

package com.mystreams;

import java.util.Arrays;
import java.util.stream.Stream;

/**
 * Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an array.
        double[] arrayOfDoubles = {2.1, 3.4, 6.7, 8.2, 1.9, 9.0, 10.2, 11};

        // Creating a stream of all array.
        Stream<Double> newStream = Arrays.stream(arrayOfDoubles).boxed();

        // Printing a newStream to console.
        System.out.println("New stream:");
        newStream.forEach(System.out::println);

        // Creating a stream of a part of array.
        Stream<Double> newPartStream = Arrays.stream(arrayOfDoubles, 3, 6)
                .boxed(); // The 6th excluded.

        // Printing a newPartStream to console.
        System.out.println("New stream:");
        newPartStream.forEach(System.out::println);

    }
}