[← Back to topic](../../README.md)

# 🧩 1 — 4A - Watermelon (Java)

**Problem Link:** [https://codeforces.com/problemset/problem/4/A](https://codeforces.com/problemset/problem/4/A) | **Rating:** Unrated

## 📖 Problem Statement

**Time Limit:** 1 second | **Memory Limit:** 64 megabytes

### Problem Statement

One hot summer day Pete and his friend Billy decided to buy a watermelon. They chose the biggest and the ripest one, in their opinion. After that the watermelon was weighed, and the scales showed w kilos. They rushed home, dying of thirst, and decided to divide the berry, however they faced a hard problem.

Pete and Billy are great fans of even numbers, that's why they want to divide the watermelon in such a way that each of the two parts weighs even number of kilos, at the same time it is not obligatory that the parts are equal. The boys are extremely tired and want to start their meal as soon as possible, that's why you should help them and find out, if they can divide the watermelon in the way they want. For sure, each of them should get a part of positive weight.

### Input

The first (and the only) input line contains integer number w ( 1 ≤ w ≤ 100 ) — the weight of the watermelon bought by the boys.

### Output

Print YES , if the boys can divide the watermelon into two parts, each of them weighing even number of kilos; and NO in the opposite case.

### Examples


**Example 1 Input:**
```text
8
```

**Example 1 Output:**
```text
YES
```

### Note

For example, the boys can divide the watermelon into two parts of 2 and 6 kilos respectively (another variant — two parts of 4 and 4 kilos).

---

### Approach 1: Simple Parity Check
- **Core Idea**: Since Pete and Billy want each part of the watermelon to weigh an even number of kilos, we can simply check if the total weight `w` is even. If it is, then it is possible to divide the watermelon into two even parts. If `w` is odd, it is impossible because the sum of two even numbers is always even.
- **Edge Cases**: The only edge case to consider is when `w` is 1, which is an odd number and cannot be divided into two positive even parts. However, since the problem specifies that each part must have a positive weight, `w` must be at least 2.
- **Complexity**: Time `O(1)`, Space `O(1)`

### Approach 2: Brute Force Check
- **Core Idea**: Although this approach is not optimal, it serves as a simple alternative. We can iterate through all possible weights for one part of the watermelon and check if the remaining part is also even and positive.
- **Edge Cases**: The edge cases are similar to the previous approach, ensuring that both parts are positive and even.
- **Complexity**: Time `O(w)`, Space `O(1)`

### Approach 3: Recursive Check
- **Core Idea**: This approach uses recursion to check if there exists a way to divide the watermelon into two even parts. We start with the total weight and recursively try to subtract even numbers until we find a valid division or exhaust all possibilities.
- **Edge Cases**: Similar to the previous approaches, ensure that both parts are positive and even.
- **Complexity**: Time `O(w)`, Space `O(w)` due to the recursion stack

### Summary
- **Approach 1** is the optimal solution with a time complexity of `O(1)` and space complexity of `O(1)`.
- **Approach 2** is a brute force solution with a time complexity of `O(w)` and space complexity of `O(1)`.
- **Approach 3** is a recursive solution with a time complexity of `O(w)` and space complexity of `O(w)` due to the recursion stack.

## 💻 Java Solution 1 — [`CF_00001_1_4A_Watermelon.java`](./CF_00001_1_4A_Watermelon.java)

```java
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

public class CF_00001_1_4A_Watermelon {
    public static void solve() {
        Scanner scanner = new Scanner(System.in);
        int w = scanner.nextInt();
        if (w % 2 == 0 && w > 1) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void main(String[] args) {
        solve();
    }
}
```

🧪 Test: [`CF_00001_1_4A_WatermelonTest.java`](../../../../../../test/java/codeforces/math_bits/cf_00001_1_4a_watermelon/java/CF_00001_1_4A_WatermelonTest.java)

## 💻 Java Solution 2 — [`CF_00001_1_4A_Watermelon_Approach2.java`](./CF_00001_1_4A_Watermelon_Approach2.java)

```java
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

public class CF_00001_1_4A_Watermelon_Approach2 {
    public static void solve() {
        Scanner scanner = new Scanner(System.in);
        int w = scanner.nextInt();
        for (int i = 2; i < w; i += 2) {
            if ((w - i) % 2 == 0 && (w - i) > 0) {
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
    }

    public static void main(String[] args) {
        solve();
    }
}
```

🧪 Test: [`CF_00001_1_4A_Watermelon_Approach2Test.java`](../../../../../../test/java/codeforces/math_bits/cf_00001_1_4a_watermelon/java/CF_00001_1_4A_Watermelon_Approach2Test.java)

## 💻 Java Solution 3 — [`CF_00001_1_4A_Watermelon_Approach3.java`](./CF_00001_1_4A_Watermelon_Approach3.java)

```java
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
```

🧪 Test: [`CF_00001_1_4A_Watermelon_Approach3Test.java`](../../../../../../test/java/codeforces/math_bits/cf_00001_1_4a_watermelon/java/CF_00001_1_4A_Watermelon_Approach3Test.java)
