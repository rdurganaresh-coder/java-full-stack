<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #786 — K-th Smallest Prime Fraction

### *Heaps & Priority Queues · Array, Two Pointers, Binary Search, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#786** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting, Heap (Priority Queue) | [`Solution0786_KThSmallestPrimeFraction_Approach1.java`](./Solution0786_KThSmallestPrimeFraction_Approach1.java) · [`Solution0786_KThSmallestPrimeFraction_Approach2.java`](./Solution0786_KThSmallestPrimeFraction_Approach2.java) | [Open Problem](https://leetcode.com/problems/k-th-smallest-prime-fraction/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a sorted integer array `arr` containing `1` and **prime** numbers, where all the integers of `arr` are unique. You are also given an integer `k`.

For every `i` and `j` where `0 <= i < j < arr.length`, we consider the fraction `arr[i] / arr[j]`.

Return _the_ `k^th` _smallest fraction considered_. Return your answer as an array of integers of size `2`, where `answer[0] == arr[i]` and `answer[1] == arr[j]`.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,5], k = 3
    **Output:** [2,5]
    **Explanation:** The fractions to be considered in sorted order are:
    1/5, 1/3, 2/5, 1/2, 3/5, and 2/3.
    The third fraction is 2/5.
    

**Example 2:**
    
    
    **Input:** arr = [1,7], k = 1
    **Output:** [1,7]
    

**Constraints:**

  * `2 <= arr.length <= 1000`
  * `1 <= arr[i] <= 3 * 10^4`
  * `arr[0] == 1`
  * `arr[i]` is a **prime** number for `i > 0`.
  * All the numbers of `arr` are **unique** and sorted in **strictly increasing** order.
  * `1 <= k <= arr.length * (arr.length - 1) / 2`



