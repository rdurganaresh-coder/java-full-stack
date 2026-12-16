<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3327 — Check if DFS Strings Are Palindromes

### *Trees & Tries · Array, Hash Table, String, Tree, Depth-First Search, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3327** | 🔴 Hard | Array, Hash Table, String, Tree, Depth-First Search, Hash Function | [`Solution3327_CheckIfDfsStringsArePalindromes_Approach1.java`](./Solution3327_CheckIfDfsStringsArePalindromes_Approach1.java) · [`Solution3327_CheckIfDfsStringsArePalindromes_Approach2.java`](./Solution3327_CheckIfDfsStringsArePalindromes_Approach2.java) | [Open Problem](https://leetcode.com/problems/check-if-dfs-strings-are-palindromes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_3327_check_if_dfs_strings_are_palindromes_img1.png)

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

![](./images/lc_3327_check_if_dfs_strings_are_palindromes_img2.png)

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

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java/C++/Python] O(N) Euler Tour Flattening + Manacher's Algorithm | Zero Hash Collisions 🌳 — [`Solution3327_CheckIfDfsStringsArePalindromes_Approach1.java`](./Solution3327_CheckIfDfsStringsArePalindromes_Approach1.java)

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

```java
import java.util.*;

public class Solution3327_CheckIfDfsStringsArePalindromes_Approach1 {
    public boolean[] findAnswer(int[] parent, String s) {
        int n = parent.length;
        int[] head = new int[n], next = new int[n];
        Arrays.fill(head, -1);
        for (int i = n - 1; i >= 1; i--) {
            next[i] = head[parent[i]];
            head[parent[i]] = i;
        }

        int[] inTime = new int[n], outTime = new int[n], stack = new int[n], curEdge = head.clone();
        char[] postStr = new char[n];
        int timer = 0, top = 0;

        while (top >= 0) {
            int u = stack[top], v = curEdge[u];
            if (v != -1) {
                curEdge[u] = next[v];
                inTime[v] = timer;
                stack[++top] = v;
            } else {
                postStr[timer] = s.charAt(u);
                outTime[u] = timer++;
                top--;
            }
        }

        int m = 2 * n + 1;
        char[] t = new char[m];
        for (int i = 0; i < n; i++) { t[2 * i] = '#'; t[2 * i + 1] = postStr[i]; }
        t[2 * n] = '#';

        int[] p = new int[m];
        for (int i = 0, c = 0, r = 0; i < m; i++) {
            if (i < r) p[i] = Math.min(r - i, p[2 * c - i]);
            while (i + 1 + p[i] < m && i - 1 - p[i] >= 0 && t[i + 1 + p[i]] == t[i - 1 - p[i]]) p[i]++;
            if (i + p[i] > r) { c = i; r = i + p[i]; }
        }

        boolean[] ans = new boolean[n];
        for (int i = 0; i < n; i++) {
            int l = inTime[i], r = outTime[i];
            ans[i] = (p[l + r + 1] >= r - l + 1);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Constant time to check is palind in any range using RobinKarb Double Hashing. — [`Solution3327_CheckIfDfsStringsArePalindromes_Approach2.java`](./Solution3327_CheckIfDfsStringsArePalindromes_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Do postorder travel, store size of each subtree rooted at any node, then only task is check is the string palind or not for any range.
For that use robin karp method.

To solve this problem, we need to determine for each node in a tree whether the DFS string of its subtree forms a palindrome. The DFS string is obtained by performing a post-order traversal of the subtree and concatenating the characters of the nodes.

**Approach**

<!-- Describe your approach to solving the problem. -->
1) Tree Construction: Build the tree from the given parent array.

2) Post-order Traversal: Perform a post-order traversal to compute:
2.a) The size of each subtree
2.b) The post-order sequence of characters

3) Mapping from node index to its position in the post-order sequence

4) Double Hashing: Use double hashing with two different moduli and bases to efficiently check if substrings are palindromes in constant time.

5) Palindrome Check: For each node, extract the substring corresponding to its subtree from the post-order sequence and check if it's a palindrome using the precomputed forward and reverse hashes.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-dfs-strings-are-palindromes/solutions/7231706/)_

```java
import java.util.*;

