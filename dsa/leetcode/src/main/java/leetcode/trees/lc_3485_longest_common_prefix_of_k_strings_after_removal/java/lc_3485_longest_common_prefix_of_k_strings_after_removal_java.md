<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3485 — Longest Common Prefix of K Strings After Removal

### *Trees & Tries · Array, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3485** | 🔴 Hard | Array, String, Trie | [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1.java`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1.java) · [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2.java`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2.java) · [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3.java`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words` and an integer `k`.

For each index `i` in the range `[0, words.length - 1]`, find the **length** of the **longest common prefix** among any `k` strings (selected at **distinct indices**) from the remaining array after removing the `i^th` element.

Return an array `answer`, where `answer[i]` is the answer for `i^th` element. If removing the `i^th` element leaves the array with fewer than `k` strings, `answer[i]` is 0.

**Example 1:**

**Input:** words = ["jump","run","run","jump","run"], k = 2

**Output:** [3,4,4,3,4]

**Explanation:**

  * Removing index 0 (`"jump"`): 
    * `words` becomes: `["run", "run", "jump", "run"]`. `"run"` occurs 3 times. Choosing any two gives the longest common prefix `"run"` (length 3).
  * Removing index 1 (`"run"`): 
    * `words` becomes: `["jump", "run", "jump", "run"]`. `"jump"` occurs twice. Choosing these two gives the longest common prefix `"jump"` (length 4).
  * Removing index 2 (`"run"`): 
    * `words` becomes: `["jump", "run", "jump", "run"]`. `"jump"` occurs twice. Choosing these two gives the longest common prefix `"jump"` (length 4).
  * Removing index 3 (`"jump"`): 
    * `words` becomes: `["jump", "run", "run", "run"]`. `"run"` occurs 3 times. Choosing any two gives the longest common prefix `"run"` (length 3).
  * Removing index 4 ("run"): 
    * `words` becomes: `["jump", "run", "run", "jump"]`. `"jump"` occurs twice. Choosing these two gives the longest common prefix `"jump"` (length 4).



**Example 2:**

**Input:** words = ["dog","racer","car"], k = 2

**Output:** [0,0,0]

**Explanation:**

  * Removing any index results in an answer of 0.



**Constraints:**

  * `1 <= k <= words.length <= 10^5`
  * `1 <= words[i].length <= 10^4`
  * `words[i]` consists of lowercase English letters.
  * The sum of `words[i].length` is smaller than or equal `10^5`.

---

## ☕ Java Solutions

### 💡 Approach 1: Precomputations + BS — [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1.java`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1.java)

#### 📝 Explanation

