<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1061 — Lexicographically Smallest Equivalent String

### *Strings · String, Union-Find*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1061** | 🟡 Medium | String, Union-Find | [`Solution1061_LexicographicallySmallestEquivalentString_Approach1.java`](./Solution1061_LexicographicallySmallestEquivalentString_Approach1.java) · [`Solution1061_LexicographicallySmallestEquivalentString_Approach2.java`](./Solution1061_LexicographicallySmallestEquivalentString_Approach2.java) · [`Solution1061_LexicographicallySmallestEquivalentString_Approach3.java`](./Solution1061_LexicographicallySmallestEquivalentString_Approach3.java) | [Open Problem](https://leetcode.com/problems/lexicographically-smallest-equivalent-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings of the same length `s1` and `s2` and a string `baseStr`.

We say `s1[i]` and `s2[i]` are equivalent characters.

  * For example, if `s1 = "abc"` and `s2 = "cde"`, then we have `'a' == 'c'`, `'b' == 'd'`, and `'c' == 'e'`.



Equivalent characters follow the usual rules of any equivalence relation:

  * **Reflexivity:** `'a' == 'a'`.
  * **Symmetry:** `'a' == 'b'` implies `'b' == 'a'`.
  * **Transitivity:** `'a' == 'b'` and `'b' == 'c'` implies `'a' == 'c'`.



For example, given the equivalency information from `s1 = "abc"` and `s2 = "cde"`, `"acd"` and `"aab"` are equivalent strings of `baseStr = "eed"`, and `"aab"` is the lexicographically smallest equivalent string of `baseStr`.

Return _the lexicographically smallest equivalent string of_`baseStr` _by using the equivalency information from_`s1` _and_`s2`.

**Example 1:**
    
    
    **Input:** s1 = "parker", s2 = "morris", baseStr = "parser"
    **Output:** "makkek"
    **Explanation:** Based on the equivalency information in s1 and s2, we can group their characters as [m,p], [a,o], [k,r,s], [e,i].
    The characters in each group are equivalent and sorted in lexicographical order.
    So the answer is "makkek".
    

**Example 2:**
    
    
    **Input:** s1 = "hello", s2 = "world", baseStr = "hold"
    **Output:** "hdld"
    **Explanation:** Based on the equivalency information in s1 and s2, we can group their characters as [h,w], [d,e,o], [l,r].
    So only the second letter 'o' in baseStr is changed to 'd', the answer is "hdld".
    

**Example 3:**
    
    
    **Input:** s1 = "leetcode", s2 = "programs", baseStr = "sourcecode"
    **Output:** "aauaaaaada"
    **Explanation:** We group the equivalent characters in s1 and s2 as [a,o,e,r,s,c], [l,p], [g,t] and [d,m], thus all letters in baseStr except 'u' and 'd' are transformed to 'a', the answer is "aauaaaaada".
    

**Constraints:**

  * `1 <= s1.length, s2.length, baseStr <= 1000`
  * `s1.length == s2.length`
  * `s1`, `s2`, and `baseStr` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: CPP / JAVA / PYTHON ||🫅DFS ||😊100% beats ||👍easy to understand  — [`Solution1061_LexicographicallySmallestEquivalentString_Approach1.java`](./Solution1061_LexicographicallySmallestEquivalentString_Approach1.java)

#### 📝 Explanation

**🫅FOR CPP🫅**

**💡 Intuition**

When characters are considered equivalent (e.g., `a = b` and `b = c`), you can think of them as nodes in a graph where each character is connected to its equivalents.
To find the smallest lexicographical representation of a character in a group, you can perform **DFS** to discover all connected characters and return the smallest among them.

---

**🛠️ Approach**

1. **Build the Graph:**
   - Treat each equivalence (like `s1[i] = s2[i]`) as an undirected edge between two characters.
   - Use an adjacency list `adj` to store these edges.

2. **DFS Traversal:**
   - For each character in `baseStr`, run a DFS to find all characters in the same equivalence group.
   - Among those characters, select the **lexicographically smallest character**.

3. **Construct the Result:**
   - Replace each character in `baseStr` with its smallest equivalent character obtained from the DFS traversal.
   - Append it to the result string.

---

**⏱️ Complexity**

- **Time Complexity:**
  $$O(N + M \cdot 26)$$
  Where:
  - \( N \) = length of `s1` / `s2` (for building the graph)
  - \( M \) = length of `baseStr`
  - Each DFS runs at most 26 steps (for each letter)

- **Space Complexity:**
  $$O(26 + N)$$
  For adjacency list and visited array.

---

**✅ Code (C++)**

---
**🫅FOR JAVA🫅**

**💡 Intuition**

