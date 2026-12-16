package leetcode.arrays.lc_1115_print_foobar_alternately.java;

// Problem: Print FooBar Alternately
// Approach 1/1: 100% Efficient
// Source: https://leetcode.com/problems/print-foobar-alternately/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1115 - Print FooBar Alternately (Medium)
 *
 * Suppose you are given the following code:
 *
 * class FooBar {
 *   public void foo() {
 *     for (int i = 0; i < n; i++) {
 *       print("foo");
 *     }
 *   }
 *
 *   public void bar() {
 *     for (int i = 0; i < n; i++) {
 *       print("bar");
 *     }
 *   }
 * }
 *
 * The same instance of FooBar will be passed to two different threads:
 *
 * - thread A will call foo(), while
 *
 * - thread B will call bar().
 *
 * Modify the given program to output "foobar" n times.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: "foobar"
 * Explanation: There are two threads being fired asynchronously. One of them calls foo(), while the other
 * calls bar().
 * "foobar" is being output 1 time.
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: "foobarfoobar"
 * Explanation: "foobar" is being output 2 times.
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution1115_PrintFoobarAlternately {
    import java.util.concurrent.Semaphore;
    class FooBar {
        private int n;
        private Semaphore foo = new Semaphore(1); 
        private Semaphore bar = new Semaphore(0);
        public FooBar(int n) {
            this.n = n;
        }
        public void foo(Runnable printFoo) throws InterruptedException {
            for (int i = 0; i < n; i++) {
                foo.acquire();
                printFoo.run();
                bar.release();
            }
        }
        public void bar(Runnable printBar) throws InterruptedException {
            for (int i = 0; i < n; i++) {
                bar.acquire();
                printBar.run();
                foo.release();
            }
        }
    }
}
