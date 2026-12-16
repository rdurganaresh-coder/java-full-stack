package gfg.arrays.gfg_0003_a_product_array_puzzle.java;

// Problem: A Product Array Puzzle
// Source: https://www.geeksforgeeks.org/a-product-array-puzzle/

import java.util.*;
import java.util.Arrays;

/**
 * Given an array arr[] of n integers, construct a product array res[] (of the same size) such that
 * res[i] is equal to the product of all the elements of arr[] except arr[i].
 * Example:
 * Input: arr = [10, 3, 5, 6, 2]Output: [180, 600, 360, 300, 900]Explanation: For i=0, res[i] = 3 * 5 *
 * 6 * 2 is 180.For i = 1, res[i] = 10 * 5 * 6 * 2 is 600.For i = 2, res[i] = 10 * 3 * 6 * 2 is 360.For
 * i = 3, res[i] = 10 * 3 * 5 * 2 is 300.For i = 4, res[i] = 10 * 3 * 5 * 6 is 900.
 * Input: arr = [12, 0]Output: [0, 12]Explanation: For i = 0, res[i] = 0.For i = 1, res[i] = 12.
 * Table of Content
 * [Naive Approach] Using Nested Loops - O(n^2) Time and O(1) Space
 * [Better approach] Using Prefix and Suffix Array - O(n) Time and O(n) Space
 * [Efficient Approach] Using Product Array - O(n) Time and O(1) Space
 */
public class Solution0003_AProductArrayPuzzle_Approach3 {
 
    static int[] productExceptSelf(int[] arr) {
        int zeros = 0, idx = -1, prod = 1;
        int n = arr.length;

        // Count zeros and track the index of the zero
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                zeros++;
                idx = i;
            } else {
                prod *= arr[i];
            }
        }

        int[] res = new int[n];
        Arrays.fill(res, 0);

        // If no zeros, calculate the product for all elements
        if (zeros == 0) {
            for (int i = 0; i < n; i++) 
                res[i] = prod / arr[i];
        }
        // If one zero, set product only at the zero's index
        else if (zeros == 1)
            res[idx] = prod;

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {10, 3, 5, 6, 2};
        int[] res = productExceptSelf(arr);

        for (int val : res)
            System.out.print(val + " ");
    }
}
