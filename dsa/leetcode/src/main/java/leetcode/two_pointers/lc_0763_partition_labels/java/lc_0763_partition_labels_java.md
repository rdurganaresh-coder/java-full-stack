<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #763 — Partition Labels

### *Sliding Window & Two Pointers · Hash Table, Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#763** | 🟡 Medium | Hash Table, Two Pointers, String, Greedy | [`Solution0763_PartitionLabels_Approach1.java`](./Solution0763_PartitionLabels_Approach1.java) · [`Solution0763_PartitionLabels_Approach2.java`](./Solution0763_PartitionLabels_Approach2.java) · [`Solution0763_PartitionLabels_Approach3.java`](./Solution0763_PartitionLabels_Approach3.java) | [Open Problem](https://leetcode.com/problems/partition-labels/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. We want to partition the string into as many parts as possible so that each letter appears in at most one part. For example, the string `"ababcc"` can be partitioned into `["abab", "cc"]`, but partitions such as `["aba", "bcc"]` or `["ab", "ab", "cc"]` are invalid.

Note that the partition is done so that after concatenating all the parts in order, the resultant string should be `s`.

Return _a list of integers representing the size of these parts_.

**Example 1:**
    
    
    **Input:** s = "ababcbacadefegdehijhklij"
    **Output:** [9,7,8]
    **Explanation:**
    The partition is "ababcbaca", "defegde", "hijhklij".
    This is a partition so that each letter appears in at most one part.
    A partition like "ababcbacadefegde", "hijhklij" is incorrect, because it splits s into less parts.
    

**Example 2:**
    
    
    **Input:** s = "eccbbbbdec"
    **Output:** [10]
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0763_PartitionLabels_Approach1.java`](./Solution0763_PartitionLabels_Approach1.java)

```java
import java.util.*;

public class Solution0763_PartitionLabels_Approach1 {

    public List<Integer> partitionLabels(String s) {
        // Stores the last index of each character in 's'
        int[] lastOccurrence = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            lastOccurrence[s.charAt(i) - 'a'] = i;
        }

        int partitionEnd = 0, partitionStart = 0;
        List<Integer> partitionSizes = new ArrayList<>();
        for (int i = 0; i < s.length(); ++i) {
            partitionEnd = Math.max(
                partitionEnd,
                lastOccurrence[s.charAt(i) - 'a']
            );
            // End of the current partition
            if (i == partitionEnd) {
                partitionSizes.add(i - partitionStart + 1);
                partitionStart = i + 1;
            }
        }
        return partitionSizes;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0763_PartitionLabels_Approach2.java`](./Solution0763_PartitionLabels_Approach2.java)

```java
import java.util.*;

public class Solution0763_PartitionLabels_Approach2 {

    public List<Integer> partitionLabels(String s) {
        List<Integer> partitionSizes = new ArrayList<>();
        int[] lastOccurrence = new int[26];
        int[] firstOccurrence = new int[26];
        Arrays.fill(firstOccurrence, -1);

        int partitionStart = 0, partitionEnd = 0;

        // Store the last occurrence index of each character
        for (int i = 0; i < s.length(); i++) {
            lastOccurrence[s.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < s.length(); i++) {
            // Store the first occurrence index of each character (if not set)
            if (firstOccurrence[s.charAt(i) - 'a'] == -1) {
                firstOccurrence[s.charAt(i) - 'a'] = i;
            }

            // If we find a new partition start
            if (partitionEnd < firstOccurrence[s.charAt(i) - 'a']) {
                partitionSizes.add(partitionEnd - partitionStart + 1);
                partitionStart = i;
                partitionEnd = i;
            }

            // Update partition end boundary
            partitionEnd = Math.max(
                partitionEnd,
                lastOccurrence[s.charAt(i) - 'a']
            );
        }

        // Add the last partition if it exists
        if (partitionEnd - partitionStart + 1 > 0) {
            partitionSizes.add(partitionEnd - partitionStart + 1);
        }

        return partitionSizes;
    }
}
```

### 💡 Approach 3: ✔️ Easy | Python | C++ | Java | JS | C# | Go | Rust | Kotlin | Swift | PHP — [`Solution0763_PartitionLabels_Approach3.java`](./Solution0763_PartitionLabels_Approach3.java)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

The key insight is that if a character appears at positions i and j, then all characters at positions between i and j must be in the same partition as this character. This is because we can't split a partition between the first and last occurrence of any character.
This means we need to:
  - Find the last occurrence of each character
  - For each position in the string, determine the furthest position we need to extend our current partition to include all required characters

**Approach**

1. Create a map to store the last occurrence of each character
2. Iterate through the string
3. For each position, update the end boundary of the current partition based on the last occurrence of the current character
4. If we've reached the end boundary of our current partition, it means we've included all necessary characters for this partition, so we add its length to our result

**Complexity**

- Time complexity: `O(n)`, where n is the length of the string

- Space complexity: `O(k)`, where k is the number of unique characters in the string

_Explanation source: [original post](https://leetcode.com/problems/partition-labels/solutions/6594160/)_

```java
import java.util.*;

public class Solution0763_PartitionLabels_Approach3 {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> lastOccurrence = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            lastOccurrence.put(s.charAt(i), i);
        }

        List<Integer> result = new ArrayList<>();
        int start = 0, end = 0;

        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastOccurrence.get(s.charAt(i)));
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0763_PartitionLabels_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0763_partition_labels/java/Solution0763_PartitionLabels_Approach1Test.java)
- [`Solution0763_PartitionLabels_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0763_partition_labels/java/Solution0763_PartitionLabels_Approach2Test.java)
- [`Solution0763_PartitionLabels_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0763_partition_labels/java/Solution0763_PartitionLabels_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
