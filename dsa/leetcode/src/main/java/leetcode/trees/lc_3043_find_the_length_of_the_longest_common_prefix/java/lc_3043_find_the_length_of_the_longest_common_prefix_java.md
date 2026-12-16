<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3043 — Find the Length of the Longest Common Prefix

### *Trees & Tries · Array, Hash Table, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3043** | 🟡 Medium | Array, Hash Table, String, Trie | [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1.java`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1.java) · [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2.java`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2.java) · [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3.java`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-length-of-the-longest-common-prefix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays with **positive** integers `arr1` and `arr2`.

A **prefix** of a positive integer is an integer formed by one or more of its digits, starting from its **leftmost** digit. For example, `123` is a prefix of the integer `12345`, while `234` is **not**.

A **common prefix** of two integers `a` and `b` is an integer `c`, such that `c` is a prefix of both `a` and `b`. For example, `5655359` and `56554` have common prefixes `565` and `5655` while `1223` and `43456` **do not** have a common prefix.

You need to find the length of the **longest common prefix** between all pairs of integers `(x, y)` such that `x` belongs to `arr1` and `y` belongs to `arr2`.

Return _the length of the**longest** common prefix among all pairs_._If no common prefix exists among them_ , _return_ `0`.

**Example 1:**
    
    
    **Input:** arr1 = [1,10,100], arr2 = [1000]
    **Output:** 3
    **Explanation:** There are 3 pairs (arr1[i], arr2[j]):
    - The longest common prefix of (1, 1000) is 1.
    - The longest common prefix of (10, 1000) is 10.
    - The longest common prefix of (100, 1000) is 100.
    The longest common prefix is 100 with a length of 3.
    

**Example 2:**
    
    
    **Input:** arr1 = [1,2,3], arr2 = [4,4,4]
    **Output:** 0
    **Explanation:** There exists no common prefix for any pair (arr1[i], arr2[j]), hence we return 0.
    Note that common prefixes between elements of the same array do not count.
    

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 5 * 10^4`
  * `1 <= arr1[i], arr2[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1.java`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1.java)

```java
import java.util.*;

import java.util.HashSet;

public class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1 {

    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        HashSet<Integer> arr1Prefixes = new HashSet<Integer>(); // Set to store all prefixes from arr1

        // Step 1: Build all possible prefixes from arr1
        for (int val : arr1) {
            while (!arr1Prefixes.contains(val) && val > 0) {
                // Insert current value as a prefix
                arr1Prefixes.add(val);
                // Generate the next shorter prefix by removing the last digit
                val /= 10;
            }
        }

        int longestPrefix = 0;

        // Step 2: Check each number in arr2 for the longest matching prefix
        for (int val : arr2) {
            while (!arr1Prefixes.contains(val) && val > 0) {
                // Reduce val by removing the last digit if not found in the prefix set
                val /= 10;
            }
            if (val > 0) {
                // Length of the matched prefix using log10 to determine the number of digits
                longestPrefix = Math.max(
                    longestPrefix,
                    (int) Math.log10(val) + 1
                );
            }
        }

        return longestPrefix;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2.java`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2.java)

```java
import java.util.*;

class TrieNode {

    // Each node has up to 10 possible children (digits 0-9)
    TrieNode[] children = new TrieNode[10];
}

class Trie {

    TrieNode root = new TrieNode();

    // Insert a number into the Trie by treating it as a string of digits
    void insert(int num) {
        TrieNode node = root;
        String numStr = Integer.toString(num);
        for (char digit : numStr.toCharArray()) {
            int idx = digit - '0';
            if (node.children[idx] == null) {
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
        }
    }

    // Find the longest common prefix for a number in arr2 with the Trie
    int findLongestPrefix(int num) {
        TrieNode node = root;
        String numStr = Integer.toString(num);
        int len = 0;

        for (char digit : numStr.toCharArray()) {
            int idx = digit - '0';
            if (node.children[idx] != null) {
                // Increase length if the current digit matches
                len++;
                node = node.children[idx];
            } else {
                // Stop if no match for the current digit
                break;
            }
        }
        return len;
    }
}

public class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2 {

    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        Trie trie = new Trie();

        // Step 1: Insert all numbers from arr1 into the Trie
        for (int num : arr1) {
            trie.insert(num);
        }

        int longestPrefix = 0;

        // Step 2: Find the longest prefix match for each number in arr2
        for (int num : arr2) {
            int len = trie.findLongestPrefix(num);
            longestPrefix = Math.max(longestPrefix, len);
        }

        return longestPrefix;
    }
}
```

### 💡 Approach 3: TRIE BEST SOLUTION || SIMPLEST TEMPLATE || CODESTORYWITHMIK 🔥 — [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3.java`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to find the maximum length of a common prefix between any number in arr1 and any number in arr2.
A brute force approach would compare every pair of numbers as strings, but that would be too slow.
Instead, we can use a Trie to store all numbers from arr2 digit by digit.
Then for every number in arr1, we traverse the Trie and count how many digits match continuously from the beginning.
The deepest valid traversal gives the length of the common prefix.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create a Trie where each node stores children for digits 0-9.
2. Insert every number from arr2 into the Trie after converting it    to a string.
- For each number in arr1:
- Convert it to a string.
- Traverse the Trie digit by digit.
3. Count how many digits match consecutively.
4. Keep track of the maximum matched length.
**Complexity**

- Time complexity: O(N * d + M * d) where d is the maximum number of digits.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(total digits in arr2) for the Trie.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-length-of-the-longest-common-prefix/solutions/8282611/)_

```java
import java.util.*;

public class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3 {

    class Node {
        Node[] child;
        boolean isEnd;

        Node() {
            child = new Node[10];
            isEnd = false;
        }
    }

    void insert(String word, Node root) {
        Node temp = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - '0';

            if (temp.child[idx] == null) {
                temp.child[idx] = new Node();
            }

            temp = temp.child[idx];
        }

        temp.isEnd = true;
    }

    int check(String str, Node root) {
        Node temp = root;
        int idx = 0;

        while (idx < str.length()) {
            int i = str.charAt(idx) - '0';

            if (temp.child[i] != null) {
                temp = temp.child[i];
                idx++;
            } else {
                break;
            }
        }

        return idx;
    }

    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        Node root = new Node();

        for (int x : arr2) {
            insert(String.valueOf(x), root);
        }

        int ans = 0;

        for (int x : arr1) {
            ans = Math.max(ans, check(String.valueOf(x), root));
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3043_find_the_length_of_the_longest_common_prefix/java/Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1Test.java)
- [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3043_find_the_length_of_the_longest_common_prefix/java/Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2Test.java)
- [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3043_find_the_length_of_the_longest_common_prefix/java/Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
