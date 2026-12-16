<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2791 — Count Paths That Can Form a Palindrome in a Tree

### *Trees & Tries · Hash Table, Bit Manipulation, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2791** | 🔴 Hard | Hash Table, Bit Manipulation, Tree, Depth-First Search | [`Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1.java`](./Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1.java) · [`Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2.java`](./Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-paths-that-can-form-a-palindrome-in-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **tree** (i.e. a connected, undirected graph that has no cycles) **rooted** at node `0` consisting of `n` nodes numbered from `0` to `n - 1`. The tree is represented by a **0-indexed** array `parent` of size `n`, where `parent[i]` is the parent of node `i`. Since node `0` is the root, `parent[0] == -1`.

You are also given a string `s` of length `n`, where `s[i]` is the character assigned to the edge between `i` and `parent[i]`. `s[0]` can be ignored.

Return _the number of pairs of nodes_`(u, v)`_such that_`u < v` _and the characters assigned to edges on the path from_`u` _to_`v` _can be**rearranged** to form a **palindrome**_.

A string is a **palindrome** when it reads the same backwards as forwards.

**Example 1:**

![](./images/lc_2791_count_paths_that_can_form_a_palindrome_in_a_tree_img1.png)
    
    
    **Input:** parent = [-1,0,0,1,1,2], s = "acaabc"
    **Output:** 8
    **Explanation:** The valid pairs are:
    - All the pairs (0,1), (0,2), (1,3), (1,4) and (2,5) result in one character which is always a palindrome.
    - The pair (2,3) result in the string "aca" which is a palindrome.
    - The pair (1,5) result in the string "cac" which is a palindrome.
    - The pair (3,5) result in the string "acac" which can be rearranged into the palindrome "acca".
    

**Example 2:**
    
    
    **Input:** parent = [-1,0,0,0,0], s = "aaaaa"
    **Output:** 10
    **Explanation:** Any pair of nodes (u,v) where u < v is valid.
    

**Constraints:**

  * `n == parent.length == s.length`
  * `1 <= n <= 10^5`
  * `0 <= parent[i] <= n - 1` for all `i >= 1`
  * `parent[0] == -1`
  * `parent` represents a valid tree.
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java]  Bitmask + Prefix XOR + DFS | O(n) with explanation — [`Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1.java`](./Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1.java)

#### 📝 Explanation

**Intuition**

1.	A path can form a palindrome if:
	•	all characters have even frequency, or
	•	exactly one character has odd frequency
2.	Represent character parity using a 26-bit mask:
	•	bit i = 1 means that character appears odd number of times
	•	bit i = 0 means it appears even number of times
3.	For two nodes u and v, the path between them is valid if: mask[u] XOR mask[v] has at most one bit set.
4. Root-to-node masks let us get the path parity between any two nodes in O(1).

**Approach**

1.	Build the tree as an adjacency list, storing each edge character as a bitmask.
2.	During DFS, compute:
    mask[node] = parity mask from root to node
3.	Maintain a frequency map of masks seen so far.
4.	For each node:
	•	add count of the same mask
	•	add count of masks differing by exactly one bit
5.	Then add the current mask to the map.

We initialize the frequency map with root mask 0 so root-to-node paths are handled naturally.

**Complexity**

- Time complexity: O(26 * n) = O(n)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/count-paths-that-can-form-a-palindrome-in-a-tree/solutions/7655143/)_

