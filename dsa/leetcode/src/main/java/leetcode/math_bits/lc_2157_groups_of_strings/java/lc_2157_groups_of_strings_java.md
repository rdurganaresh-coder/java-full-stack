<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2157 — Groups of Strings

### *Bit Manipulation & Math · Array, Hash Table, String, Bit Manipulation, Union-Find*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2157** | 🔴 Hard | Array, Hash Table, String, Bit Manipulation, Union-Find | [`Solution2157_GroupsOfStrings.java`](./Solution2157_GroupsOfStrings.java) | [Open Problem](https://leetcode.com/problems/groups-of-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of strings `words`. Each string consists of **lowercase English letters** only. No letter occurs more than once in any string of `words`.

Two strings `s1` and `s2` are said to be **connected** if the set of letters of `s2` can be obtained from the set of letters of `s1` by any **one** of the following operations:

  * Adding exactly one letter to the set of the letters of `s1`.
  * Deleting exactly one letter from the set of the letters of `s1`.
  * Replacing exactly one letter from the set of the letters of `s1` with any letter, **including** itself.



The array `words` can be divided into one or more non-intersecting **groups**. A string belongs to a group if any **one** of the following is true:

  * It is connected to **at least one** other string of the group.
  * It is the **only** string present in the group.



Note that the strings in `words` should be grouped in such a manner that a string belonging to a group cannot be connected to a string present in any other group. It can be proved that such an arrangement is always unique.

Return _an array_ `ans` _of size_ `2` _where:_

  * `ans[0]` _is the**maximum number** of groups_ `words` _can be divided into, and_
  * `ans[1]` _is the**size of the largest** group_.



**Example 1:**
    
    
    **Input:** words = ["a","b","ab","cde"]
    **Output:** [2,3]
    **Explanation:**
    - words[0] can be used to obtain words[1] (by replacing 'a' with 'b'), and words[2] (by adding 'b'). So words[0] is connected to words[1] and words[2].
    - words[1] can be used to obtain words[0] (by replacing 'b' with 'a'), and words[2] (by adding 'a'). So words[1] is connected to words[0] and words[2].
    - words[2] can be used to obtain words[0] (by deleting 'b'), and words[1] (by deleting 'a'). So words[2] is connected to words[0] and words[1].
    - words[3] is not connected to any string in words.
    Thus, words can be divided into 2 groups ["a","b","ab"] and ["cde"]. The size of the largest group is 3.  
    

**Example 2:**
    
    
    **Input:** words = ["a","ab","abc"]
    **Output:** [1,3]
    **Explanation:**
    - words[0] is connected to words[1].
    - words[1] is connected to words[0] and words[2].
    - words[2] is connected to words[1].
    Since all strings are connected to each other, they should be grouped together.
    Thus, the size of the largest group is 3.
    

**Constraints:**

  * `1 <= words.length <= 2 * 10^4`
  * `1 <= words[i].length <= 26`
  * `words[i]` consists of lowercase English letters only.
  * No letter occurs more than once in `words[i]`.

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 TS RECORD SPEED. Bitmask DFS for Groups of Strings. Beats 100%🏆| Hash Table Inspired — [`Solution2157_GroupsOfStrings.java`](./Solution2157_GroupsOfStrings.java)

#### 📝 Explanation

**Intuition**

Each word can be represented as a **bitmask** (an integer where each of the 26 bits corresponds to a letter of the alphabet: 1 if the letter is present, 0 if not).
Example:
- `"a"` → `000...001`
- `"b"` → `000...010`
- `"ab"` → `000...011`

With this representation, the operations become very simple:
- Add a letter → turn on one bit.
- Remove a letter → turn off one bit.
- Replace a letter → turn off one bit and turn on another.

Thus, instead of working with strings, we work with integers and bit operations, turning the problem into finding **connected components** in a graph where nodes are masks and edges are one-bit transformations.

---

**Approach**

1. Convert every word into a 26-bit mask.
2. Store frequencies of masks in a map (so duplicates are merged into one node).
3. Traverse the graph using **DFS**:
   - From a mask, generate neighbors by:
     - Removing one letter → `mask ^ (1 << i)`
     - Adding one letter → `mask | (1 << i)`
     - Replacing one letter → `(mask ^ (1 << i)) | (1 << j)`
   - Only continue traversal if the neighbor mask exists in the map and has not been visited.
4. For each connected component, compute its total size by summing counts of its masks.
5. The number of groups = number of connected components.
6. The size of the largest group = maximum size among components.

---

**Complexity**

- Time complexity:
  - Building masks: $$O(n · L)$$, where $$L ≤ 26$$.
  - DFS traversal: for each mask we may try up to $$26^2$$ neighbors, but only existing ones matter.
  - Overall: $$O(n · 26^2)$$ in the worst case, but very fast in practice due to constant-time bit operations.

- Space complexity:
  - Storing masks, counts, and visited set: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/groups-of-strings/solutions/7104470/)_

```java
import java.util.*;

public class Solution2157_GroupsOfStrings {
    public int[] groupStrings(String[] words) {
        Map<Integer, Integer> maskCount = new HashMap<>();
        for (String w : words) {
            int mask = 0;
            for (char c : w.toCharArray()) {
                mask |= 1 << (c - 'a');
            }
            maskCount.put(mask, maskCount.getOrDefault(mask, 0) + 1);
        }

        Set<Integer> visited = new HashSet<>();
        int groups = 0;
        int maxGroup = 0;

        for (int m : maskCount.keySet()) {
            if (!visited.contains(m)) {
                groups++;
                maxGroup = Math.max(maxGroup, dfs(m, maskCount, visited));
            }
        }
        return new int[] { groups, maxGroup };
    }

    private int dfs(int start, Map<Integer, Integer> maskCount, Set<Integer> visited) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        int size = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited.contains(node))
                continue;
            visited.add(node);
            size += maskCount.get(node);

            for (int i = 0; i < 26; i++) {
                if ((node & (1 << i)) != 0) {
                    int neighbor = node ^ (1 << i);
                    if (maskCount.containsKey(neighbor) && !visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
            for (int i = 0; i < 26; i++) {
                if ((node & (1 << i)) == 0) {
                    int neighbor = node | (1 << i);
                    if (maskCount.containsKey(neighbor) && !visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
            for (int i = 0; i < 26; i++) {
                if ((node & (1 << i)) != 0) {
                    for (int j = 0; j < 26; j++) {
                        if ((node & (1 << j)) == 0) {
                            int neighbor = (node ^ (1 << i)) | (1 << j);
                            if (maskCount.containsKey(neighbor) && !visited.contains(neighbor)) {
                                stack.push(neighbor);
                            }
                        }
                    }
                }
            }
        }
        return size;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2157_GroupsOfStringsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2157_groups_of_strings/java/Solution2157_GroupsOfStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