> This problem is similar to **[leetcode 2458](https://leetcode.com/problems/height-of-binary-tree-after-subtree-removal-queries/description/).**

In the problem statement we are given an array of strings `words` and an integer `k`, for each index `i`, we have to remove the word at that index and determine the maximum length `L` such that there exists a prefix of length `L` common to some group of exactly `k` strings chosen from the remaining words. If there are fewer than `k` words left after the removal, the answer for that index is 0.

**Intution**

We need to determine, for each removal, the longest prefix that still appears in at least **k** strings. Two key observations led us to our solution:

1. **Precomputation of Prefix Frequencies:**
   Notice that if we count how often each prefix occurs across all words, we can immediately know, for each prefix length **L**, how many words share that prefix. This gives us a complete global picture in one pass, and it’s efficient because the total length of all words is bounded as stated in constraints (<= 1e5).

2. **Monotonicity and Binary Search:**
   The next observation was that the property of having a prefix common to at least **k** strings is monotonic. In other words, if a prefix of length **L** is common among **k** words, then every shorter prefix (length < **L**) is automatically common among those words. Conversely, if a longer prefix fails the condition, then any even longer prefix will also fail. This “yes/no” condition over prefix lengths indicates we can use binary search to quickly find the maximum **L** that still meets the requirement.

Additionally, when a word is removed, only its own prefixes see a change in frequency. By tracking both the maximum and the second maximum frequency for each prefix length, we can adjust the count efficiently. If the removed word affects the maximum frequency, we compare it with the second maximum to determine the new effective frequency.

Putting these ideas together:
- **Precomputation** gives us the global frequency for every prefix.
- **Binary search** to find the longest prefix length that meets the condition after a removal.

**Approach**

Our solution builds upon the intuition above and involves two main steps:

1. **Precomputation:**
   - For every word, compute all its prefixes and store their frequencies.
   - For each prefix length **L**, determine:
     - `maximum_frequency[L]` and its corresponding `maximum_prefix[L]`
     - `second_maximum[L]` (the second highest frequency)

2. **Processing Removals Using Binary Search:**
   - When removing a word `w`, only the prefixes in `w` are affected (their frequencies drop by one).
   - For each prefix length **L**, compute the **effective frequency** as follows:
     - **Case 1:** If `w`'s prefix of length **L** is **not** equal to `maximum_prefix[L]`, then:

           effective_frequency(L) = maximum_frequency[L]

     - **Case 2:** If `w`'s prefix of length **L** **is** equal to `maximum_prefix[L]`, then:

           effective_frequency(L) = max(maximum_frequency[L] - 1, second_maximum[L])

   - Since the condition `effective_frequency(L) ≥ k` is monotonic (if it holds for a given **L**, it holds for all shorter lengths), binary search can be used over **L** (from 1 to the maximum word length) to quickly find the longest prefix that satisfies the condition after each removal.

**Complexity**

- Time Complexity: $$O(w * log(w) + n * s * log(s))$$
- Space Complexity: $$O(w*s)$$
- where: `w --> ∑|word lengths|, n --> size of input array, s --> max length of all the words in the input`

**Note**

- You might wonder why I didn't use standard BS template --> `while(lo <= hi){...}`
- There is a catch in monotonicity here, which causes the standard BS template to give wrong answer. See the binary search implementation in this [submission](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/submissions/1574637837) for which I got a WA during contest.
- Given the input:

    - **Output:** `[0,0,0,0,0,0,0]`
    - **Expected:** `[0,1,1,1,0,1,0]`

-  Let's understand for `i = 1` (`"adc"`)
    1. Initially, `lo = 0` and `hi = 5` (`maxLen`).
    2. First, `mid = (0 + 5) / 2 = 2`.
        - The most frequent prefix of length `2` is `"cb"` with `freq = 2`, which is **less than** `k = 3`.
        - This causes the search space to **narrow incorrectly**: `hi = mid - 1 = 1`.
    3. Now, `mid = (0 + 1) / 2 = 0`.
        - For which ofc there are zero strings hence after this, our loop terminates ignoring `k = 1` which could have yield `1` as answer for three words: `"ccd"`, `"cbfae"`, and `"cbbc"`.

- Hence I Modified the binary search to ensure **no valid shorter prefix is skipped**. So after `mid = 2` fails we update `hi to 2` thus getting next `mid = 1`.
---
- For C++ language:
    - Replacing `map` with `unordered_map` nearly **doubled the efficiency**, reducing execution time from **2 seconds to 1 second**.
    - Using a [Trie](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539764/trie-solution-in-java-c-python) gave an average runtime of **0.8 seconds**.
    - [Rolling hash](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/submissions/1575419556/) gave an average runtime of **0.2 seconds**.
    - The most efficient approach was [sorting combined with pairwise checking](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539693/sort-pairwise-prefix-length-very-simple-solution-no-tries-or-bs-needed), which resulted in **fastest runtime of 0.1 seconds** and it also has the best complexity among all 3 approaches.
---
- This approach successfully passed in **low-level languages** like **C++, Rust, and Go**.
- It also passed in **Python3**, likely because Python’s underlying implementation is optimized in **C**.

- However, the **equivalent Java implementation of my AC C++ solution resulted in TLE**, so had to implement **rolling hash** to optimize it.
- Other languages, including **JavaScript, TypeScript, and C#**, also resulted in **TLE**. You can either implement **rolling hash** to align with my intuition or explore alternative approaches.

_Explanation source: [original post](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539692/)_

```java
import java.util.*;

public class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1 {
    static final long BASE = 131L;
    public int[] longestCommonPrefix(String[] words, int k) {
        int n = words.length;
        int[] ans = new int[n];
        int mxLen = 0;
        for (String word : words) {
            mxLen = Math.max(mxLen, word.length());
        }

        Map<Long, Integer>[] freq = new Map[mxLen+1];
        for (int i = 0; i <= mxLen; i++) freq[i] = new HashMap<>();
        for (String word : words) {
            long hash = 0;
            for (int i = 0; i < word.length(); i++) {
                hash = hash * BASE + (word.charAt(i) - 'a' + 1);
                int d = i+1;
                freq[d].put(hash, freq[d].getOrDefault(hash, 0) + 1);
            }
        }
        int[] bestFreq = new int[mxLen+1];
        int[] secFreq = new int[mxLen+1];
        long[] bestHash = new long[mxLen+1];
        for (int d = 1; d <= mxLen; d++) {
            for (Map.Entry<Long, Integer> entry : freq[d].entrySet()) {
                int f = entry.getValue();
                long h = entry.getKey();
                if (f > bestFreq[d]) {
                    secFreq[d] = bestFreq[d];
                    bestFreq[d] = f;
                    bestHash[d] = h;
                } else if (f > secFreq[d]) {
                    secFreq[d] = f;
                }
            }
        }
        long[][] prefixHashes = new long[n][];
        for (int i = 0; i < n; i++) {
            String word = words[i];
            int len = word.length();
            prefixHashes[i] = new long[len+1];
            for (int j = 0; j < len; j++) {
                prefixHashes[i][j+1] = prefixHashes[i][j] * BASE + (word.charAt(j) - 'a' + 1);
            }
        }
        for (int i = 0; i < n; i++) {
            String word = words[i];
            int len = word.length();
            int lo = 0, hi = mxLen+1;
            while (lo + 1 < hi) {
                int mid = (lo + hi) / 2;
                int cur;
                if (mid <= len && prefixHashes[i][mid] == bestHash[mid])
                    cur = Math.max(bestFreq[mid] - 1, secFreq[mid]);
                else
                    cur = bestFreq[mid];
                if (cur < k) hi = mid;
                else lo = mid;
            }
            ans[i] = lo;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Trie Solution in Java/C++/Python — [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2.java`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
prefix -> trie
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Trie Structure & Insertion
Each Trie node stores:
    - An array of 26 child nodes (one for each lowercase letter).
    - A count of words sharing the prefix at that node.
    - The longest prefix length appearing in at least k words in its subtree.

    Insert all words into the Trie while updating counts.

3. Processing Each Word Individually
For each word at index i:
    - delete the current word then find best prefix then reinsert the word

    This gives the longest common prefix after removing each word.

2. Computing the Best Prefix
After insertion, compute the best prefix length bottom-up:
    - If a node’s count is at least k, consider its depth as a candidate.
    - Compare with best prefix lengths of its children.
    - The maximum value becomes the node’s best prefix.

    The roots value gives the longest common prefix among k words.

4. Bottom-Up Update in the Trie
The updateTrie method:
    - Traverses the word, tracking the path and depths.
    - Updates counts along the path.
    - Propagates updates bottom-up, setting the best prefix as the max among candidates.

    This ensures prefix values stay correct dynamically.
**Complexity**

**n is size of arr of words and m is size of each word**
- Time complexity:O(n*m)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n*m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539764/)_

