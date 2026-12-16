<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1133 — Largest Unique Number

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1133** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution1133_LargestUniqueNumber_Approach1.java`](./Solution1133_LargestUniqueNumber_Approach1.java) · [`Solution1133_LargestUniqueNumber_Approach2.java`](./Solution1133_LargestUniqueNumber_Approach2.java) · [`Solution1133_LargestUniqueNumber_Approach3.java`](./Solution1133_LargestUniqueNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-unique-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/largest-unique-number/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1133_LargestUniqueNumber_Approach1.java`](./Solution1133_LargestUniqueNumber_Approach1.java)

```java
import java.util.*;

public class Solution1133_LargestUniqueNumber_Approach1 {

    public int largestUniqueNumber(int[] nums) {
        int n = nums.length;

        // If there's only one element, it's unique by default
        if (n == 1) {
            return nums[0];
        }

        Arrays.sort(nums);

        // Start from the end (largest numbers)
        int currentIndex = n - 1;

        while (currentIndex >= 0) {
            // If it's the first element or different from the previous one, it's unique
            if (
                currentIndex == 0 ||
                nums[currentIndex] != nums[currentIndex - 1]
            ) {
                return nums[currentIndex];
            }

            // Skip duplicates
            while (
                currentIndex > 0 && nums[currentIndex] == nums[currentIndex - 1]
            ) {
                currentIndex--;
            }

            // Move to the next unique number
            currentIndex--;
        }

        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1133_LargestUniqueNumber_Approach2.java`](./Solution1133_LargestUniqueNumber_Approach2.java)

```java
import java.util.*;

public class Solution1133_LargestUniqueNumber_Approach2 {

    public int largestUniqueNumber(int[] nums) {
        // Use a TreeMap to store numbers and their frequencies
        TreeMap<Integer, Integer> frequencyMap = new TreeMap<>();

        // Populate the frequencyMap
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Initialize the result to -1 (default if no unique number is found)
        int largestUnique = -1;

        // Iterate through the map in reverse order (largest to smallest)
        for (Integer num : frequencyMap.descendingKeySet()) {
            // If the frequency is 1, we've found our largest unique number
            if (frequencyMap.get(num) == 1) {
                largestUnique = num;
                break;
            }
        }

        return largestUnique;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1133_LargestUniqueNumber_Approach3.java`](./Solution1133_LargestUniqueNumber_Approach3.java)

```java
import java.util.*;

public class Solution1133_LargestUniqueNumber_Approach3 {

    public int largestUniqueNumber(int[] nums) {
        // Create a HashMap to store the frequency of each number
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Populate the frequencyMap
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Initialize the result to -1 (default if no unique number is found)
        int largestUnique = -1;

        for (int num : frequencyMap.keySet()) {
            // Check if the number appears only once and is larger than the current largestUnique
            if (frequencyMap.get(num) == 1 && num > largestUnique) {
                largestUnique = num;
            }
        }

        return largestUnique;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1133_LargestUniqueNumber_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1133_largest_unique_number/java/Solution1133_LargestUniqueNumber_Approach1Test.java)
- [`Solution1133_LargestUniqueNumber_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1133_largest_unique_number/java/Solution1133_LargestUniqueNumber_Approach2Test.java)
- [`Solution1133_LargestUniqueNumber_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1133_largest_unique_number/java/Solution1133_LargestUniqueNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
