<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3011 — Find if Array Can Be Sorted

### *Bit Manipulation & Math · Array, Bit Manipulation, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3011** | 🟡 Medium | Array, Bit Manipulation, Sorting | [`Solution3011_FindIfArrayCanBeSorted_Approach1.java`](./Solution3011_FindIfArrayCanBeSorted_Approach1.java) · [`Solution3011_FindIfArrayCanBeSorted_Approach2.java`](./Solution3011_FindIfArrayCanBeSorted_Approach2.java) · [`Solution3011_FindIfArrayCanBeSorted_Approach3.java`](./Solution3011_FindIfArrayCanBeSorted_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-if-array-can-be-sorted/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of **positive** integers `nums`.

In one **operation** , you can swap any two **adjacent** elements if they have the **same** number of set bits. You are allowed to do this operation **any** number of times (**including zero**).

Return `true` _if you can sort the array in ascending order, else return_`false`.

**Example 1:**
    
    
    **Input:** nums = [8,4,2,30,15]
    **Output:** true
    **Explanation:** Let's look at the binary representation of every element. The numbers 2, 4, and 8 have one set bit each with binary representation "10", "100", and "1000" respectively. The numbers 15 and 30 have four set bits each with binary representation "1111" and "11110".
    We can sort the array using 4 operations:
    - Swap nums[0] with nums[1]. This operation is valid because 8 and 4 have one set bit each. The array becomes [4,8,2,30,15].
    - Swap nums[1] with nums[2]. This operation is valid because 8 and 2 have one set bit each. The array becomes [4,2,8,30,15].
    - Swap nums[0] with nums[1]. This operation is valid because 4 and 2 have one set bit each. The array becomes [2,4,8,30,15].
    - Swap nums[3] with nums[4]. This operation is valid because 30 and 15 have four set bits each. The array becomes [2,4,8,15,30].
    The array has become sorted, hence we return true.
    Note that there may be other sequences of operations which also sort the array.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** true
    **Explanation:** The array is already sorted, hence we return true.
    

**Example 3:**
    
    
    **Input:** nums = [3,16,8,4,2]
    **Output:** false
    **Explanation:** It can be shown that it is not possible to sort the input array using any number of operations.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 2^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3011_FindIfArrayCanBeSorted_Approach1.java`](./Solution3011_FindIfArrayCanBeSorted_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We need to determine whether an array could be sorted by exchanging any two adjacent elements with the same bit population count any number of times. The array size could be as large as $100$, and the element range is $[1; 256]$. From the test cases we can conclude that the order should be ascending.

**Approach**

The ability to swap only adjacent elements suggests dealing with ranges of elements with the same bit population counts. By swapping adjacent elements freely we can sort any range, but a cross-range sorting is not possible.

Consider e.g. the following array

Its population counts are as follows:

Therefore it should be split to ranges like this:

In order to make array sorted ascending, we should make every element follow elements with smaller values. Therefore the minimum of any range should be greater than the maximum of the previous range. Equal case doesn\'t have to be considered because equal elements either fall within the same range or remain in different ranges regardless of swapping.

So range minimums and maximums would look as follows:

and it\'s obviously not possible to sort the array.

Hence the algorithm comes down to a single pass calculating range minimums and maximums and comparing the current range\'s minimum with the previous range\'s maximum.

C, C++, Java and Python 3 have built-in functions computing the bit population counts. GCC has a `__builtin_popcount` intrinsic, which could be used in C and in C++ before the version 20. C++\'20 has introduced a template function `popcount`, which is more portable. Java has a static method `bitCount` of boxed numeric classes, translating into a relevant machine instruction. And Python\'s `int` has a method  `bit_count` available since the language version 3.10.

**Complexity**

- Time complexity: $O(n)$
- Space complexity: $O(1)$

**Measurements**

| Language | Algorithm | Time, ms | Beating | Memory, Mb | Beating | Submission |
|-|-|-|-|-|-|-|
| C++ | Min tracking | 0 | 100% | 31.26 | 63.03% | https://leetcode.com/problems/find-if-array-can-be-sorted/submissions/1444329892 |
| C | Min tracking | 0 | 100% | 8.73 | 28.17% | https://leetcode.com/problems/find-if-array-can-be-sorted/submissions/1444335035 |
| Java | Min tracking | 1 | 100% | 44.39 | 48.43% | https://leetcode.com/problems/find-if-array-can-be-sorted/submissions/1444338898 |
| Java | Curr value | 1 | 100% | 44.49 | 35.63% | https://leetcode.com/problems/find-if-array-can-be-sorted/submissions/1445196949 |
| Python3 | Min tracking | 3 | 95.12% | 16.68 | 42.67% | https://leetcode.com/problems/find-if-array-can-be-sorted/submissions/1444358760 |
| Python3 | Curr value | 2 | 96.29% | 16.64 | 42.67% | https://leetcode.com/problems/find-if-array-can-be-sorted/submissions/1461041222 |

_Explanation source: [original post](https://leetcode.com/problems/find-if-array-can-be-sorted/solutions/6013326/)_

```java
import java.util.*;

