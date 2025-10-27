import java.util.Arrays;

/**
 * The ArrayMethods class provides several utility methods to operate
 * on an integer array. It includes methods for counting, summing,
 * finding averages, maximums, and creating copies or reversals of arrays.
 * 
 * @author Your Name
 * @version 1.0
 * @since 10/26/2025
 */
public class ArrayMethods {

    // Declare variables initialized with preset values
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Returns the number of values in the array.
     * Uses an enhanced for loop to count elements.
     * 
     * @return the number of elements in the array
     */
    public int count() {
        int count = 0;
        for (int value : myArray) {
            count++;
        }
        return count;
    }

    /**
     * Returns the sum of all values in the array.
     * 
     * @return the sum of the array elements
     */
    public int sum() {
        int total = 0;
        for (int value : myArray) {
            total += value;
        }
        return total;
    }

    /**
     * Calculates and returns the average of the array elements.
     * 
     * @return the average as a double
     */
    public double average() {
        return (double) sum() / count();
    }

    /**
     * Finds and returns the maximum value in the array.
     * 
     * @return the largest integer in the array
     */
    public int findMax() {
        int max = myArray[0];
        for (int value : myArray) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    /**
     * Finds and returns the index of the maximum value in the array.
     * 
     * @return the index of the largest value
     */
    public int findIndexOfMax() {
        int max = myArray[0];
        int index = 0;
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
                index = i;
            }
        }
        return index;
    }

    /**
     * Prints an integer array in a formatted way.
     * 
     * @param inArray the integer array to print
     */
    public void print(int[] inArray) {
        System.out.print("{");
        int i;
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }
    
    //PART 2 METHODS 
    /**
     * Finds the last occurrence of a key value in the array.
     * 
     * @param key the integer value to find
     * @return the last index of key, or -1 if not found
     */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == key) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Finds all occurrences of a key in the array and returns an array of indices.
     * 
     * @param key the value to search for
     * @return an array of indices where the key occurs
     */
    public int[] findAll(int key) {
        int count = 0;
        for (int value : myArray) {
            if (value == key)
                count++;
        }

        int[] indices = new int[count];
        int pos = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                indices[pos++] = i;
            }
        }
        return indices;
    }

    /**
     * Returns the internal array reference.
     * 
     * @return the array myArray
     */
    public int[] getArray() {
        return myArray;
    }

    /**
     * Returns a copy of the array using Arrays.copyOf().
     * 
     * @return a new array that is a copy of myArray
     */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * Returns a reversed version of the input array.
     * 
     * @param inArray the array to reverse
     * @return a new array with elements in reverse order
     */
    public int[] reverseArray(int[] inArray) {
        int[] reversed = new int[inArray.length];
        for (int i = 0; i < inArray.length; i++) {
            reversed[i] = inArray[inArray.length - 1 - i];
        }
        return reversed;
    }
}