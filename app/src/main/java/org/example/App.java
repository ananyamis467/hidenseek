package org.example;

import java.util.ArrayList;

//driver
public class App {

    public static void main(String args[]) {
        FuzzyListGenerator generator = new FuzzyListGenerator();
        FuzzyFinder finder = new FuzzyFinder();
 
        ArrayList<Fuzzy> sortedFuzzies = generator.sortedRainbowFuzzies();
        ArrayList<Fuzzy> randomFuzzies = generator.randomizedRainbowFuzzies();
 
        int testOne   = finder.linearSearch(sortedFuzzies);
        int testTwo   = finder.binarySearch(sortedFuzzies);
        int testThree = finder.linearSearch(randomFuzzies);
        int testFour  = finder.binarySearch(randomFuzzies);
 
        //print results; this is since the algorithms in FuzzyFinder don't
        //have print-specific commands
        System.out.println("Fuzzy Finder Results: ");
        System.out.println("List size: " + sortedFuzzies.size() + " fuzzies\n");
 
        System.out.println("Test 1 - Linear Search on SORTED list:");
        System.out.println("Gold fuzzy found at index: " + testOne + "\n");
 
        System.out.println("Test 2 - Binary Search on SORTED list:");
        System.out.println("Gold fuzzy found at index: " + testTwo + "\n");
 
        System.out.println("Test 3 - Linear Search on RANDOM list:");
        System.out.println("Gold fuzzy found at index: " + testThree + "\n");
 
        System.out.println("Test 4 - Binary Search on RANDOM list (⚠ unreliable on unsorted data):");
        System.out.println("Gold fuzzy found at index: " + testFour
                + (testFour == -1 ? "  → Not found (expected — list is unsorted)" : "  → Coincidental hit") + "\n");
    }
}