public class Solution3011_FindIfArrayCanBeSorted_Approach1 {

    public boolean canSortArray(int[] nums) {
        // Avoid modifying the input directly
        int[] values = Arrays.copyOf(nums, nums.length);

        int n = values.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (values[j] <= values[j + 1]) {
                    // No swap needed
                    continue;
                } else {
                    if (
                        Integer.bitCount(values[j]) ==
                        Integer.bitCount(values[j + 1])
                    ) {
                        // Swap the elements
                        int temp = values[j];
                        values[j] = values[j + 1];
                        values[j + 1] = temp;
                    } else {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3011_FindIfArrayCanBeSorted_Approach2.java`](./Solution3011_FindIfArrayCanBeSorted_Approach2.java)

```java
import java.util.*;

public class Solution3011_FindIfArrayCanBeSorted_Approach2 {

    public boolean canSortArray(int[] nums) {
        // Number of set bits of the elements in the current segment
        int numOfSetBits = Integer.bitCount(nums[0]);
        int maxOfSegment = nums[0];
        int minOfSegment = nums[0];

        // Initialize max of the previous segment to the smallest possible integer
        int maxOfPrevSegment = Integer.MIN_VALUE;

        for (int i = 1; i < nums.length; i++) {
            if (Integer.bitCount(nums[i]) == numOfSetBits) {
                // Element belongs to the same segment
                // Update min and max values of the segment
                maxOfSegment = Math.max(maxOfSegment, nums[i]);
                minOfSegment = Math.min(minOfSegment, nums[i]);
            } else { // Element belongs to a new segment
                // Check if the segments are arranged properly
                if (minOfSegment < maxOfPrevSegment) {
                    return false;
                }

                // Update the previous segment's max
                maxOfPrevSegment = maxOfSegment;

                // Start a new segment with the current element
                maxOfSegment = nums[i];
                minOfSegment = nums[i];
                numOfSetBits = Integer.bitCount(nums[i]);
            }
        }
        // Final check for proper segment arrangement
        if (minOfSegment < maxOfPrevSegment) {
            return false;
        }
        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3011_FindIfArrayCanBeSorted_Approach3.java`](./Solution3011_FindIfArrayCanBeSorted_Approach3.java)

```java
import java.util.*;

public class Solution3011_FindIfArrayCanBeSorted_Approach3 {

    public boolean canSortArray(int[] nums) {
        int n = nums.length;

        // Copy the original array to values
        int[] values = Arrays.copyOf(nums, n);

        // First Pass: Iterate from left to right
        // Goal: Move the maximum value of each segment as far right as possible
        for (int i = 0; i < n - 1; i++) {
            if (values[i] <= values[i + 1]) {
                continue;
            } else {
                // Count the number of set bits using Integer.bitCount
                if (
                    Integer.bitCount(values[i]) ==
                    Integer.bitCount(values[i + 1])
                ) {
                    // Swap them if they have the same number of set bits
                    int temp = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = temp;
                } else {
                    return false; // Return false if they cannot be swapped
                }
            }
        }

        // Second Pass: Iterate from right to left
        // Goal: Move the minimum value of each segment as far left as possible
        for (int i = n - 1; i >= 1; i--) {
            if (values[i] >= values[i - 1]) {
                continue;
            } else {
                // Count the number of set bits using Integer.bitCount
                if (
                    Integer.bitCount(values[i]) ==
                    Integer.bitCount(values[i - 1])
                ) {
                    // Swap them if they have the same number of set bits
                    int temp = values[i];
                    values[i] = values[i - 1];
                    values[i - 1] = temp;
                } else {
                    return false; // Return false if they cannot be swapped
                }
            }
        }

        // If both passes complete without returning false, the array can be sorted
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3011_FindIfArrayCanBeSorted_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3011_find_if_array_can_be_sorted/java/Solution3011_FindIfArrayCanBeSorted_Approach1Test.java)
- [`Solution3011_FindIfArrayCanBeSorted_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3011_find_if_array_can_be_sorted/java/Solution3011_FindIfArrayCanBeSorted_Approach2Test.java)
- [`Solution3011_FindIfArrayCanBeSorted_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3011_find_if_array_can_be_sorted/java/Solution3011_FindIfArrayCanBeSorted_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