```java
import java.util.*;

public class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2 {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int count = 0, bestPrefixLength = -1;
        boolean isEndOfWord = false;
    }
    TrieNode root;
    public int[] longestCommonPrefix(String[] words, int k) {
        int totalWords = words.length;
        int[] result = new int[totalWords];
        if (totalWords - 1 < k) return result;
        root = new TrieNode();
        for (String word : words) {
            //insert the word with increasing the count by 1 (prefix count)
            updateTrie(word, 1, k);
        }
        for (int i = 0; i < totalWords; i++){
            //temp deletion of the word with count decreased by 1
            updateTrie(words[i], -1, k);
            result[i] = root.bestPrefixLength;
            //re-insertion of the word
            updateTrie(words[i], 1, k);
        }
        return result;
    }
    
    private void updateTrie(String word, int count, int k) {
        int wordLength = word.length();
        //used to store the path used during trie travesal to update the count and use the count
        TrieNode[] nodePath = new TrieNode[wordLength + 1];
        int[] depths = new int[wordLength + 1];
        nodePath[0] = root;
        depths[0] = 0;
        //trie insertion
        for (int i = 0; i < wordLength; i++) {
            int letterIndex = word.charAt(i) - 'a';
            if (nodePath[i].children[letterIndex] == null) {
                nodePath[i].children[letterIndex] = new TrieNode();
            }
            nodePath[i + 1] = nodePath[i].children[letterIndex];
            depths[i + 1] = depths[i] + 1;
        }
        //increase the count of each prefix 
        for (TrieNode node : nodePath) {
            node.count += count;
        }
        //find the best prefix
        for (int i = nodePath.length - 1; i >= 0; i--) {
            TrieNode currentNode = nodePath[i];
            int candidate = (currentNode.count >= k ? depths[i] : -1);
            for (TrieNode childNode : currentNode.children) {
                if (childNode != null) {
                    candidate = Math.max(candidate, childNode.bestPrefixLength);
                }
            }
            currentNode.bestPrefixLength = candidate;
        }
    }
}
```