**Follow up:** Can you solve the problem with better than `O(n^2)` complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0786_KThSmallestPrimeFraction_Approach1.java`](./Solution0786_KThSmallestPrimeFraction_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach: Best (Binary Search)**

**Finding the Kth Smallest Fraction with Spider-Man**

1. **Introduction**: Hey there, true believers! Your friendly neighborhood Spider-Man here to break down this mind-bending problem for you!

2. **Understanding the Problem**: First things first, we gotta understand the problem itself. We\'ve got an array of prime numbers, and we need to find the kth smallest fraction formed by dividing any two numbers in the array.

3. **Binary Search Trick**: Now, we could go the brute-force way and calculate all the fractions, sort \'em, and pick the kth one. But that\'s just too easy, and Spider-Man never takes the easy way out!

4. **Binary Search Basics**:

   `a.` We start with a range of possible values, from 0 to 1 in this case.

   `b.` We pick a value in the middle of the range, let\'s call it "mid."

   `c.` Then, we count how many fractions are less than or equal to "mid."

   `d.` If the count is equal to k, we\'ve found our kth smallest fraction! Woohoo!

   `e.` If the count is less than k, we need to search for a larger fraction, so we update the lower bound of our range to "mid."

   `f.` If the count is greater than k, we need to search for a smaller fraction, so we update the upper bound of our range to "mid."

   `g.` We keep repeating this process until we find the kth smallest fraction.

5. **Counting Fractions**: But wait, how do we count the number of fractions less than or equal to a given value? Well, that\'s where the real magic happens!

6. **Spider-Man\'s Strategy**: For each number in the array, we find the smallest index "j" such that the fraction formed by dividing the current number by arr[j] is greater than "mid."

7. **Determining Fraction\'s Position**: All the fractions formed by dividing the current number by arr[j] or any larger number in the array will be greater than "mid."

8. **Updating Count**: So, we can add the count of all these fractions to our total count!

9. **Tracking Maximum Fraction**: And while we\'re at it, we might as well keep track of the maximum fraction we\'ve seen so far that\'s less than or equal to "mid." That way, we can return it if the total count ever equals k!

10. **Conclusion**: Alright, true believers, that\'s the gist of it! With this approach, we can find the kth smallest fraction in O(n log n) time, which is way better than the brute-force approach.

11. **Final Words**: Just remember, with great power comes great responsibility, so use this knowledge wisely, and don\'t let any supervillains get their hands on it!

12. **Signing Off**: Your friendly neighborhood Spider-Man, signing off!

**Dry - Run**

Lets dry run the code for the given example, let\'s go through the steps:

1. We have `arr = [1, 2, 3, 5]` and `k = 3`.
2. The function initializes `n = 4` (size of `arr`), `left = 0`, `right = 1`, and `mid` is not initialized yet.
3. The `while` loop starts with the condition `left <= right` which is true initially.
4. Inside the loop, we calculate `mid = left + (right - left) / 2 = 0 + (1 - 0) / 2 = 0.5`.
5. We initialize `j = 1`, `total = 0`, `num = 0`, `den = 0`, and `maxFrac = 0`.
6. We enter the `for` loop with `i = 0`.
    - Since `arr[0] = 1` and `arr[1] = 2`, we have `arr[0] > arr[1] * mid` which is `1 >= 2 * 0.5` which is true.
    - So, we increment `j` to 2.
    - Since `arr[0] = 1` and `arr[2] = 3`, we have `arr[0] > arr[2] * mid` which is `1 > 3 * 0.5` which is false.
    - So, we update `total += n - j = 4 - 2 = 2`.
    - We also update `maxFrac = arr[i] * 1.0 / arr[j] = 1 * 1.0 / 3 = 0.33333...`.
    - We update `num = 0` and `den = 2`.
7. We move to the next iteration of the `for` loop with `i = 1`.
    - Since `arr[1] = 2` and `arr[2] = 3`, we have `arr[1] > arr[2] * mid` which is `2 >= 3 * 0.5` which is true.
    - So, we increment `j` to 3.
    - Since `arr[1] = 2` and `arr[3] = 5`, we have `arr[1] > arr[3] * mid` which is `2 > 5 * 0.5` which is false.
    - So, we update `total += n - j = 2 + (4 - 3) = 3`.
    - We also update `maxFrac = arr[i] * 1.0 / arr[j] = 2 * 1.0 / 5 = 0.4`.
    - We update `num = 1` and `den = 3`.
8. We move to the next iteration of the `for` loop with `i = 2`.
    - Since `arr[2] = 3` and `arr[3] = 5`, we have `arr[2] > arr[3] * mid` which is `3 >= 5 * 0.5` which is true.
    - So, we increment `j` to 4 (which is out of bounds).
    - We update `total += n - j = 3 + (4 - 4) = 3`.
    - `maxFrac` remains unchanged at 0.4.
    - `num` and `den` remain unchanged at 1 and 3, respectively.
9. We move to the next iteration of the `for` loop with `i = 3`, but since `i` is now equal to `n`, the loop terminates.
10. Since `total == k` (3 == 3), we update `res = {arr[num], arr[den]} = {arr[1], arr[3]} = {2, 5}`.
11. The `while` loop terminates, and the function returns `res = {2, 5}`.

Therefore, the output for the given input `arr = [1, 2, 3, 5]` and `k = 3` is `[2, 5]`, which is the correct output.

12. Another day, another problem solved by your friendly neighborhood Spider-Man!

**Complexity**

- Time complexity: O(nlogn)

- Space complexity: O(1)

**Approach: Brute Force (Min Heap)**

Let\'s dive into Spider-Man\'s style explanation of this solution:

1. **Hey there, web-slingers! Spider-Man here to unravel the secrets of this heroic algorithm!**

2. **Mission**: We\'re tasked with finding the kth smallest fraction from an array of prime numbers.

3. **Arsenal**: Armed with a priority queue, we ensure the smallest fractions are always at the top.

4. **Crafting the Queue**: We create a min-heap, where each element is a fraction and its corresponding pair of numbers.

5. **Navigation**: We journey through the array, calculating fractions for each pair of numbers.

6. **Forming Fractions**: Every pair contributes a fraction to our quest, leaving no fraction uncalculated.

7. **Conquering**: With our heap filled, we retrieve the kth smallest fraction by popping from the top k times.

8. **Triumph**: We unveil the victorious pair of numbers, representing the kth smallest fraction.

9. **Returning**: Mission complete, we return, ready to share our heroic tale.

Although, this approach is shorter than the one above but there\'s huge difference between the performance of these two.

**Complexity**

- Time complexity: O(n * n * logk)

- Space complexity: O(k)

**Approach: Brute Force (Max Heap)**

Let\'s swing into action and compare the intuition behind the current approach with the previous one, all in Spider-Man\'s style:

**Previous Approach:**

1. **Mission**: Utilizing a min-heap, we prioritize the smallest fractions in our quest for the kth smallest.

2. **Arsenal**: Armed with the min-heap, we add fractions and pairs, ensuring the smallest stay at the top.

3. **Navigation**: Traversing the array, we calculate fractions, maintaining the k smallest in the heap.

4. **Conquest**: We uncover the kth smallest by peeking at the top fractions, iterating through the heap.

**Current Approach:**

5. **Strategy**: Embracing a max-heap, we focus on the largest fractions for our quest.

6. **Preparation**: Crafting a max-heap, we add fractions and pairs, monitoring size not to exceed k.

7. **Selection**: Traversing the array, we strategically remove the largest fraction if needed, preserving the k smallest.

8. **Revelation**: With the max-heap, we unveil the kth smallest fraction with a simple peek.

**Comparison**:

9. **Strengths**: The previous is straightforward, while the current optimizes slightly for efficiency.

10. **Adaptation**: Both paths lead to victory, offering different strengths based on preference.

**Final Thoughts**:

11. **Destination**: Both paths lead to uncovering the kth smallest fraction, balancing simplicity and optimization.

12. **Heroic Journey**: With strategies honed, we conquer algorithms\' challenges, ever striving for efficiency. Until next time, stay heroic!

**Complexity**

- Time complexity: O(n * n * logk)

- Space complexity: O(k)

_Explanation source: [original post](https://leetcode.com/problems/k-th-smallest-prime-fraction/solutions/5137467/)_

```java
import java.util.*;

