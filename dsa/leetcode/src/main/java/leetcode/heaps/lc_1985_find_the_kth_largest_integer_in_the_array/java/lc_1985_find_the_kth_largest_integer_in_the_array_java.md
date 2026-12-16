<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1985 — Find the Kth Largest Integer in the Array

### *Heaps & Priority Queues · Array, String, Divide and Conquer, Sorting, Heap (Priority Queue), Quickselect*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1985** | 🟡 Medium | Array, String, Divide and Conquer, Sorting, Heap (Priority Queue), Quickselect | [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach1.java`](./Solution1985_FindTheKthLargestIntegerInTheArray_Approach1.java) · [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach2.java`](./Solution1985_FindTheKthLargestIntegerInTheArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `nums` and an integer `k`. Each string in `nums` represents an integer without leading zeros.

Return _the string that represents the_`k^th` _**largest integer** in _`nums`.

**Note** : Duplicate numbers should be counted distinctly. For example, if `nums` is `["1","2","2"]`, `"2"` is the first largest integer, `"2"` is the second-largest integer, and `"1"` is the third-largest integer.

**Example 1:**
    
    
    **Input:** nums = ["3","6","7","10"], k = 4
    **Output:** "3"
    **Explanation:**
    The numbers in nums sorted in non-decreasing order are ["3","6","7","10"].
    The 4^th largest integer in nums is "3".
    

**Example 2:**
    
    
    **Input:** nums = ["2","21","12","1"], k = 3
    **Output:** "2"
    **Explanation:**
    The numbers in nums sorted in non-decreasing order are ["1","2","12","21"].
    The 3^rd largest integer in nums is "2".
    

**Example 3:**
    
    
    **Input:** nums = ["0","0"], k = 2
    **Output:** "0"
    **Explanation:**
    The numbers in nums sorted in non-decreasing order are ["0","0"].
    The 2^nd largest integer in nums is "0".
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^4`
  * `1 <= nums[i].length <= 100`
  * `nums[i]` consists of only digits.
  * `nums[i]` will not have any leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: 💻🔢 Crack the Code: K-th Largest Number from Stringified Integers || Beats 100% || 0 ms || — [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach1.java`](./Solution1985_FindTheKthLargestIntegerInTheArray_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The list contains numbers as **strings**, so we can't sort them directly as strings because `"10"` would be considered smaller than `"2"`, which is incorrect numerically.
To solve this correctly:

1. **Convert** each string into an integer.
2. **Sort** the list of integers.
3. Find the **k-th largest** number using its position in the sorted list.
4. Return the result as a string, since the function is expected to return a string.

---

**🔍 Approach**

* Step 1: Use a loop or list comprehension to convert each string in the list to an integer.
* Step 2: Sort the list of integers in ascending order.
* Step 3: Use the index `length - k` to access the k-th largest number (since list is 0-indexed).
* Step 4: Convert the result back to a string before returning.

---

**⏱ Complexity**

* **Time complexity:** `O(n log n)` due to sorting.
* **Space complexity:** `O(n)` to store the converted list.

---

**🐍 Python Code**

**Example usage**

---

**☕ Java Code**

---

**💻 C++ Code**

---

**🧾 Summary Table of Concepts Used**

| Concept                   | Python        | Java                  | C++              |
| ------------------------- | ------------- | --------------------- | ---------------- |
| String to Integer         | `int(s)`      | `Integer.parseInt(s)` | `stoi(s)`        |
| Integer to String         | `str(n)`      | `String.valueOf(n)`   | `to_string(n)`   |
| Sorting                   | `list.sort()` | `Collections.sort()`  | `sort()`         |
| Indexing for k-th largest | `len - k`     | `list.size() - k`     | `vec.size() - k` |

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/solutions/6733828/)_

```java
import java.util.*;

public class Solution1985_FindTheKthLargestIntegerInTheArray_Approach1 {
    public String kthLargestNumber(String[] nums, int k) {
        // Step 1: Convert strings to integers
        List<Integer> numberList = new ArrayList<>();
        for (String s : nums) {
            numberList.add(Integer.parseInt(s));
        }

        // Step 2: Sort the list in ascending order
        Collections.sort(numberList);

        // Step 3: Get the k-th largest element
        int kthLargest = numberList.get(numberList.size() - k);

        // Step 4: Convert the result to string
        return String.valueOf(kthLargest);
    }

    public static void main(String[] args) {
        Solution sol = new Solution1985_FindTheKthLargestIntegerInTheArray_Approach1();
        String[] nums = {"3", "6", "1", "10"};
        int k = 2;
        System.out.println(sol.kthLargestNumber(nums, k));  // Output: "6"
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach2.java`](./Solution1985_FindTheKthLargestIntegerInTheArray_Approach2.java)

```java
import java.util.*;

// Min Heap comparator for reverse priority queue
class StringNumberComparartor implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return (s1.length() - s2.length());
        }
        int len = s1.length();
        for(int i=0; i<len; i++) {
            char c1 = s1.charAt(i), c2 = s2.charAt(i);
            if(c1 == c2) { continue; }
            return (c1 - c2);
        }
        return 0;
    }
}

public class Solution1985_FindTheKthLargestIntegerInTheArray_Approach2 {
    public String kthLargestNumber(String[] nums, int k) {
        // Reverse pq to store only k elements [i.e. Min Heap]
        PriorityQueue<String> pq = new PriorityQueue<>(new StringNumberComparartor());

        for(String numStr: nums) {
            pq.add(numStr);
            if(pq.size() > k) {
                pq.remove();
            }
        }

        return pq.peek();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1985_find_the_kth_largest_integer_in_the_array/java/Solution1985_FindTheKthLargestIntegerInTheArray_Approach1Test.java)
- [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1985_find_the_kth_largest_integer_in_the_array/java/Solution1985_FindTheKthLargestIntegerInTheArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