### 💡 Approach 3: Sorting + Segment Tree (to find max in range) || O(n.logn) || Must check || No BS No Tries  — [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3.java`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3.java)

#### 📝 Explanation

**Complexity**

- **Time Complexity:**
  O(n log n)
- **Space Complexity:**
  O(n)

---

**Explanation**

- **Sorting:**
  - Sort the 2D array lexicographically based on the words.

---

**Computing Longest Common Prefix (LCP) Values:**

- **LCP Function:**
  - A helper function compares two strings character by character and returns the length of their longest common prefix.
- **fullK Array:**
  - For each index `i` in the sorted array:
    - If there are at least `k` words starting at `i` (i.e. if `i + k - 1` exists), compute the LCP between the word at `i` and the word at `i + k - 1`.
    - Otherwise, assign `0`.
- **moreThanK Array:**
  - Similarly, for each index `i`:
    - If the word at `i + k` exists, compute the LCP between the word at `i` and the word at `i + k`.
    - Otherwise, assign `0`.

---

**Mapping Original Indices:**
- **Index Mapping:**
  - Build an array to map each word's original index to its position in the sorted array.
  - This mapping allows you to correlate the sorted order with the original order when computing the final answer.

---

**Segment Tree Construction:**
- **Purpose:**
  - Segment Trees are used to quickly answer range maximum queries on the **fullK** and **moreThanK** arrays.
- **Construction:**
  - Build one Segment Tree on the **fullK** array.
  - Build another Segment Tree on the **moreThanK** array.
- **Efficiency:**
  - These trees enable querying the maximum LCP value in any subarray in O(log n) time.

---

**Calculating the Final Answer:**
- **For Each Word Removal:**
  - Determine the word’s position in the sorted array using the index mapping.
  - **Range Queries:**
    - **m1:** Query the first Segment Tree over the range before the current word’s sorted position.
    - **m2:** Query the first Segment Tree over the range after the current word’s sorted position.
    - **m3:** Query the second Segment Tree (built on **moreThanK**) over a carefully chosen range.
  - **Final Value:**
    - The answer for each word (after its removal) is the maximum of **m1**, **m2**, and **m3**.
    - If removing the word leaves fewer than `k` words, then the answer for that index is `0`.

---

