[← Back to Trees & Tries](../../README.md)

# 🧩 #3327 — Check if DFS Strings Are Palindromes (Python)

## 📖 Problem Statement

You are given a tree rooted at node 0, consisting of `n` nodes numbered from `0` to `n - 1`. The tree is represented by an array `parent` of size `n`, where `parent[i]` is the parent of node `i`. Since node 0 is the root, `parent[0] == -1`.

You are also given a string `s` of length `n`, where `s[i]` is the character assigned to node `i`.

Consider an empty string `dfsStr`, and define a recursive function `dfs(int x)` that takes a node `x` as a parameter and performs the following steps in order:

  * Iterate over each child `y` of `x` **in increasing order of their numbers** , and call `dfs(y)`.
  * Add the character `s[x]` to the end of the string `dfsStr`.



**Note** that `dfsStr` is shared across all recursive calls of `dfs`.

You need to find a boolean array `answer` of size `n`, where for each index `i` from `0` to `n - 1`, you do the following:

  * Empty the string `dfsStr` and call `dfs(i)`.
  * If the resulting string `dfsStr` is a palindrome, then set `answer[i]` to `true`. Otherwise, set `answer[i]` to `false`.



Return the array `answer`.

**Example 1:**

![](../java/images/lc_3327_check_if_dfs_strings_are_palindromes_img1.png)

**Input:** parent = [-1,0,0,1,1,2], s = "aababa"

**Output:** [true,true,false,true,true,true]

**Explanation:**

  * Calling `dfs(0)` results in the string `dfsStr = "abaaba"`, which is a palindrome.
  * Calling `dfs(1)` results in the string `dfsStr = "aba"`, which is a palindrome.
  * Calling `dfs(2)` results in the string `dfsStr = "ab"`, which is **not** a palindrome.
  * Calling `dfs(3)` results in the string `dfsStr = "a"`, which is a palindrome.
  * Calling `dfs(4)` results in the string `dfsStr = "b"`, which is a palindrome.
  * Calling `dfs(5)` results in the string `dfsStr = "a"`, which is a palindrome.



**Example 2:**

![](../java/images/lc_3327_check_if_dfs_strings_are_palindromes_img2.png)

**Input:** parent = [-1,0,0,0,0], s = "aabcb"

**Output:** [true,true,true,true,true]

**Explanation:**

Every call on `dfs(x)` results in a palindrome string.

**Constraints:**

  * `n == parent.length == s.length`
  * `1 <= n <= 10^5`
  * `0 <= parent[i] <= n - 1` for all `i >= 1`.
  * `parent[0] == -1`
  * `parent` represents a valid tree.
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3327_CheckIfDfsStringsArePalindromes_test.py`](../../../../../../test/python/trees/lc_3327_check_if_dfs_strings_are_palindromes/Solution3327_CheckIfDfsStringsArePalindromes_test.py)

### 🐍 Python 1: 🚀 [Java/C++/Python] O(N) Euler Tour Flattening + Manacher's Algorithm | Zero Hash Collisions 🌳 — [`Solution3327_CheckIfDfsStringsArePalindromes.py`](./Solution3327_CheckIfDfsStringsArePalindromes.py)

#### 📝 Explanation

**💡 Intuition**

In a post-order traversal of the tree rooted at `0`, every subtree rooted at `u` corresponds to a **contiguous substring** `[inTime[u], outTime[u]]` of the root's full DFS string!
Instead of building strings at each node ($\mathcal{O}(N^2)$), we flatten the entire tree once into `postStr` and run **Manacher's Algorithm** in $\mathcal{O}(N)$ to answer every subtree palindrome query in $\mathcal{O}(1)$!

**🛠️ Approach**

1. 🔗 **Static Adjacency List**: Insert nodes from $n - 1$ down to $1$ into a flat `head`/`next` linked list so children are naturally traversed in increasing order.
2. 🌲 **Iterative Euler Tour**: Flatten the tree into `postStr` and record `[inTime[u], outTime[u]]` for each node without recursion overhead.
3. 🔍 **Manacher's Algorithm**: Compute the palindrome radius array `p` on `#` + `postStr` + `#`.
4. ✅ **$\mathcal{O}(1)$ Subtree Check**: Subtree `u` spanning `[l, r]` is a palindrome iff `p[l + r + 1] >= r - l + 1`.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(N)$ — Linear tree traversal and Manacher's scan ($\approx 22\text{ms}$ in Java, 100%).
- 💾 **Space Complexity**: $\mathcal{O}(N)$ — Primitive arrays only.

**💻 Code (C++)**

**💻 Code (Python)**

**💻 Code (Java)**

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/check-if-dfs-strings-are-palindromes/solutions/8544063/)_

```python
class Solution3327_CheckIfDfsStringsArePalindromes:
    def findAnswer(self, parent: List[int], s: str) -> List[bool]:
        n = len(parent)
        head = [-1] * n
        nxt = [-1] * n
        for i in range(n - 1, 0, -1):
            p = parent[i]
            nxt[i] = head[p]
            head[p] = i

        in_time = [0] * n
        out_time = [0] * n
        post_str = [''] * n
        cur_edge = head[:]
        stack = [0]
        timer = 0

        while stack:
            u = stack[-1]
            v = cur_edge[u]
            if v != -1:
                cur_edge[u] = nxt[v]
                in_time[v] = timer
                stack.append(v)
            else:
                post_str[timer] = s[u]
                out_time[u] = timer
                timer += 1
                stack.pop()

        t = '#' + '#'.join(post_str) + '#'
        m = len(t)
        p = [0] * m
        c = r = 0
        for i in range(m):
            if i < r:
                p[i] = min(r - i, p[2 * c - i])
            while i + 1 + p[i] < m and i - 1 - p[i] >= 0 and t[i + 1 + p[i]] == t[i - 1 - p[i]]:
                p[i] += 1
            if i + p[i] > r:
                c, r = i, i + p[i]

        return [p[in_time[i] + out_time[i] + 1] >= out_time[i] - in_time[i] + 1 for i in range(n)]
```