```java
import java.util.*;

public class Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1 {
    public long countPalindromePaths(List<Integer> parent, String s) {
        
        if(parent == null || parent.size() == 0 || s == null) {
            return 0;
        }

        int n = parent.size();
        List<int[]>[] adjList = new ArrayList[n];
        Map<Integer, Integer> freq = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();
        int[] mask = new int[n];
        long result = 0;

        for(int i = 0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }

        for(int i = 1; i < n; i++) {
            int bit = 1 << (s.charAt(i) - 'a');
            adjList[parent.get(i)].add(new int[]{i, bit});
        }

        freq.put(0, 1); //Put mask of root node 0

        for(int[] next : adjList[0]) {
            int child = next[0];
            int bit = next[1];
            mask[child] = bit ^ mask[0];
            stack.push(child);
        }

        while(!stack.isEmpty()) {
            int node = stack.pop();
            int curMask = mask[node];

            //case 1 : all even frequencies → palindrome
            result += freq.getOrDefault(curMask, 0);

            //case 2: exactly one odd frequency → palindrome
            for(int k = 0; k < 26; k++) {
                int targetMask = curMask ^ (1 << k);
                result += freq.getOrDefault(targetMask, 0);
            }

            freq.put(curMask, freq.getOrDefault(curMask, 0) + 1);

            for(int[] next : adjList[node]) {
                int child = next[0];
                int bit = next[1];
                mask[child] = bit ^ curMask;
                stack.push(child);
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Find palindrome using bit masking and DFS — [`Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2.java`](./Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2.java)

#### 📝 Explanation

**Intuition**

The first thing to be noticed about palindromes between two nodes is, the two paths will pass through the least common ancestor. Thus a path between node u and v will pass through an lca. The other thing to note is, path from root to u and path from root to v, will pass through this lca too.
And if we see that,
path(u->lca->v) = path(root->u) + path(root->v) - 2 * path(root->lca)
From above formula, we notice that  - 2 * path(root->lca) component is cancelling out the palindrome character count by itself, so we can ignore that component.
All we can be looking is path(root->u) and path(root->v)
There are two ways to make a palindrome even and odd length.
- even length: we need to check for the equality in the bit parity
- odd length: we need to check that after flipping one bit, the equality holds.

We use 1 << s.charAt(i)-'a', using this we can get the mask
we xor this value with the existing mask along this path and this obtain the mask for the odd length of characters in the path(root->u)
If this path is seen before, that means the same mask is part of some other (root->v), thus we know we have found the palindrome.

**Approach**

1. we find the mask from the root to the node.
2. to find the data between the nodes, we check if this mask existed before, if yes, that makes it a plaindrome to exist between the last mask from the last node and this node
3. One more check will be to flip one bit and check if that mask existed before, if yes, that means we found a palindrome with odd length
4. We maintain the list of last seen masks.
5. we maintain the value for the complete count of plaindrome seen while looping over the nodes and return

**Complexity**

- Time complexity:
O(n), where n is the count of the nodes

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/count-paths-that-can-form-a-palindrome-in-a-tree/solutions/6539464/)_

```java
import java.util.*;

public class Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2 {
    public long countPalindromePaths(List<Integer> parent, String s) {
        /*
        1. we find the mask from the root to the node.
        2. to find the data between the nodes, we check if this mask existed before, 
        if yes, that makes it a plaindrome to exist between the 
        last mask from the last node and this node
        3. One more check will be to flip one bit and check if that mask existed before,
        if yes, that means we found a palindrome with odd length
        4. We maintain the list if last seen masks, and we maintain the mask!
        5. we maintain the value for the complete count of plaindrome while looping 
        over the nodes
        */
        
        List<List<Integer>> graph = createAdjList(parent);
        Map<Integer, Long> previousMaskCountMap = new HashMap<>();
        return dfs(graph, 0, 0, previousMaskCountMap, s);        
    }

    private List<List<Integer>> createAdjList(List<Integer> parent) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<parent.size();i++) {
            graph.add(new ArrayList<>());
        }
        for(int i=1;i<parent.size();i++) {
            graph.get(parent.get(i)).add(i);
        }
        return graph;
    }

    private long dfs(List<List<Integer>> graph, int i, int mask, 
        Map<Integer, Long> previousMaskCountMap, String s) {
        long r=0;

        // Update the mask on this path for this character at position i
         mask = mask ^ 1 << (s.charAt(i)-'a');
        // increament the count of palindrome fromed with this node with the 
        // previous node found
        if(previousMaskCountMap.containsKey(mask)) {
            r += previousMaskCountMap.get(mask);
        }

        // we update the number for mask
        previousMaskCountMap.put(mask, r+1);
        
        // Move the 1 to the 25th position, and loop to find the match by flipping one bit
        for(int currMask=1<<25; currMask > 0;currMask >>= 1) {
            if(previousMaskCountMap.containsKey(mask ^ currMask)) {
                r += previousMaskCountMap.get(mask ^ currMask);
            }
        }

        List<Integer> neighbours = graph.get(i);
        for(Integer neighbour: neighbours) {
            r += dfs(graph, neighbour, mask, previousMaskCountMap, s);
        }
        return r;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2791_count_paths_that_can_form_a_palindrome_in_a_tree/java/Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1Test.java)
- [`Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2791_count_paths_that_can_form_a_palindrome_in_a_tree/java/Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
