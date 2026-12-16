<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1202 — Smallest String With Swaps

### *Strings · Array, Hash Table, String, Depth-First Search, Breadth-First Search, Union-Find, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1202** | 🟡 Medium | Array, Hash Table, String, Depth-First Search, Breadth-First Search, Union-Find, Sorting | [`Solution1202_SmallestStringWithSwaps_Approach1.java`](./Solution1202_SmallestStringWithSwaps_Approach1.java) · [`Solution1202_SmallestStringWithSwaps_Approach2.java`](./Solution1202_SmallestStringWithSwaps_Approach2.java) · [`Solution1202_SmallestStringWithSwaps_Approach3.java`](./Solution1202_SmallestStringWithSwaps_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-string-with-swaps/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`, and an array of pairs of indices in the string `pairs` where `pairs[i] = [a, b]` indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given `pairs` **any number of times**.

Return the lexicographically smallest string that `s` can be changed to after using the swaps.

**Example 1:**
    
    
    **Input:** s = "dcab", pairs = [[0,3],[1,2]]
    **Output:** "bacd"
    **Explaination:** 
    Swap s[0] and s[3], s = "bcad"
    Swap s[1] and s[2], s = "bacd"
    

**Example 2:**
    
    
    **Input:** s = "dcab", pairs = [[0,3],[1,2],[0,2]]
    **Output:** "abcd"
    **Explaination:**
    Swap s[0] and s[3], s = "bcad"
    Swap s[0] and s[2], s = "acbd"
    Swap s[1] and s[2], s = "abcd"

**Example 3:**
    
    
    **Input:** s = "cba", pairs = [[0,1],[1,2]]
    **Output:** "abc"
    **Explaination:**
    Swap s[0] and s[1], s = "bca"
    Swap s[1] and s[2], s = "bac"
    Swap s[0] and s[1], s = "abc"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= pairs.length <= 10^5`
  * `0 <= pairs[i][0], pairs[i][1] < s.length`
  * `s` only contains lower case English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Union and Sort | DSU | Beats 100% — [`Solution1202_SmallestStringWithSwaps_Approach1.java`](./Solution1202_SmallestStringWithSwaps_Approach1.java)

#### 📝 Explanation

**Pairs Make Groups**

A pair can be used any number of times, and pairs chain.

So positions that are linked through pairs, directly or through other positions, form a group, and inside a group the letters can be put in any order. The smallest string gives every group its letters in increasing order, from left to right.

**Find the Groups, Hand Out the Letters**

**The standard part: DSU.**
Every index starts as its own group. Each pair joins two groups with , and  returns the root of an index's group: two indices are in one group exactly when they have the same root. Rank and path halving keep the trees low, so both stay fast.

**The twist: every group is a stack.**
The code never stores which indices belong to a group. Each group's letters are sorted with the largest first, so the smallest one is on top. Then the indices go from left to right, and each one takes the top letter of its group.

**Complexity**
Let $$n$$ be the length of  and $$m$$ the number of pairs.

**Time** $$O(n \log n + m \cdot \alpha(n))$$
With rank and path halving, all calls of  and  take $$O((n + m) \cdot \alpha(n))$$, where $$\alpha$$ is the inverse Ackermann function. Sorting the groups takes at most $$O(n \log n)$$, which is reached when all letters are in one group.

**Space** $$O(n)$$

**Bonus: NumPy | Beats 100%**

No DSU and no loop over the pairs. Two tricks replace them.

**1. All pairs at once.**
As before,  is the root of the group of , and here the root is the smallest index of the group. One round has two moves.

**Join.**
Take the two roots of every pair. The larger root joins the smaller one, and a root with several smaller neighbours joins the smallest of them.

**Point.**
Everybody has to point at their new root. The step  replaces "my root" by "my root's root", and it repeats until nothing changes.

A root that is still a root two rounds later has taken in another root in between. So the number of roots with work left at least halves every two rounds, and there are $$O(\log n)$$ rounds.

**2. Two sorts hand out the letters.**
The stable  lists the positions group by group, each group from left to right. The sorted keys list the letters group by group too, each group in increasing order: the group is the high part of a key and the letter is the low part. Both lists go through the groups in the same order, so the first position of a group gets its smallest letter, the second one the next letter.

**Complexity**

**Time** $$O((m + n \log n) \cdot \log n)$$
There are $$O(\log n)$$ rounds. A round looks at every pair once and needs $$O(\log n)$$ steps of , each over $$n$$ indices.

**Space** $$O(n + m)$$

The bound is higher than in the main solution, but every step works on whole arrays in C, so this version is much faster.

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-with-swaps/solutions/8631237/)_

```java
import java.util.*;

class DSU {
    private final int[] parent, rank;

    DSU(int n) {
        parent = IntStream.range(0, n).toArray();
        rank = new int[n];
    }

    int find(int x) {
        while (parent[x] != x) x = parent[x] = parent[parent[x]];
        return x;
    }

    void union(int x, int y) {
        x = find(x);
        y = find(y);
        if (x == y) return;
        if (rank[x] < rank[y]) {
            int t = x;
            x = y;
            y = t;
        }
        parent[y] = x;  // lower tree goes under the higher one
        if (rank[x] == rank[y]) rank[x]++;
    }
}

public class Solution1202_SmallestStringWithSwaps_Approach1 {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (List<Integer> pair : pairs) dsu.union(pair.get(0), pair.get(1));