public class Solution0786_KThSmallestPrimeFraction_Approach1 {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;
        double left = 0, right = 1.0;
        
        // Binary search for finding the kth smallest prime fraction
        while (left < right) {
            // Calculate the middle value
            double mid = (left + right) / 2;
            
            // Initialize variables to keep track of maximum fraction and indices
            double maxFraction = 0.0;
            int totalSmallerFractions = 0, numeratorIdx = 0, denominatorIdx = 0;
            int j = 1;
            
            // Iterate through the array to find fractions smaller than mid
            for (int i = 0; i < n - 1; i++) {
                while (j < n && arr[i] >= mid * arr[j]) {
                    j++;
                }

                // Count smaller fractions
                totalSmallerFractions += (n - j);

                // If we have exhausted the array, break
                if (j == n) break;

                // Calculate the fraction
                double fraction = (double) arr[i] / arr[j];

                // Update maxFraction and indices if necessary
                if (fraction > maxFraction) {
                    numeratorIdx = i;
                    denominatorIdx = j;
                    maxFraction = fraction;
                }
            }

            // Check if we have found the kth smallest prime fraction
            if (totalSmallerFractions == k) {
                return new int[]{arr[numeratorIdx], arr[denominatorIdx]};
            } else if (totalSmallerFractions > k) {
                right = mid; // Adjust the range for binary search
            } else {
                left = mid; // Adjust the range for binary search
            }
        }
        return new int[]{}; // Return empty array if kth smallest prime fraction not found
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0786_KThSmallestPrimeFraction_Approach2.java`](./Solution0786_KThSmallestPrimeFraction_Approach2.java)

```java
import java.util.*;

public class Solution0786_KThSmallestPrimeFraction_Approach2 {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        // Create a priority queue to store pairs of fractions
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));

        // Push the fractions formed by dividing each element by
        // the largest element into the priority queue
        for (int i = 0; i < arr.length - 1; i++) {
            pq.offer(new double[] {
                -1.0 * arr[i] / arr[arr.length - 1], 
                i, 
                arr.length - 1
            });
        }

        // Iteratively remove the top element (smallest fraction) 
        // and replace it with the next smallest fraction
        while (--k > 0) {
            double[] cur = pq.poll();
            int numeratorIndex = (int) cur[1];
            int denominatorIndex = (int) cur[2] - 1;
            if (denominatorIndex > numeratorIndex) {
                pq.offer(new double[] {
                        -1.0 * arr[numeratorIndex] / arr[denominatorIndex], 
                        numeratorIndex, 
                        denominatorIndex
                });
            }
        }

        // Retrieve the kth smallest fraction from 
        // the top of the priority queue
        double[] result = pq.poll();
        return new int[]{arr[(int) result[1]], arr[(int) result[2]]};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0786_KThSmallestPrimeFraction_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0786_k_th_smallest_prime_fraction/java/Solution0786_KThSmallestPrimeFraction_Approach1Test.java)
- [`Solution0786_KThSmallestPrimeFraction_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0786_k_th_smallest_prime_fraction/java/Solution0786_KThSmallestPrimeFraction_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
