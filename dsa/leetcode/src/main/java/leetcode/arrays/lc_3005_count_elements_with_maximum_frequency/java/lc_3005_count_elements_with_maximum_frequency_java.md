<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3005 — Count Elements With Maximum Frequency

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3005** | 🟢 Easy | Array, Hash Table, Counting | [`Solution3005_CountElementsWithMaximumFrequency_Approach1.java`](./Solution3005_CountElementsWithMaximumFrequency_Approach1.java) · [`Solution3005_CountElementsWithMaximumFrequency_Approach2.java`](./Solution3005_CountElementsWithMaximumFrequency_Approach2.java) · [`Solution3005_CountElementsWithMaximumFrequency_Approach3.java`](./Solution3005_CountElementsWithMaximumFrequency_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-elements-with-maximum-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers.

Return _the**total frequencies** of elements in_ __`nums`  _such that those elements all have the**maximum** frequency_.

The **frequency** of an element is the number of occurrences of that element in the array.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,3,1,4]
    **Output:** 4
    **Explanation:** The elements 1 and 2 have a frequency of 2 which is the maximum frequency in the array.
    So the number of elements in the array with maximum frequency is 4.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 5
    **Explanation:** All elements of the array have a frequency of 1 which is the maximum.
    So the number of elements in the array with maximum frequency is 5.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3005_CountElementsWithMaximumFrequency_Approach1.java`](./Solution3005_CountElementsWithMaximumFrequency_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Intuition**

<div align=center>

</div>

---

Given the constraints:
- The maximum element, and frequency is $100$.
- So, instead of Hash map, we only need to use an array of length $100 + 1$.
- Also, $100$ can be easily contained in an $8$-bit integer.
---

**Algorithm**

<div align=center>

</div>

* Iterate through $nums$ while maintaining a frequency count for each element.
* Track the current maximum frequency $max$.
* For each element:

  * Increment its frequency.
  * If the new frequency exceeds $max$, update $max$ and set $res$ to this frequency.
  * If the new frequency equals $max$, add it to $res$.
* Using an $8$-bit integer for frequencies reduces memory usage.

---

**Complexity**

* Time complexity: $O(n)$
* Space complexity: $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/count-elements-with-maximum-frequency/solutions/7212121/)_

```java
import java.util.*;

public class Solution3005_CountElementsWithMaximumFrequency_Approach1 {
    public int maxFrequencyElements(int[] nums) {
        // Find the frequency of each element
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int num : nums) {
            frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
        }

        // Determine the maximum frequency
        int maxFrequency = 0;
        for (int frequency : frequencies.values()) {
            maxFrequency = Math.max(maxFrequency, frequency);
        }

        // Calculate the total frequencies of elements with the maximum frequency
        int frequencyOfMaxFrequency = 0;
        for (int frequency : frequencies.values()) {
            if (frequency == maxFrequency) {
                frequencyOfMaxFrequency++;
            }
        }
        return frequencyOfMaxFrequency * maxFrequency;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3005_CountElementsWithMaximumFrequency_Approach2.java`](./Solution3005_CountElementsWithMaximumFrequency_Approach2.java)

```java
import java.util.*;

public class Solution3005_CountElementsWithMaximumFrequency_Approach2 {
    public int maxFrequencyElements(int[] nums) {
        // Find the frequency of each element
        int[] frequencies = new int[100];
        for (int num : nums) {
            frequencies[num - 1]++;
        }

        // Determine the maximum frequency, stored in the last index of the sorted array
        Arrays.sort(frequencies);
        int maxFreqIndex = frequencies.length - 1;
        int totalFrequencies = frequencies[maxFreqIndex];

        // Calculate the total frequencies of elements with the maximum frequency
        // Start from the last index and iterate right to left
        while (maxFreqIndex > 0 && frequencies[maxFreqIndex] == frequencies[maxFreqIndex - 1]) {
            totalFrequencies += frequencies[maxFreqIndex];
            maxFreqIndex--;
        }
        return totalFrequencies;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3005_CountElementsWithMaximumFrequency_Approach3.java`](./Solution3005_CountElementsWithMaximumFrequency_Approach3.java)

```java
import java.util.*;

public class Solution3005_CountElementsWithMaximumFrequency_Approach3 {
    public int maxFrequencyElements(int[] nums) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        int maxFrequency = 0;
        int totalFrequencies = 0;

        // Find the frequency of each element
        // Determine the maximum frequency
        // Calculate the total frequencies of elements with the maximum frequency
        for (int num : nums) {
            frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
            int frequency = frequencies.get(num);

            // If we discover a higher frequency element
            // Update maxFrequency
            // Re-set totalFrequencies to the new max frequency
            if (frequency > maxFrequency) {
                maxFrequency = frequency;
                totalFrequencies = frequency;
                // If we find an element with the max frequency, add it to the total
            } else if (frequency == maxFrequency) {
                totalFrequencies += frequency;
            }
        }
        return totalFrequencies;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3005_CountElementsWithMaximumFrequency_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3005_count_elements_with_maximum_frequency/java/Solution3005_CountElementsWithMaximumFrequency_Approach1Test.java)
- [`Solution3005_CountElementsWithMaximumFrequency_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3005_count_elements_with_maximum_frequency/java/Solution3005_CountElementsWithMaximumFrequency_Approach2Test.java)
- [`Solution3005_CountElementsWithMaximumFrequency_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3005_count_elements_with_maximum_frequency/java/Solution3005_CountElementsWithMaximumFrequency_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
