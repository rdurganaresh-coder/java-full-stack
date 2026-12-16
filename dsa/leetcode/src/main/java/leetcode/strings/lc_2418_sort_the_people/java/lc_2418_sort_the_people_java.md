<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2418 — Sort the People

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2418** | 🟢 Easy | Array, Hash Table, String, Sorting | [`Solution2418_SortThePeople_Approach1.java`](./Solution2418_SortThePeople_Approach1.java) · [`Solution2418_SortThePeople_Approach2.java`](./Solution2418_SortThePeople_Approach2.java) · [`Solution2418_SortThePeople_Approach3.java`](./Solution2418_SortThePeople_Approach3.java) | [Open Problem](https://leetcode.com/problems/sort-the-people/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `names`, and an array `heights` that consists of **distinct** positive integers. Both arrays are of length `n`.

For each index `i`, `names[i]` and `heights[i]` denote the name and height of the `i^th` person.

Return `names` _sorted in**descending** order by the people's heights_.

**Example 1:**
    
    
    **Input:** names = ["Mary","John","Emma"], heights = [180,165,170]
    **Output:** ["Mary","Emma","John"]
    **Explanation:** Mary is the tallest, followed by Emma and John.
    

**Example 2:**
    
    
    **Input:** names = ["Alice","Bob","Bob"], heights = [155,185,150]
    **Output:** ["Bob","Alice","Bob"]
    **Explanation:** The first Bob is the tallest, followed by Alice and the second Bob.
    

**Constraints:**

  * `n == names.length == heights.length`
  * `1 <= n <= 10^3`
  * `1 <= names[i].length <= 20`
  * `1 <= heights[i] <= 10^5`
  * `names[i]` consists of lower and upper case English letters.
  * All the values of `heights` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2418_SortThePeople_Approach1.java`](./Solution2418_SortThePeople_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                A dead end is just a good place to turn around.
            </b>
        </p>
        <p>
            --- Naomi Judd ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given two arrays `names` and `heights`, the person `i` is defined by `names[i]` name and `heights[i]` height. You want to return the `names` array sorted by `heights` (you can create new array)

**\uD83D\uDCE5\u2935\uFE0F Input**

- String array `names`
- Integer array `heights` | Every integer is distinct

**\uD83D\uDCE4\u2934\uFE0F Output**

The `names` sorted by `heights` in DESCENDING order

---

**1\uFE0F\u20E3\uD83E\uDDE0 Approach: Height-Name Mapping**

**\uD83E\uDD14 Intuition**

- This problem has only one problem to solve (though not in Python, lol) - you need to somehow connect `heights` and `names` in order to order `names` by sorting `heights`
- The easiest way to achive this - use hashmap to map person\'s height to name and then just fill new array with names according to `heihts` sorting
- This is whole problem, in fact, let\'s look at the example and move on to the code

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Determine the number of elements in `names` and store it in `n`.
- Create a dictionary `mapping` to store height-name pairs.
- Populate `mapping` by iterating through the range `n`:
  - Assign each height as a key and corresponding name as its value.
- Sort the `heights` array in descending order.
- Iterate through the sorted `heights`:
  - Retrieve the name associated with each height from `mapping`.
  - Update the `names` array with the sorted names based on height.
- Return the sorted `names` array.

**\uD83D\uDCD8 Complexity Analysis**

- \u23F0 Time complexity: O(n\\*log n), since we use built-in sort functions which usually O(n\\*log n)
- \uD83E\uDDFA Space complexity: O(n), since additional hashmap `mapping` is used

**\uD83D\uDCBB Code**

**\uD83D\uDCBB Additional Code (coscise C++ and one-line Python)**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/sort-the-people/solutions/5514673/)_

```java
import java.util.*;

public class Solution2418_SortThePeople_Approach1 {

    public String[] sortPeople(String[] names, int[] heights) {
        int numberOfPeople = names.length;

        // Create a map to store height-name pairs
        Map<Integer, String> heightToNameMap = new HashMap<>();

        // Populate the map with height as key and name as value
        for (int i = 0; i < numberOfPeople; i++) {
            heightToNameMap.put(heights[i], names[i]);
        }

        Arrays.sort(heights);

        String[] sortedNames = new String[numberOfPeople];

        // Populate sortedNames array in descending order of height
        for (int i = numberOfPeople - 1; i >= 0; i--) {
            sortedNames[numberOfPeople - i - 1] = heightToNameMap.get(
                heights[i]
            );
        }

        return sortedNames;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2418_SortThePeople_Approach2.java`](./Solution2418_SortThePeople_Approach2.java)

```java
import java.util.*;

public class Solution2418_SortThePeople_Approach2 {

    public String[] sortPeople(String[] names, int[] heights) {
        int numberOfPeople = names.length;

        // Create a TreeMap to store height-name pairs (automatically sorted by height)
        TreeMap<Integer, String> heightToNameMap = new TreeMap<>();

        // Populate the map with height as key and name as value
        for (int i = 0; i < numberOfPeople; i++) {
            heightToNameMap.put(heights[i], names[i]);
        }

        String[] sortedNames = new String[numberOfPeople];

        // Index for filling sortedNames array from end to start
        int currentIndex = numberOfPeople - 1;

        // Iterate through the map (sorted by height in ascending order)
        // and fill the sortedNames array from end to start
        for (int height : heightToNameMap.keySet()) {
            sortedNames[currentIndex] = heightToNameMap.get(height);
            currentIndex--;
        }

        return sortedNames;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2418_SortThePeople_Approach3.java`](./Solution2418_SortThePeople_Approach3.java)

```java
import java.util.*;

public class Solution2418_SortThePeople_Approach3 {

    public String[] sortPeople(String[] names, int[] heights) {
        int numberOfPeople = names.length;

        // Create an array of indices
        Integer[] sortedIndices = new Integer[numberOfPeople];
        for (int i = 0; i < numberOfPeople; i++) {
            sortedIndices[i] = i;
        }

        // Sort indices based on heights in descending order
        Arrays.sort(sortedIndices, (a, b) -> heights[b] - heights[a]);

        // Apply the sorted indices to rearrange names
        String[] sortedNames = new String[numberOfPeople];
        for (int i = 0; i < numberOfPeople; i++) {
            sortedNames[i] = names[sortedIndices[i]];
        }

        return sortedNames;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2418_SortThePeople_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2418_sort_the_people/java/Solution2418_SortThePeople_Approach1Test.java)
- [`Solution2418_SortThePeople_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2418_sort_the_people/java/Solution2418_SortThePeople_Approach2Test.java)
- [`Solution2418_SortThePeople_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2418_sort_the_people/java/Solution2418_SortThePeople_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
