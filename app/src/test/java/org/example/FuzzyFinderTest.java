package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

//tests
/*
note: this is separate from the 4 tests specifically stated in lab
webpage regarding 2 tests each fpr both linear & binary search
*/
class FuzzyFinderTest {

    private FuzzyListGenerator generator;
    private FuzzyFinder finder;
    private ArrayList<Fuzzy> sortedFuzzies;
    private ArrayList<Fuzzy> randomFuzzies;

    @BeforeEach
    void setUp() {
        generator = new FuzzyListGenerator();
        finder = new FuzzyFinder();
        sortedFuzzies = generator.sortedRainbowFuzzies();
        randomFuzzies = generator.randomizedRainbowFuzzies();
    }

    //Linear Search Tests
    @Test
    void linearSearch_sortedList_findsGold() {
        int index = finder.linearSearch(sortedFuzzies);

        assertNotEquals(-1, index, "Linear search should find the golden fuzzy");
        assertEquals("gold", sortedFuzzies.get(index).color,
                "The fuzzy at the returned index should be gold");
    }

    @Test
    void linearSearch_randomList_findsGold() {
        int index = finder.linearSearch(randomFuzzies);

        assertNotEquals(-1, index, "Linear search should find the golden fuzzy in a random list");
        assertEquals("gold", randomFuzzies.get(index).color,
                "The fuzzy at the returned index should be gold");
    }

    @Test
    void linearSearch_noGold_returnsNegativeOne() {
        ArrayList<Fuzzy> noGoldList = new ArrayList<>();
        noGoldList.add(new Fuzzy("red"));
        noGoldList.add(new Fuzzy("blue"));
        noGoldList.add(new Fuzzy("green"));

        int index = finder.linearSearch(noGoldList);

        assertEquals(-1, index, "Linear search should return -1 when no golden fuzzy exists");
    }

    @Test
    void linearSearch_emptyList_returnsNegativeOne() {
        int index = finder.linearSearch(new ArrayList<>());
        assertEquals(-1, index, "Linear search on an empty list should return -1");
    }

    //Binary Search Tests
    @Test
    void binarySearch_sortedList_findsGold() {
        int index = finder.binarySearch(sortedFuzzies);

        assertNotEquals(-1, index, "Binary search should find the golden fuzzy in a sorted list");
        assertEquals("gold", sortedFuzzies.get(index).color,
                "The fuzzy at the returned index should be gold");
    }

    @Test
    //binary search on RANDOM[IZED] list
    void binarySearch_randomList_resultIsUnreliable() {
        int index = finder.binarySearch(randomFuzzies);

        if (index != -1) {
            assertEquals("gold", randomFuzzies.get(index).color,
                    "If binary search returns a valid index on a random list, it must be gold");
        }
        System.out.println("Binary search on random list returned: " + index +
            (index == -1 ? " (expected: gold not found due to unsorted data)" : " (happened to find gold)"));
    }

    @Test
    void binarySearch_noGold_returnsNegativeOne() {
        //build a small sorted list with no gold
        ArrayList<Fuzzy> noGoldList = new ArrayList<>();
        noGoldList.add(new Fuzzy("blue"));
        noGoldList.add(new Fuzzy("green"));
        noGoldList.add(new Fuzzy("red"));

        int index = finder.binarySearch(noGoldList);

        assertEquals(-1, index, "Binary search should return -1 when no golden fuzzy exists");
    }

    @Test
    void binarySearch_emptyList_returnsNegativeOne() {
        int index = finder.binarySearch(new ArrayList<>());
        assertEquals(-1, index, "Binary search on an empty list should return -1");
    }

    //for consistency
    @Test
    void bothSearches_sortedList_returnGold() {
        int linearIndex = finder.linearSearch(sortedFuzzies);
        int binaryIndex = finder.binarySearch(sortedFuzzies);

        //BOTH must actually find gold (not -1)
        assertNotEquals(-1, linearIndex);
        assertNotEquals(-1, binaryIndex);

        //BOTH positions must hold a gold fuzzy
        assertEquals("gold", sortedFuzzies.get(linearIndex).color);
        assertEquals("gold", sortedFuzzies.get(binaryIndex).color);
    }
}