        int[] root = IntStream.range(0, n).map(dsu::find).toArray();  // root[i]: the root of i's group
        StringBuilder[] letters = new StringBuilder[n];  // letters[root]: the letters of its group
        for (int i = 0; i < n; i++) {
            if (letters[root[i]] == null) letters[root[i]] = new StringBuilder();
            letters[root[i]].append(s.charAt(i));
        }
        for (StringBuilder chars : letters) {
            if (chars == null) continue;
            char[] sorted = chars.toString().toCharArray();
            Arrays.sort(sorted);
            chars.setLength(0);
            chars.append(sorted).reverse();  // the smallest letter ends on top
        }
        StringBuilder result = new StringBuilder(n);
        for (int r : root) {
            StringBuilder chars = letters[r];
            result.append(chars.charAt(chars.length() - 1));
            chars.setLength(chars.length() - 1);
        }
        return result.toString();
    }
}
```

### 💡 Approach 2: 🌟 43ms | Beats 47.98% || Easy Approach || C++, Java, JavaScript, TypeScript, Python3, Go — [`Solution1202_SmallestStringWithSwaps_Approach2.java`](./Solution1202_SmallestStringWithSwaps_Approach2.java)

#### 📝 Explanation

---

**Approach**

1. Use **Union-Find** to group indices that can be connected through swaps.
2. Group the characters and their indices by their component root.
3. Sort the characters in ascending order and the indices in increasing order.
4. Place the sorted characters back into the sorted indices.
5. Return the updated string.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-with-swaps/solutions/8631356/)_

```java
import java.util.*;

public class Solution1202_SmallestStringWithSwaps_Approach2 {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> p : pairs) {
            union(parent, rank, p.get(0), p.get(1));
        }
        Map<Integer, List<Character>> chars = new HashMap<>();
        Map<Integer, List<Integer>> indices = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            chars.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
            indices.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        char[] arr = s.toCharArray();
        for (int root : chars.keySet()) {
            List<Character> ch = chars.get(root);
            List<Integer> idx = indices.get(root);
            Collections.sort(ch);
            Collections.sort(idx);
            for (int i = 0; i < ch.size(); i++) {
                arr[idx.get(i)] = ch.get(i);
            }
        }
        return new String(arr);
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }
    private void union(int[] parent, int[] rank, int x, int y) {
        int px = find(parent, x), py = find(parent, y);
        if (px == py) return;
        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }
    }
}
```

### 💡 Approach 3: 100% Beats | (C, C++, Python, Python3, Java, JS, Go, Swift, PHP, C#) — [`Solution1202_SmallestStringWithSwaps_Approach3.java`](./Solution1202_SmallestStringWithSwaps_Approach3.java)

#### 📝 Explanation

**Intuition**

In **Smallest String With Swaps**, each pair `[a, b]` lets us swap characters at indices `a` and `b` repeatedly. Because swaps are transitive, indices connected directly or indirectly form a **connected component**, and we can place any permutation of that component's characters onto that component's indices.

To get the lexicographically smallest string, every connected component should place its smallest characters at its smallest indices. Following the C solution in the editor, we use **Union-Find** to merge connected indices, link indices sharing a root into a component, sort the component's **indices** in ascending order, and use a **26-element frequency count (`charCount`)** to place characters `'a'` through `'z'` in sorted order without needing a separate character sort.

**Approach**

1. **Initialize Union-Find:** Set `parent[i] = i` for `0 <= i < n`, using path compression in `find` and merging pairs `[u, v]` in `unite`.
2. **Group indices by root:** Find `root = find(i)` for each index `i` and group indices belonging to the same component (`head`/`next` arrays in C, or root-keyed lists in higher-level languages).
3. **Sort indices and place characters via frequency counts:**
   - Collect the indices in the component and count each character `'a'`–`'z'` into a 26-bucket frequency array.
   - Sort the component's indices in ascending order.
   - Iterate `c` from `0` to `25` and write `'a' + c` into the next sorted index `charCount[c]` times.
4. **Return the resulting string.**

**Complexity**

- **Time complexity:** $O(n \log n + m \cdot \alpha(n))$, where $n$ is the string length, $m$ is the number of pairs, and $\alpha$ is the inverse Ackermann function. Sorting disjoint index groups totals at most $O(n \log n)$, and placing characters from the 26-bucket frequency array avoids extra character comparison sorts.

- **Space complexity:** $O(n)$ for Union-Find, component index grouping, and the output string, plus $O(1)$ (`26` buckets) per component for character frequency counts.

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-with-swaps/solutions/8631363/)_

```java
import java.util.*;

public class Solution1202_SmallestStringWithSwaps_Approach3 {
    private int[] parent;

    private int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    private void unite(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra != rb) parent[ra] = rb;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (List<Integer> p : pairs) {
            unite(p.get(0), p.get(1));
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }

        char[] res = s.toCharArray();
        for (List<Integer> idxs : groups.values()) {
            int[] charCount = new int[26];
            for (int idx : idxs) {
                charCount[s.charAt(idx) - 'a']++;
            }
            Collections.sort(idxs);
            int charIdx = 0;
            for (int c = 0; c < 26; c++) {
                char ch = (char) ('a' + c);
                while (charCount[c] > 0) {
                    res[idxs.get(charIdx++)] = ch;
                    charCount[c]--;
                }
            }
        }
        return new String(res);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1202_SmallestStringWithSwaps_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1202_smallest_string_with_swaps/java/Solution1202_SmallestStringWithSwaps_Approach1Test.java)
- [`Solution1202_SmallestStringWithSwaps_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1202_smallest_string_with_swaps/java/Solution1202_SmallestStringWithSwaps_Approach2Test.java)
- [`Solution1202_SmallestStringWithSwaps_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1202_smallest_string_with_swaps/java/Solution1202_SmallestStringWithSwaps_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
