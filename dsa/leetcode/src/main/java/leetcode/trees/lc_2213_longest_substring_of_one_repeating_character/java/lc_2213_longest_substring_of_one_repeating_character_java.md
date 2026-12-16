<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2213 — Longest Substring of One Repeating Character

### *Trees & Tries · Array, String, Segment Tree, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2213** | 🔴 Hard | Array, String, Segment Tree, Ordered Set | [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1.java`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1.java) · [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2.java`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2.java) · [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3.java`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-substring-of-one-repeating-character/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s`. You are also given a **0-indexed** string `queryCharacters` of length `k` and a **0-indexed** array of integer **indices** `queryIndices` of length `k`, both of which are used to describe `k` queries.

The `i^th` query updates the character in `s` at index `queryIndices[i]` to the character `queryCharacters[i]`.

Return _an array_ `lengths` _of length_`k` _where_ `lengths[i]` _is the**length** of the **longest substring** of _`s` _consisting of**only one repeating** character **after** the_ `i^th` _query_ _is performed._

**Example 1:**
    
    
    **Input:** s = "babacc", queryCharacters = "bcb", queryIndices = [1,3,3]
    **Output:** [3,3,4]
    **Explanation:** 
    - 1^st query updates s = "_b**b** b_acc". The longest substring consisting of one repeating character is "bbb" with length 3.
    - 2^nd query updates s = "bbb _**c** cc_". 
      The longest substring consisting of one repeating character can be "bbb" or "ccc" with length 3.
    - 3^rd query updates s = "_bbb**b**_ cc". The longest substring consisting of one repeating character is "bbbb" with length 4.
    Thus, we return [3,3,4].
    

**Example 2:**
    
    
    **Input:** s = "abyzz", queryCharacters = "aa", queryIndices = [2,1]
    **Output:** [2,3]
    **Explanation:**
    - 1^st query updates s = "ab**a** _zz_ ". The longest substring consisting of one repeating character is "zz" with length 2.
    - 2^nd query updates s = "_a**a** a_zz". The longest substring consisting of one repeating character is "aaa" with length 3.
    Thus, we return [2,3].
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `k == queryCharacters.length == queryIndices.length`
  * `1 <= k <= 10^5`
  * `queryCharacters` consists of lowercase English letters.
  * `0 <= queryIndices[i] < s.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1.java`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1.java)

```java
import java.util.*;

public class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1 {

    private char[] sArr;
    private int[] pre, suf, maxLen;
    private char[] leftChar, rightChar;

    public int[] longestRepeating(
        String s,
        String queryCharacters,
        int[] queryIndices
    ) {
        int n = s.length();
        sArr = s.toCharArray();
        pre = new int[4 * n];
        suf = new int[4 * n];
        maxLen = new int[4 * n];
        leftChar = new char[4 * n];
        rightChar = new char[4 * n];

        build(1, 0, n - 1);
        int k = queryIndices.length;
        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            update(1, 0, n - 1, queryIndices[i], queryCharacters.charAt(i));
            ans[i] = maxLen[1];
        }
        return ans;
    }

    private void pushUp(int u, int l, int r) {
        int mid = (l + r) >> 1;
        int leftLen = mid - l + 1,
            rightLen = r - mid;
        int left = u << 1,
            right = (u << 1) | 1;
        leftChar[u] = leftChar[left];
        rightChar[u] = rightChar[right];
        pre[u] = pre[left];
        if (pre[left] == leftLen && rightChar[left] == leftChar[right]) {
            pre[u] = pre[left] + pre[right];
        }
        suf[u] = suf[right];
        if (suf[right] == rightLen && rightChar[left] == leftChar[right]) {
            suf[u] = suf[right] + suf[left];
        }
        maxLen[u] = Math.max(maxLen[left], maxLen[right]);
        if (rightChar[left] == leftChar[right]) {
            maxLen[u] = Math.max(maxLen[u], suf[left] + pre[right]);
        }
    }

    private void build(int u, int l, int r) {
        if (l == r) {
            pre[u] = 1;
            suf[u] = 1;
            maxLen[u] = 1;
            leftChar[u] = sArr[l];
            rightChar[u] = sArr[l];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build((u << 1) | 1, mid + 1, r);
        pushUp(u, l, r);
    }

    private void update(int u, int l, int r, int pos, char ch) {
        if (l == r) {
            leftChar[u] = ch;
            rightChar[u] = ch;
            return;
        }
        int mid = (l + r) >> 1;
        if (pos <= mid) {
            update(u << 1, l, mid, pos, ch);
        } else {
            update((u << 1) | 1, mid + 1, r, pos, ch);
        }
        pushUp(u, l, r);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2.java`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2.java)

