<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #954 — Array of Doubled Pairs

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#954** | 🟡 Medium | Array, Hash Table, Greedy, Sorting | [`Solution0954_ArrayOfDoubledPairs_Approach1.java`](./Solution0954_ArrayOfDoubledPairs_Approach1.java) · [`Solution0954_ArrayOfDoubledPairs_Approach2.java`](./Solution0954_ArrayOfDoubledPairs_Approach2.java) | [Open Problem](https://leetcode.com/problems/array-of-doubled-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array of even length `arr`, return `true` _if it is possible to reorder_`arr` _such that_`arr[2 * i + 1] = 2 * arr[2 * i]`_for every_`0 <= i < len(arr) / 2` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** arr = [3,1,3,6]
    **Output:** false
    

**Example 2:**
    
    
    **Input:** arr = [2,1,2,6]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** arr = [4,-2,2,-4]
    **Output:** true
    **Explanation:** We can take two groups, [-2,-4] and [2,4] to form [-2,-4,2,4] or [2,4,-2,-4].
    

**Constraints:**

  * `2 <= arr.length <= 3 * 10^4`
  * `arr.length` is even.
  * `-10^5 <= arr[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0954_ArrayOfDoubledPairs_Approach1.java`](./Solution0954_ArrayOfDoubledPairs_Approach1.java)

```java
import java.util.*;

public class Solution0954_ArrayOfDoubledPairs_Approach1 {
    public boolean canReorderDoubled(int[] A) {
        // count[x] = the number of occurrences of x in A
        Map<Integer, Integer> count = new HashMap();
        for (int x: A)
            count.put(x, count.getOrDefault(x, 0) + 1);

        // B = A as Integer[], sorted by absolute value
        Integer[] B = new Integer[A.length];
        for (int i = 0; i < A.length; ++i)
            B[i] = A[i];
        Arrays.sort(B, Comparator.comparingInt(Math::abs));

        for (int x: B) {
            // If this can't be consumed, skip
            if (count.get(x) == 0) continue;
            // If this doesn't have a doubled partner, the answer is false
            if (count.getOrDefault(2*x, 0) <= 0) return false;

            // Write x, 2*x
            count.put(x, count.get(x) - 1);
            count.put(2*x, count.get(2*x) - 1);
        }

        // If we have written everything, the answer is true
        return true;
    }
}
```

### 💡 Approach 2: 🧮 Match the Math: Pair Each with Its Double — [`Solution0954_ArrayOfDoubledPairs_Approach2.java`](./Solution0954_ArrayOfDoubledPairs_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem asks whether we can reorder the array such that for every element x, there exists another element 2 * x.
At first glance, we might think of simply checking if 2 * x exists for each x, but that approach fails for negative numbers, zeros, or when duplicates are involved.

To solve this correctly, we need to carefully pair elements, and the best way to do that is by:

1. Tracking frequency

2. Sorting by absolute values to avoid premature usage of large elements before their smaller pair

**Approach**

Count Frequencies
Use a hash map to count how many times each number appears.

Sort by Absolute Value
Sort the array by abs(x) so that smaller absolute values come first.
This is important to handle cases like negative numbers or 0.

Try to Pair Each Element
For every element x in the sorted array:

If x is already used (frequency is 0), skip it

If 2 * x is not available, pairing is not possible → return false

Otherwise, reduce the frequency of both x and 2 * x by 1

Return True
If all elements have been successfully paired, return true.

**Complexity**

Time complexity:O(nlogn)

Space complexity:O(n)
For the frequency map storing up to n elements

_Explanation source: [original post](https://leetcode.com/problems/array-of-doubled-pairs/solutions/6996268/)_

```java
import java.util.*;

public class Solution0954_ArrayOfDoubledPairs_Approach2 {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : arr) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        // Sort by absolute value
        Arrays.sort(arr, (a, b) -> Integer.compare(Math.abs(a), Math.abs(b)));

        for (int x : arr) {
            if (count.get(x) == 0) continue;

            int doubleX = 2 * x;
            if (count.getOrDefault(doubleX, 0) == 0) return false;

            count.put(x, count.get(x) - 1);
            count.put(doubleX, count.get(doubleX) - 1);
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0954_ArrayOfDoubledPairs_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0954_array_of_doubled_pairs/java/Solution0954_ArrayOfDoubledPairs_Approach1Test.java)
- [`Solution0954_ArrayOfDoubledPairs_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0954_array_of_doubled_pairs/java/Solution0954_ArrayOfDoubledPairs_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
