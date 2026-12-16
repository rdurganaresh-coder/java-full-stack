package leetcode.two_pointers.lc_0832_flipping_an_image.java;

// Problem: Flipping an Image
// Approach 2/2: In-Place | Beats 100% | 0ms | Beginner Friendly!! 🔥🔥🔥 | Simple Solution
// Source: https://leetcode.com/problems/flipping-an-image/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #832 - Flipping an Image (Easy)
 *
 * Given an n x n binary matrix image, flip the image horizontally, then invert it, and return the resulting
 * image.
 *
 * To flip an image horizontally means that each row of the image is reversed.
 *
 * - For example, flipping [1,1,0] horizontally results in [0,1,1].
 *
 * To invert an image means that each 0 is replaced by 1, and each 1 is replaced by 0.
 *
 * - For example, inverting [0,1,1] results in [1,0,0].
 *
 * Example 1:
 *
 * Input: image = [[1,1,0],[1,0,1],[0,0,0]]
 * Output: [[1,0,0],[0,1,0],[1,1,1]]
 * Explanation: First reverse each row: [[0,1,1],[1,0,1],[0,0,0]].
 * Then, invert the image: [[1,0,0],[0,1,0],[1,1,1]]
 *
 * Example 2:
 *
 * Input: image = [[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]
 * Output: [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
 * Explanation: First reverse each row: [[0,0,1,1],[1,0,0,1],[1,1,1,0],[0,1,0,1]].
 * Then invert the image: [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
 *
 * Constraints:
 *
 * - n == image.length
 *
 * - n == image[i].length
 *
 * - 1 <= n <= 20
 *
 * - images[i][j] is either 0 or 1.
 */
public class Solution0832_FlippingAnImage_Approach2 
{
    public static void flip(int[] arr) 
    {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) 
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    public int[][] flipAndInvertImage(int[][] image) 
    {
        int n = image.length;
        for(int i=0;i<n;i++)
        {   
            flip(image[i]); // Flip
            for(int j=0;j<n;j++)
                image[i][j] = (image[i][j] == 1) ? 0 : 1; // Invert
        }   
        return image;
    }
}
