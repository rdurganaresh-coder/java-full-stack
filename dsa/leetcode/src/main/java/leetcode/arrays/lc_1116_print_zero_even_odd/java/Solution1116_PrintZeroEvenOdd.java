package leetcode.arrays.lc_1116_print_zero_even_odd.java;

// Problem: Print Zero Even Odd
// Approach 1/1: 100% Efficient
// Source: https://leetcode.com/problems/print-zero-even-odd/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1116 - Print Zero Even Odd (Medium)
 *
 * You have a function printNumber that can be called with an integer parameter and prints it to the console.
 *
 * - For example, calling printNumber(7) prints 7 to the console.
 *
 * You are given an instance of the class ZeroEvenOdd that has three functions: zero, even, and odd. The
 * same instance of ZeroEvenOdd will be passed to three different threads:
 *
 * - Thread A: calls zero() that should only output 0's.
 *
 * - Thread B: calls even() that should only output even numbers.
 *
 * - Thread C: calls odd() that should only output odd numbers.
 *
 * Modify the given class to output the series "010203040506..." where the length of the series must be 2n.
 *
 * Implement the ZeroEvenOdd class:
 *
 * - ZeroEvenOdd(int n) Initializes the object with the number n that represents the numbers that should be
 * printed.
 *
 * - void zero(printNumber) Calls printNumber to output one zero.
 *
 * - void even(printNumber) Calls printNumber to output one even number.
 *
 * - void odd(printNumber) Calls printNumber to output one odd number.
 *
 * Example 1:
 *
 * Input: n = 2
 * Output: "0102"
 * Explanation: There are three threads being fired asynchronously.
 * One of them calls zero(), the other calls even(), and the last one calls odd().
 * "0102" is the correct output.
 *
 * Example 2:
 *
 * Input: n = 5
 * Output: "0102030405"
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution1116_PrintZeroEvenOdd {
    import java.util.concurrent.Semaphore;
    class ZeroEvenOdd {
        private int n;
        private Semaphore zero = new Semaphore(1);
        private Semaphore odd = new Semaphore(0);
        private Semaphore even = new Semaphore(0);
        public ZeroEvenOdd(int n) {
            this.n = n;
        }
        public void zero(IntConsumer printNumber) throws InterruptedException {
            for (int i = 1; i <= n; i++) {
                zero.acquire();
                printNumber.accept(0);
                if (i % 2 == 1)
                    odd.release();
                else
                    even.release();
            }
        }
        public void odd(IntConsumer printNumber) throws InterruptedException {
            for (int i = 1; i <= n; i += 2) {
                odd.acquire();
                printNumber.accept(i);
                zero.release();
            }
        }
        public void even(IntConsumer printNumber) throws InterruptedException {
            for (int i = 2; i <= n; i += 2) {
                even.acquire();
                printNumber.accept(i);
                zero.release();
            }
        }
    }
}