```java
import java.util.*;

public class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2 {

    public int[] longestRepeating(
        String s,
        String queryCharacters,
        int[] queryIndices
    ) {
        int n = s.length();
        char[] arr = s.toCharArray();
        TreeMap<Integer, Integer> segs = new TreeMap<>();
        TreeMap<Integer, Integer> lens = new TreeMap<>();

        for (int i = 0; i < n; ) {
            int j = i;
            while (j < n && arr[j] == arr[i]) {
                j++;
            }
            segs.put(i, j - 1);
            lens.put(j - i, lens.getOrDefault(j - i, 0) + 1);
            i = j;
        }

        int k = queryIndices.length;
        int[] ans = new int[k];

        for (int q = 0; q < k; q++) {
            int pos = queryIndices[q];
            char ch = queryCharacters.charAt(q);

            if (arr[pos] != ch) {
                int L = segs.floorKey(pos);
                int R = segs.get(L);
                segs.remove(L);
                int oldLen = R - L + 1;
                lens.put(oldLen, lens.get(oldLen) - 1);
                if (lens.get(oldLen) == 0) {
                    lens.remove(oldLen);
                }

                if (L <= pos - 1) {
                    segs.put(L, pos - 1);
                    int len1 = pos - L;
                    lens.put(len1, lens.getOrDefault(len1, 0) + 1);
                }
                if (pos + 1 <= R) {
                    segs.put(pos + 1, R);
                    int len2 = R - pos;
                    lens.put(len2, lens.getOrDefault(len2, 0) + 1);
                }

                int newL = pos,
                    newR = pos;

                Integer rightKey = segs.ceilingKey(pos + 1);
                if (
                    rightKey != null &&
                    rightKey == pos + 1 &&
                    arr[pos + 1] == ch
                ) {
                    int rightR = segs.get(rightKey);
                    int rightLen = rightR - rightKey + 1;
                    lens.put(rightLen, lens.get(rightLen) - 1);
                    if (lens.get(rightLen) == 0) {
                        lens.remove(rightLen);
                    }
                    newR = rightR;
                    segs.remove(rightKey);
                }

                Integer leftKey = segs.floorKey(pos - 1);
                if (leftKey != null) {
                    int leftR = segs.get(leftKey);
                    if (leftR == pos - 1 && arr[pos - 1] == ch) {
                        int leftLen = leftR - leftKey + 1;
                        lens.put(leftLen, lens.get(leftLen) - 1);
                        if (lens.get(leftLen) == 0) {
                            lens.remove(leftLen);
                        }
                        newL = leftKey;
                        segs.remove(leftKey);
                    }
                }

                segs.put(newL, newR);
                int newLen = newR - newL + 1;
                lens.put(newLen, lens.getOrDefault(newLen, 0) + 1);
                arr[pos] = ch;
            }

            ans[q] = lens.lastKey();
        }

        return ans;
    }
}
```

### 💡 Approach 3: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3.java`](./Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3.java)

#### 📝 Explanation

**Intuition**

Each query changes only one character in the string, but after every update we need to know the length of the longest substring containing the same repeated character.

Recomputing the answer from scratch after every query would be too slow.

