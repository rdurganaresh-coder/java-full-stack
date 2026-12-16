<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #767 — Reorganize String

### *Heaps & Priority Queues · Hash Table, String, Greedy, Sorting, Heap (Priority Queue), Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#767** | 🟡 Medium | Hash Table, String, Greedy, Sorting, Heap (Priority Queue), Counting | [`Solution0767_ReorganizeString_Approach1.java`](./Solution0767_ReorganizeString_Approach1.java) · [`Solution0767_ReorganizeString_Approach2.java`](./Solution0767_ReorganizeString_Approach2.java) | [Open Problem](https://leetcode.com/problems/reorganize-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, rearrange the characters of `s` so that any two adjacent characters are not the same.

Return _any possible rearrangement of_ `s` _or return_ `""` _if not possible_.

**Example 1:**
    
    
    **Input:** s = "aab"
    **Output:** "aba"
    

**Example 2:**
    
    
    **Input:** s = "aaab"
    **Output:** ""
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Video Solution — [`Solution0767_ReorganizeString_Approach1.java`](./Solution0767_ReorganizeString_Approach1.java)

#### 📝 Explanation

**Intuition**

Using max heap to reorganize String.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This is based on Python. Other might be differnt a bit.

1. Initialize `char_freq` dictionary to track character frequencies.
   - Create an empty dictionary `char_freq`.

2. Populate `char_freq` dictionary with character frequencies.
   - Loop through each character `c` in the input string `s`.
   - If `c` is not in `char_freq`, add it with a value of 1. If `c` is already in `char_freq`, increment its value by 1.

3. Create a max heap of character frequencies.
   - Create an empty list `max_heap`.
   - Iterate through the items in the `char_freq` dictionary.
   - For each character `char` and frequency `freq` pair, create a tuple `(-freq, char)` and append it to `max_heap`.
   - Convert the list `max_heap` into a valid max heap using the `heapify` function from the `heapq` module.

4. Initialize `res` list to store the reorganized string.
   - Create an empty list `res`.

5. Initialize `prev_freq` and `prev_char` to track the previous character's frequency and value.
   - Initialize `prev_freq` to 0.
   - Initialize `prev_char` to an empty string.

6. Reorganize the characters in the max heap.
   - Start a loop that continues while the `max_heap` is not empty.
   - Pop the character with the highest frequency (lowest negative frequency) from the `max_heap`. This character becomes the next character in the reorganized string, so append it to the `res` list.
   - Check if `prev_freq` is negative (indicating that the previous character needs to be re-added to the heap).
     - If it is negative, push a tuple `(prev_freq, prev_char)` back into the `max_heap`.
   - Increment `freq` by 1 to account for the character added to the result.
   - Update `prev_freq` and `prev_char` with the current values.

7. Check if the reorganized string length matches the original string length.
   - After the loop, compare the length of the `res` list with the length of the input string `s`.
   - If they are not equal, return an empty string to indicate that reorganization is not possible.

8. Return the reorganized string.
   - Join the characters in the `res` list into a single string using the `join` function with an empty string separator.
   - Return the reorganized string.

This algorithm constructs a dictionary to track character frequencies, creates a max heap of character frequencies, and then reorganizes characters by choosing the most frequent character while ensuring that no two consecutive characters are the same. The algorithm returns the reorganized string if possible, otherwise an empty string.

---

---

**Complexity**

- Time complexity: O(n log k)
n is total number of characters and k is unique number of characters

- Space complexity: O(n)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/reorganize-string/solutions/6279782/)_

```java
import java.util.*;

public class Solution0767_ReorganizeString_Approach1 {
    public String reorganizeString(String s) {
        Map<Character, Integer> charFreq = new HashMap<>();
        for (char c : s.toCharArray()) {
            charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (Map.Entry<Character, Integer> entry : charFreq.entrySet()) {
            maxHeap.offer(new int[]{entry.getKey(), entry.getValue()});
        }

        StringBuilder res = new StringBuilder();
        int[] prev = new int[]{'#', 0};

        while (!maxHeap.isEmpty()) {
            int[] current = maxHeap.poll();
            res.append((char) current[0]);

            if (prev[1] > 0) {
                maxHeap.offer(prev);
            }

            current[1]--;
            prev = current;
        }

        if (res.length() != s.length()) {
            return "";
        }

        return res.toString();        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0767_ReorganizeString_Approach2.java`](./Solution0767_ReorganizeString_Approach2.java)

```java
import java.util.*;

//See this comment for explanation https://leetcode.com/problems/reorganize-string/discuss/113440/Java-solution-PriorityQueue/211009

public class Solution0767_ReorganizeString_Approach2 {

    public String reorganizeString(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>(
                (a, b) ->
            b.getValue() - a.getValue()
        );
        pq.addAll(map.entrySet());

        StringBuilder sb = new StringBuilder();

        while (!pq.isEmpty()) {
            Map.Entry<Character, Integer> temp1 = pq.poll();
            //if the character at sb's end is different from the max frequency character or the string is empty
            if (
                sb.length() == 0 || sb.charAt(sb.length() - 1) != temp1.getKey()
            ) {
                sb.append(temp1.getKey());
                //update the value
                temp1.setValue(temp1.getValue() - 1);
            } else { //the character is same
                //hold the current character and look for the 2nd most frequent character
                Map.Entry<Character, Integer> temp2 = pq.poll();
                //if there is no temp2 i.e. the temp1 was the only character in the heap then there is no way to avoid adjacent duplicate values
                if (temp2 == null) return "";
                //else do the same thing as above
                sb.append(temp2.getKey());
                //update the value
                temp2.setValue(temp2.getValue() - 1);
                //if still has some value left add again to the heap
                if (temp2.getValue() != 0) pq.offer(temp2);
            }
            if (temp1.getValue() != 0) pq.offer(temp1);
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0767_ReorganizeString_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0767_reorganize_string/java/Solution0767_ReorganizeString_Approach1Test.java)
- [`Solution0767_ReorganizeString_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0767_reorganize_string/java/Solution0767_ReorganizeString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