public class Solution3327_CheckIfDfsStringsArePalindromes_Approach2 {

    ArrayList<Integer> graph[];
    int size[];
    char postval[];
    int maparr[];
    int idx;

    long mod1=1000000007;
    long mod2=1000000033;

    int pow26[];
    int pow27[];

    int hash1[];
    int hash2[];

    int revhash1[];
    int revhash2[];

    public boolean[] findAnswer(int[] par, String s) {
        int n=par.length;

        graph=new ArrayList[n];
        size=new int[n];
        maparr=new int[n];
        postval=new char[n];

        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }

        for(int i=1;i<n;i++){
            graph[par[i]].add(i);
        }

        helper(s,0);

        pow26=new int[n];
        pow27=new int[n];

        hash1=new int[n];
        hash2=new int[n];

        revhash1=new int[n];
        revhash2=new int[n];

        initPow(pow26,26l,mod1);
        initPow(pow27,27l,mod2);

        initHash(hash1,pow26,mod1,n);
        initHash(hash2,pow27,mod2,n);

        initHashRev(revhash1,pow26,mod1,n);
        initHashRev(revhash2,pow27,mod2,n);

        boolean ans[]=new boolean[n];
        for(int src=0;src<n;src++){
            ans[src]=isPalind(maparr[src]-size[src]+1,maparr[src],n);
        }
        return ans;
    }
    public int helper(String s,int src){
        size[src]++;
        for(int neigh:graph[src]){
            size[src]=size[src]+helper(s,neigh);
        }

        postval[idx]=s.charAt(src);
        maparr[src]=idx++;

        return size[src];
    }
    public void initPow(int pow[],long base,long mod){
        pow[0]=1;
        for(int i=1;i<pow.length;i++){
            pow[i]=(int)((mod+pow[i-1]*base*1l)%mod);
        }
    }
    public void initHash(int hash[],int pow[],long mod,int n){
        hash[0]=postval[0]-'a'+1;

        long p;
        for(int i=1;i<n;i++){
            hash[i]=(int)((mod+hash[i-1]*1l+(postval[i]-'a'+1)*1l*pow[i]%mod)%mod);
            
        }    
    }
    public void initHashRev(int revhash[],int pow[],long mod,int n){
        revhash[n-1]=postval[n-1]-'a'+1;

        long p;
        for(int i=n-2;i>=0;i--){
            revhash[i]=(int)((mod+revhash[i+1]*1l+(postval[i]-'a'+1)*1l*pow[n-i-1]%mod)%mod);
        }
    }
    public boolean isPalind(int left,int right,int n){
        if(left==right)
        return true;

        int h1=(int)(((mod1+hash1[right]*1l%mod1)-(left-1>=0?hash1[left-1]*1l%mod1:mod1))%mod1);
        int h2=(int)(((mod2+hash2[right]*1l%mod2)-(left-1>=0?hash2[left-1]*1l%mod2:mod2))%mod2);

        h1=(int)((h1*1l*pow26[n-1-left])%mod1);
        h2=(int)((h2*1l*pow27[n-1-left])%mod2);

        
        int revh1=(int)(((mod1+revhash1[left]*1l%mod1)-(right+1<n?revhash1[right+1]*1l%mod1:mod1))%mod1);
        int revh2=(int)(((mod2+revhash2[left]*1l%mod2)-(right+1<n?revhash2[right+1]*1l%mod2:mod2))%mod2);

        revh1=(int)((revh1*1l*pow26[right])%mod1);
        revh2=(int)((revh2*1l*pow27[right])%mod2);

        return h1==revh1&&h2==revh2;
    }
    
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3327_CheckIfDfsStringsArePalindromes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3327_check_if_dfs_strings_are_palindromes/java/Solution3327_CheckIfDfsStringsArePalindromes_Approach1Test.java)
- [`Solution3327_CheckIfDfsStringsArePalindromes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3327_check_if_dfs_strings_are_palindromes/java/Solution3327_CheckIfDfsStringsArePalindromes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
