<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2053 — Kth Distinct String in an Array

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2053** | 🟢 Easy | Array, Hash Table, String, Counting | [`Solution2053_KthDistinctStringInAnArray_Approach1.java`](./Solution2053_KthDistinctStringInAnArray_Approach1.java) · [`Solution2053_KthDistinctStringInAnArray_Approach2.java`](./Solution2053_KthDistinctStringInAnArray_Approach2.java) · [`Solution2053_KthDistinctStringInAnArray_Approach3.java`](./Solution2053_KthDistinctStringInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/kth-distinct-string-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **distinct string** is a string that is present only **once** in an array.

Given an array of strings `arr`, and an integer `k`, return _the_`k^th` _**distinct string** present in _`arr`. If there are **fewer** than `k` distinct strings, return _an**empty string**_`""`.

Note that the strings are considered in the **order in which they appear** in the array.

**Example 1:**
    
    
    **Input:** arr = ["d","b","c","b","c","a"], k = 2
    **Output:** "a"
    **Explanation:**
    The only distinct strings in arr are "d" and "a".
    "d" appears 1^st, so it is the 1^st distinct string.
    "a" appears 2^nd, so it is the 2^nd distinct string.
    Since k == 2, "a" is returned. 
    

**Example 2:**
    
    
    **Input:** arr = ["aaa","aa","a"], k = 1
    **Output:** "aaa"
    **Explanation:**
    All strings in arr are distinct, so the 1^st string "aaa" is returned.
    

**Example 3:**
    
    
    **Input:** arr = ["a","b","a"], k = 3
    **Output:** ""
    **Explanation:**
    The only distinct string is "b". Since there are fewer than 3 distinct strings, we return an empty string "".
    

**Constraints:**

  * `1 <= k <= arr.length <= 1000`
  * `1 <= arr[i].length <= 5`
  * `arr[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2053_KthDistinctStringInAnArray_Approach1.java`](./Solution2053_KthDistinctStringInAnArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The goal of the function is to find the k-th distinct string in a given array of strings. A string is considered distinct if it appears exactly once in the array. To achieve this, we need a way to track the occurrence of each string and then identify which of those strings are distinct.

---

**Approach**

1. **Count Occurrences**:
   - Use a hash map (or dictionary) to count how many times each string appears in the array.
   - If a string appears more than once, mark it as not distinct.

2. **Identify Distinct Strings**:
   - Iterate through the array again and use the hash map to check if a string is distinct.
   - Maintain a counter to track how many distinct strings have been encountered.
   - When the counter reaches `k`, return the current string as the k-th distinct string.

3. **Return Result**:
   - If the k-th distinct string is found, return it. If not, return an empty string.

---

**Time Complexity**

- **Counting Occurrences**: The first loop that populates the hash map runs in $$O(n)$$, where $$n$$ is the length of the array. Each insertion and lookup in the hash map is $$O(1)$$ on average.
- **Identifying Distinct Strings**: The second loop that checks for distinct strings also runs in $$O(n)$$.
- **Overall Complexity**: Since both loops are sequential, the overall time complexity is:
  $$
  O(n)
  $$

---

**Space Complexity**

- The space complexity is determined by the hash map used to store the occurrences of strings.
- In the worst case, where all strings are distinct, the hash map will store $$n$$ entries.
- Thus, the space complexity is:
  $$
  O(n)
  $$

---

**Step By Step Explantion**

Let\'s walk through the provided example step by step, using the array `arr = ["d", "b", "c", "b", "c", "a"]` and `k = 2`. We want to find the 2nd distinct string in this array.

**Step 1: Initialize Data Structures**

- Create an empty hash map (dictionary) to track occurrences of each string.
- Initialize a counter `count` to 0 to keep track of how many distinct strings we have encountered.

**Step 2: Count Occurrences**

We will iterate through the array to populate the hash map with the occurrence status of each string.

1. **First Iteration (`item = "d"`)**:
   - `"d"` is not in the map. Add it with a value of `True` (indicating it\'s distinct).
   - Map now: `{"d": True}`

2. **Second Iteration (`item = "b"`)**:
   - `"b"` is not in the map. Add it with a value of `True`.
   - Map now: `{"d": True, "b": True}`

3. **Third Iteration (`item = "c"`)**:
   - `"c"` is not in the map. Add it with a value of `True`.
   - Map now: `{"d": True, "b": True, "c": True}`

4. **Fourth Iteration (`item = "b"`)**:
   - `"b"` is already in the map. Set its value to `False` (indicating it\'s not distinct anymore).
   - Map now: `{"d": True, "b": False, "c": True}`

5. **Fifth Iteration (`item = "c"`)**:
   - `"c"` is already in the map. Set its value to `False`.
   - Map now: `{"d": True, "b": False, "c": False}`

6. **Sixth Iteration (`item = "a"`)**:
   - `"a"` is not in the map. Add it with a value of `True`.
   - Map now: `{"d": True, "b": False, "c": False, "a": True}`

**Step 3: Identify Distinct Strings**

Now we will iterate through the array again to find the k-th distinct string.

1. **First Iteration (`item = "d"`)**:
   - Check the map: `map["d"]` is `True`.
   - Increment `count` to 1 (first distinct string found).
   - `count` is not equal to `k`, so continue.

2. **Second Iteration (`item = "b"`)**:
   - Check the map: `map["b"]` is `False`.
   - This string is not distinct, so skip it.

3. **Third Iteration (`item = "c"`)**:
   - Check the map: `map["c"]` is `False`.
   - This string is not distinct, so skip it.

4. **Fourth Iteration (`item = "b"`)**:
   - Check the map: `map["b"]` is `False`.
   - This string is not distinct, so skip it.

5. **Fifth Iteration (`item = "c"`)**:
   - Check the map: `map["c"]` is `False`.
   - This string is not distinct, so skip it.

6. **Sixth Iteration (`item = "a"`)**:
   - Check the map: `map["a"]` is `True`.
   - Increment `count` to 2 (second distinct string found).
   - Now, `count` is equal to `k`.

**Step 4: Return Result**

Since we have found the 2nd distinct string, which is `"a"`, we return it.

**Final Output**

The output for the input `arr = ["d", "b", "c", "b", "c", "a"]` and `k = 2` is:

This step-by-step explanation illustrates how the algorithm efficiently identifies the k-th distinct string by first counting occurrences and then filtering for distinct entries.

---

---

---
**Summary**

- **Intuition**: Track occurrences of strings to identify distinct ones.
- **Approach**: Use a hash map to count occurrences, then find the k-th distinct string through a second pass.
- **Time Complexity**: $$O(n)$$
- **Space Complexity**: $$O(n)$$

---

_Explanation source: [original post](https://leetcode.com/problems/kth-distinct-string-in-an-array/solutions/5588281/)_

```java
import java.util.*;

public class Solution2053_KthDistinctStringInAnArray_Approach1 {

    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        List<String> distinctStrings = new ArrayList<>();

        // Iterate through each string in the array
        for (int i = 0; i < n; i++) {
            String currentString = arr[i];
            boolean isDistinct = true;

            // Check if the current string is distinct
            for (int j = 0; j < n; j++) {
                if (j == i) continue; // Skip comparing with itself
                if (arr[j].equals(currentString)) {
                    isDistinct = false;
                    break;
                }
            }

            // If the string is distinct, add it to the list
            if (isDistinct) {
                distinctStrings.add(currentString);
            }
        }

        // Check if there are enough distinct strings
        if (distinctStrings.size() < k) {
            return "";
        }

        return distinctStrings.get(k - 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2053_KthDistinctStringInAnArray_Approach2.java`](./Solution2053_KthDistinctStringInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution2053_KthDistinctStringInAnArray_Approach2 {

    public String kthDistinct(String[] arr, int k) {
        Set<String> distinctStrings = new HashSet<>();
        Set<String> duplicateStrings = new HashSet<>();

        // First pass: Identify distinct and duplicate strings
        for (String str : arr) {
            // If the string is already in duplicateStrings, skip further processing
            if (duplicateStrings.contains(str)) {
                continue;
            }
            // If the string is in distinctStrings, it means we have seen it before,
            // so move it to duplicateStrings
            if (distinctStrings.contains(str)) {
                distinctStrings.remove(str);
                duplicateStrings.add(str);
            } else {
                distinctStrings.add(str);
            }
        }

        // Second pass: Find the k-th distinct string
        for (String str : arr) {
            if (!duplicateStrings.contains(str)) {
                // Decrement k for each distinct string encountered
                k--;
            }
            // When k reaches 0, we have found the k-th distinct string
            if (k == 0) {
                return str;
            }
        }

        return "";
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2053_KthDistinctStringInAnArray_Approach3.java`](./Solution2053_KthDistinctStringInAnArray_Approach3.java)

```java
import java.util.*;

public class Solution2053_KthDistinctStringInAnArray_Approach3 {

    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> frequencyMap = new HashMap<>();

        // First pass: Populate the frequency map
        for (String str : arr) {
            frequencyMap.put(str, frequencyMap.getOrDefault(str, 0) + 1);
        }

        // Second pass: Find the k-th distinct string
        for (String str : arr) {
            // Check if the current string is distinct
            if (frequencyMap.get(str) == 1) {
                k--;
            }
            // When k reaches 0, we have found the k-th distinct string
            if (k == 0) {
                return str;
            }
        }

        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2053_KthDistinctStringInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2053_kth_distinct_string_in_an_array/java/Solution2053_KthDistinctStringInAnArray_Approach1Test.java)
- [`Solution2053_KthDistinctStringInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2053_kth_distinct_string_in_an_array/java/Solution2053_KthDistinctStringInAnArray_Approach2Test.java)
- [`Solution2053_KthDistinctStringInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2053_kth_distinct_string_in_an_array/java/Solution2053_KthDistinctStringInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