Characters are said to be equivalent if they appear at the same index in `s1` and `s2`. So we can treat this as a graph where each character is a node and an edge connects two equivalent characters.

To build the smallest equivalent string from `baseStr`, for each character, find the lexicographically smallest character in its equivalence group.

---

**🛠️ Approach**

1. Build an undirected graph using characters from `s1` and `s2`.
2. For each character in `baseStr`, perform DFS to find all characters connected to it.
3. Among the connected characters, select the smallest lexicographical character.
4. Replace the character in `baseStr` with this smallest character and build the result.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(N + M \cdot 26)$$
  - \(N\) = Length of `s1` / `s2`
  - \(M\) = Length of `baseStr`

- **Space Complexity:** $$O(26 + N)$$
  For the adjacency list and visited array.

---

**✅ Java Code**

---
**🫅FOR PYTHON🫅**

**💡 Intuition**

We treat each equivalence (`s1[i] = s2[i]`) as a connection in an undirected graph. For each character in `baseStr`, we want to find the smallest lexicographically equivalent character using DFS traversal on this graph.

---

**🛠️ Approach**

1. Construct an adjacency list using characters from `s1` and `s2`.
2. For each character in `baseStr`, perform DFS to explore its entire equivalence class.
3. Track the lexicographically smallest character in each DFS traversal and use it to build the result string.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(N + M \cdot 26)$$
  - \(N\) = length of `s1`/`s2`
  - \(M\) = length of `baseStr`

- **Space Complexity:** $$O(26 + N)$$
  For adjacency list and visited set.

---

**✅ Python Code**

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-equivalent-string/solutions/6812060/)_

```java
import java.util.*;

public class Solution1061_LexicographicallySmallestEquivalentString_Approach1 {
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        Map<Character, List<Character>> adj = new HashMap<>();
        int n = s1.length();

        // Build the adjacency list
        for (int i = 0; i < n; i++) {
            char u = s1.charAt(i);
            char v = s2.charAt(i);

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        StringBuilder result = new StringBuilder();

        for (char ch : baseStr.toCharArray()) {
            boolean[] visited = new boolean[26];
            char minChar = dfs(adj, ch, visited);
            result.append(minChar);
        }

        return result.toString();
    }

    private char dfs(Map<Character, List<Character>> adj, char ch, boolean[] visited) {
        visited[ch - 'a'] = true;
        char minChar = ch;

        for (char neighbor : adj.getOrDefault(ch, new ArrayList<>())) {
            if (!visited[neighbor - 'a']) {
                char candidate = dfs(adj, neighbor, visited);
                if (candidate < minChar) {
                    minChar = candidate;
                }
            }
        }

        return minChar;
    }
}
```

### 💡 Approach 2: ✔️ Easiest Solution & Detail Explanation ✔️ | 🔥 0 MS 🔥 | 🌟 O(N + M) 🌟 | 🔥 DSU + Compression 🔥 — [`Solution1061_LexicographicallySmallestEquivalentString_Approach2.java`](./Solution1061_LexicographicallySmallestEquivalentString_Approach2.java)

#### 📝 Explanation

---

---

---

**💡 Intuition**

This problem is about replacing each `character` in a `baseStr` with the **smallest lexicographically equivalent** `character`, based on equivalences between `characters` in `s1` and `s2`. If `s1[i] == 'a'` and `s2[i] == 'b'`, then `a` and `b` are considered equivalent, and so are all **characters transitively connected to them** e.g., `'a' = 'b'`, `'b' = 'c'` implies `'a' = 'c'`. We must group all such **characters and assign each group the smallest character in it**. Then, when transforming `baseStr`, each `character` is replaced with the smallest `character` in its equivalence group. To do this efficiently, we use the **Union-Find** `Disjoint Set Union`, DSU technique, which allows grouping **characters and finding the smallest equivalent with nearly constant time operations**.

**📜🔢 Approach**

`Step 1` **Initialize**

- Create a parent `array` of size `26` for letters `a` to `z`, where each character is initially its own **parent** i.e., not grouped with any other.

`Step 2` **Define find(x)**

- This function finds the `root` representative of the character `x`

`Step 3` **Define union(x, y)**

- This function **merges two groups** represented by `x` and `y`.
- Always attach the higher `character` to the lower one so the smallest `character` becomes the group's **representative**.

`Step 4` **Build equivalence groups**

- For each pair `s1[i], s2[i]`
    - call `union()` on their `indices` to **mark them as equivalent**.

`Step 5` **Transform baseStr**

- For each character in `baseStr`
    - use `find()` to get the **smallest character in its equivalence group**, and build the `result` string.

**⏳📊 Complexity**

