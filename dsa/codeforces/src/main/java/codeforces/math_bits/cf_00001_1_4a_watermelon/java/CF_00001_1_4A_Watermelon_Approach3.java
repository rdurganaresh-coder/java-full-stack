package codeforces.math_bits.cf_00001_1_4a_watermelon.java;

// Codeforces 1: 4A - Watermelon
// URL: https://codeforces.com/problemset/problem/4/A

/*
 * Time Limit: 1 second | Memory Limit: 64 megabytes
 *
 * ### Problem Statement
 *
 * One hot summer day Pete and his friend Billy decided to buy a watermelon. They chose the biggest and the ripest one, in their opinion. After that the watermelon was weighed, and the scales showed w kilos. They rushed home, dying of thirst, and decided to divide the berry, however they faced a hard problem.
 *
 * Pete and Billy are great fans of even numbers, that's why they want to divide the watermelon in such a way that each of the two parts weighs even number of kilos, at the same time it is not obligatory that the parts are equal. The boys are extremely tired and want to start their meal as soon as possible, that's why you should help them and find out, if they can divide the watermelon in the way they want. For sure, each of them should get a part of positive weight.
 *
 * ### Input
 *
 * The first (and the only) input line contains integer number w ( 1 ≤ w ≤ 100 ) — the weight of the watermelon bought by the boys.
 *
 * ### Output
 *
 * Print YES , if the boys can divide the watermelon into two parts, each of them weighing even number of kilos; and NO in the opposite case.
 *
 * ### Examples
 *
 * Example 1 Input:
 *
 * 8
 *
 * Example 1 Output:
 *
 * YES
 *
 * ### Note
 *
 * For example, the boys can divide the watermelon into two parts of 2 and 6 kilos respectively (another variant — two parts of 4 and 4 kilos).
 */

import java.io.*;
import java.util.*;
import java.util.Scanner;

public class CF_00001_1_4A_Watermelon_Approach3 {
    public static void solve() {
        Scanner scanner = new Scanner(System.in);
        int w = scanner.nextInt();
        if (canDivideRecursive(w)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    private static boolean canDivideRecursive(int weight) {
        if (weight < 2) {
            return false;
        }
        if (weight % 2 == 0) {
            return true;
        }
        for (int i = 2; i < weight; i += 2) {
            if (canDivideRecursive(weight - i)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        solve();
    }
}