**Summary**

- **Sorting:**
  - Words are paired with their original indices, sorted lexicographically.
- **LCP Calculation:**
  - The **fullK** and **moreThanK** arrays are computed using an LCP function that measures the longest common prefix between specific pairs of words.
- **Index Mapping:**
  - A mapping from original indices to sorted positions is built to ensure the correct query ranges.
- **Segment Trees:**
  - Segment Trees are constructed on the LCP arrays to allow efficient range maximum queries.
- **Final Answer:**
  - For each word removal, using the mapping and segment tree queries, the maximum common prefix length among any `k` remaining words is computed.

---

_Explanation source: [original post](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6540266/)_

```java
import java.util.*;

public class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3 {
       static public int[] longestCommonPrefix(String[] words, int k) {
        int n = words.length;
        String[][] temp = new String[n][2];

        for (int i = 0; i < n; i++) {
            temp[i][0] = words[i];
            temp[i][1] = String.valueOf(i);
        }

        Arrays.sort(temp, (a, b) -> a[0].compareTo(b[0]));

        int[] indices = new int[n];
        for (int i = 0; i < n; i++)
            indices[i] = Integer.parseInt(temp[i][1]);

        int[] fullK = new int[n];
        int[] moreThanK = new int[n];

        for (int i = 0; i < n; i++) {
            int j = i + k - 1;
            if(j >= n) fullK[i] = 0;
            else fullK[i] = LCP(temp[i][0], temp[j][0]);
        }

        for (int i = 0; i < n; i++) {
            int j = i + k;
            if(j >= n) moreThanK[i] = 0;
            else moreThanK[i] = LCP(temp[i][0], temp[j][0]);
        }
        int[] index = new int[n];
        for (int i = 0; i < n; i++) index[indices[i]] = i; 

        SegmentTree segTree = new SegmentTree(fullK);
        SegmentTree segTree2 = new SegmentTree(moreThanK);

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int fetched = index[i];
            int m1 = 0, m2 = 0, m3 = 0;
            if(fetched - k >= 0)
                m1 = segTree.rangeMaxQuery(0, fetched - k);

            if(fetched + 1 <= n - 1)
                m2 = segTree.rangeMaxQuery(fetched + 1, n - 1);

            if(fetched - k + 1 <= fetched - 1 && fetched >= 1){
                int from = Math.max(0, fetched - k + 1);
                m3 = segTree2.rangeMaxQuery(from, fetched - 1);
            }

            ans[i] = Math.max(m1, Math.max(m2, m3));
        }
        return ans;
    }


    public static int LCP(String s1, String s2) {
        int i = 0;
        int minLen = Math.min(s1.length(), s2.length());
        while (i < minLen && s1.charAt(i) == s2.charAt(i)) i++; 
        return i;
    }
}

class SegmentTree {
    int[] tree;
    int n;
    public SegmentTree(int[] arr) {
        this.n = arr.length;
        tree = new int[4 * n];
        buildTree(arr, 0, 0, n - 1);
    }

    public void buildTree(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }
        int mid = (start + end) / 2;
        buildTree(arr, 2 * node + 1, start, mid);
        buildTree(arr, 2 * node + 2, mid + 1, end);
        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    public int rangeMaxQuery(int l, int r) {
        return query(0, 0, n - 1, l, r);
    }

    public int query(int node, int start, int end, int l, int r) {
        if (start > r || end < l)
            return Integer.MIN_VALUE;
        if (start >= l && end <= r)
            return tree[node];

        int mid = (start + end) / 2;
        int leftMax = query(2 * node + 1, start, mid, l, r);
        int rightMax = query(2 * node + 2, mid + 1, end, l, r);
        return Math.max(leftMax, rightMax);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3485_longest_common_prefix_of_k_strings_after_removal/java/Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1Test.java)
- [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3485_longest_common_prefix_of_k_strings_after_removal/java/Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2Test.java)
- [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3485_longest_common_prefix_of_k_strings_after_removal/java/Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
