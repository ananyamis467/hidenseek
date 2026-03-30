package org.example;

import java.util.ArrayList;

public class FuzzyFinder {

    //linear search
    public int linearSearch(ArrayList<Fuzzy> fuzzies) {
        for (int i = 0; i < fuzzies.size(); i++) {
            if (fuzzies.get(i).color.equals("gold")) {
                return i;
            }
        }
        return -1; //if not found
    }

    //binary search; list has to be sorted before search
    public int binarySearch(ArrayList<Fuzzy> fuzzies) {
        int low = 0;
        int high = fuzzies.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            String midColor = fuzzies.get(mid).color;
            int comparison = midColor.compareTo("gold");

            if (comparison == 0) {
                // Found the golden fuzzy!
                return mid;
            } else if (comparison < 0) {
                // midColor comes before "gold" alphabetically → search right half
                low = mid + 1;
            } else {
                // midColor comes after "gold" alphabetically → search left half
                high = mid - 1;
            }
        }

        return -1; //if not found
    }
}