A segment tree is a good fit because each update affects only one position, and we can update the answer in `O(log n)` time.

For each segment, we store enough information to combine two neighboring segments:

- the leftmost character,
- the rightmost character,
- the segment length,
- the longest equal-character prefix,
- the longest equal-character suffix,
- the longest repeating substring inside the segment.

**Approach**

1. Build a segment tree over the string.

2. For each tree node, store:

3. For a leaf node representing one character:

4. To merge two child nodes, first combine their total lengths.

5. The merged prefix starts as the left child's prefix.

   If the left segment consists entirely of the same prefix character and the boundary characters match, extend the prefix into the right child.

6. The merged suffix starts as the right child's suffix.

   If the right segment consists entirely of the same suffix character and the boundary characters match, extend the suffix into the left child.

7. The merged `best` value is initially:

8. If the rightmost character of the left child equals the leftmost character of the right child, a repeating substring can cross the boundary.

   Its length is:

9. For every query, update one position in the segment tree.

10. After the update, the root node contains the answer for the whole string.

**Complexity**

- **Time complexity:** `O(n + q * log n)`

  Building the segment tree takes `O(n)`.

  Each of the `q` updates changes one leaf and recomputes only `O(log n)` nodes.

- **Space complexity:** `O(n)`

  The segment tree uses `O(n)` nodes.

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-of-one-repeating-character/solutions/8457810/)_

```java
import java.util.*;

public class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3 {
    static class Node {char leftChar; char rightChar; int length; int prefix; int suffix;
int best;
        Node(char leftChar, char rightChar, int length, int prefix, int suffix, int best) {
            this.leftChar = leftChar;
            this.rightChar = rightChar;
            this.length = length;
            this.prefix = prefix;
            this.suffix = suffix;
            this.best = best;
        }
    }

    private Node[] tree;

    private Node merge(Node left, Node right) {
        int length = left.length + right.length;
        int prefix = left.prefix;

        if (left.rightChar == right.leftChar && left.prefix == left.length) {
            prefix = left.length + right.prefix;
        }

        int suffix = right.suffix;

        if (left.rightChar == right.leftChar && right.suffix == right.length) {
            suffix = right.length + left.suffix;
        }

        int best = Math.max(left.best, right.best);

        if (left.rightChar == right.leftChar) {
            best = Math.max(best, left.suffix + right.prefix);
        }

        return new Node(left.leftChar, right.rightChar, length, prefix, suffix, best);
    }

    private void build( int node, int start, int end, String s) {
        if (start == end) {
            tree[node] = new Node( s.charAt(start), s.charAt(start), 1, 1, 1, 1);
            return;
        }

        int mid = (start + end) / 2;

        build(node * 2, start, mid, s);
        build(node * 2 + 1, mid + 1, end, s);

        tree[node] = merge(tree[node * 2],tree[node * 2 + 1]
        );
    }

    private void update( int node, int start, int end, int index, char ch) {
        if (start == end) {
            tree[node] = new Node(ch, ch, 1, 1, 1, 1);
            return;
        }

        int mid = (start + end) / 2;

        if (index <= mid) {
            update(node * 2, start, mid, index, ch);
        } else {
            update(node * 2 + 1, mid + 1, end, index, ch);
        }

        tree[node] = merge(
            tree[node * 2],
            tree[node * 2 + 1]
        );
    }

    public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        int n = s.length();
        tree = new Node[4 * n];
        build(1, 0, n - 1, s);
        int[] answer = new int[queryIndices.length];

        for (int i = 0; i < queryIndices.length; i++) {
            update(1, 0, n - 1, queryIndices[i], queryCharacters.charAt(i));
            answer[i] = tree[1].best;
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2213_longest_substring_of_one_repeating_character/java/Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1Test.java)
- [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2213_longest_substring_of_one_repeating_character/java/Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2Test.java)
- [`Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2213_longest_substring_of_one_repeating_character/java/Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