- Time complexity  : $$O(N + M)$$
- Space complexity : $$O(1)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-equivalent-string/solutions/6812177/)_

```java
import java.util.*;

public class Solution1061_LexicographicallySmallestEquivalentString_Approach2 
{
    int[] parent = new int[26];
    public String smallestEquivalentString(String s1, String s2, String baseStr) 
    {
        // Step 1: Initialize parent array
        for (int i = 0; i < 26; i++) 
        {
            parent[i] = i;
        }

        // Step 4: Build equivalence groups
        for (int i = 0; i < s1.length(); i++) 
        {
            union(s1.charAt(i) - 'a', s2.charAt(i) - 'a');
        }

        // Step 5: Transform baseStr
        StringBuilder result = new StringBuilder();
        for (char ch : baseStr.toCharArray()) 
        {
            result.append((char)(find(ch - 'a') + 'a'));
        }

        return result.toString();
    }

    // Step 2: Find with path compression
    private int find(int x) 
    {
        if (parent[x] != x) 
        {
            parent[x] = find(parent[x]);
        }
        
        return parent[x];
    }

    // Step 3: Union with lexicographical priority
    private void union(int x, int y) 
    {
        int px = find(x), py = find(y);
        if (px == py)
        {
            return;
        }

        if (px < py) 
        {
            parent[py] = px;
        } 
        else 
        {
            parent[px] = py;
        }
    }
}
```

### 💡 Approach 3: Beats 100% with BFS & DFS Clean Approach || Very Easy Explained + illustration + video — [`Solution1061_LexicographicallySmallestEquivalentString_Approach3.java`](./Solution1061_LexicographicallySmallestEquivalentString_Approach3.java)

#### 📝 Explanation

**Video Explanation**

**Video Notes**

**Short Explanation**

🔹 Step 1: Build the Graph of Equivalences
We first create an adjacency list for all 26 lowercase letters. For each pair of characters (s1[i], s2[i]), we create an undirected edge between the two corresponding nodes. This helps us group characters that are directly or indirectly equivalent.

🔹 Step 2: Use DFS to Find Connected Components
We perform DFS on each unvisited character. All characters visited during a single DFS call belong to the same connected component. We collect these characters into a group.

🔹 Step 3: Find the Smallest Character in the Group
Once we have the full group, we identify the smallest character (lexicographically) in that group. This will act as the representative character for every node in the group.

🔹 Step 4: Assign Representative to All Members of the Group
We store the smallest character as the representative for each node in the group using a rep array.

🔹 Step 5: Build the Final Transformed String
Now, we construct the result by going through each character in baseStr. If the character has a representative in rep, we use it; otherwise, we use the original character.

🔹 DFS Function Used in Step 2
This helper function performs the actual traversal and grouping of connected characters.

**Complexity**

- Time complexity: O((M + N) + 26)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N + 26)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-equivalent-string/solutions/6812452/)_

```java
import java.util.*;

public class Solution1061_LexicographicallySmallestEquivalentString_Approach3 {
    public void dfs(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> group) {
        visited[node] = true;
        group.add(node);
        for (int nei : adj.get(node)) {
            if (!visited[nei]) {
                dfs(nei, adj, visited, group);
            }
        }
    }

    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 26; i++) adj.add(new ArrayList<>());

        // Step 1: Build graph
        for (int i = 0; i < s1.length(); i++) {
            int u = s1.charAt(i) - 'a';
            int v = s2.charAt(i) - 'a';
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[26];
        char[] rep = new char[26];

        // Step 2: Find connected components
        for (int i = 0; i < 26; i++) {
            if (!visited[i]) {
                List<Integer> group = new ArrayList<>();
                dfs(i, adj, visited, group);

                char minChar = 'z';
                for (int idx : group) {
                    minChar = (char)Math.min(minChar, (char)(idx + 'a'));
                }

                for (int idx : group) {
                    rep[idx] = minChar;
                }
            }
        }

        // Step 3: Build result
        StringBuilder res = new StringBuilder();
        for (char ch : baseStr.toCharArray()) {
            res.append(rep[ch - 'a'] == 0 ? ch : rep[ch - 'a']);
        }

        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1061_LexicographicallySmallestEquivalentString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1061_lexicographically_smallest_equivalent_string/java/Solution1061_LexicographicallySmallestEquivalentString_Approach1Test.java)
- [`Solution1061_LexicographicallySmallestEquivalentString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1061_lexicographically_smallest_equivalent_string/java/Solution1061_LexicographicallySmallestEquivalentString_Approach2Test.java)
- [`Solution1061_LexicographicallySmallestEquivalentString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1061_lexicographically_smallest_equivalent_string/java/Solution1061_LexicographicallySmallestEquivalentString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
