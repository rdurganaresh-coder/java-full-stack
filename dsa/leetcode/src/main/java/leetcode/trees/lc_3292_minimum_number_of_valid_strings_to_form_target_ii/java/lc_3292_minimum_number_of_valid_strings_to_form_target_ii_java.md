<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3292 — Minimum Number of Valid Strings to Form Target II

### *Trees & Tries · Array, String, Binary Search, Dynamic Programming, Greedy, Segment Tree, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3292** | 🔴 Hard | Array, String, Binary Search, Dynamic Programming, Greedy, Segment Tree, Rolling Hash, String Matching, Hash Function | [`Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1.java`](./Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1.java) · [`Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2.java`](./Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words` and a string `target`.

A string `x` is called **valid** if `x` is a prefix of **any** string in `words`.

Return the **minimum** number of **valid** strings that can be _concatenated_ to form `target`. If it is **not** possible to form `target`, return `-1`.

**Example 1:**

**Input:** words = ["abc","aaaaa","bcdef"], target = "aabcdabc"

**Output:** 3

**Explanation:**

The target string can be formed by concatenating:

  * Prefix of length 2 of `words[1]`, i.e. `"aa"`.
  * Prefix of length 3 of `words[2]`, i.e. `"bcd"`.
  * Prefix of length 3 of `words[0]`, i.e. `"abc"`.



**Example 2:**

**Input:** words = ["abababab","ab"], target = "ababaababa"

**Output:** 2

**Explanation:**

The target string can be formed by concatenating:

  * Prefix of length 5 of `words[0]`, i.e. `"ababa"`.
  * Prefix of length 5 of `words[0]`, i.e. `"ababa"`.



**Example 3:**

**Input:** words = ["abcdef"], target = "xyz"

**Output:** -1

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 5 * 10^4`
  * The input is generated such that `sum(words[i].length) <= 10^5`.
  * `words[i]` consists only of lowercase English letters.
  * `1 <= target.length <= 5 * 10^4`
  * `target` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Number of Valid Strings to Form Target — [`Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1.java`](./Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Any prefix of any word is a valid piece.
While scanning target, we’d like to know at each position j the longest valid piece that ends at j.
Then the problem becomes: cover [0..n−1] with as few intervals as possible, where each interval is a valid piece. Greedy interval covering works.

**Approach**

<!-- Describe your approach to solving the problem. -->
(i)Build a trie of all words; every node is a valid prefix. Build failure links (Aho–Corasick).
(ii)Scan target with the automaton. For each index j:
->  Move by edges/failure links.
->  The current node’s depth is the length of the longest valid prefix ending at j, store it as len[j].
(iii)  Convert to interval cover:
->For each j, any substring ending at j with length ≤ len[j] is valid, so the earliest start is start[j]=j−len[j]+1 (if len[j]=0, treat as no interval).
->Greedy: keep a pointer i to the leftmost uncovered index. Move another pointer p forward and track far = max end j with start[j] ≤ i. When you can’t extend farther (no j with start[j] ≤ i), return −1. Otherwise set i=far+1 and increment answer. Repeat until i reaches n.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-ii/solutions/7215056/)_

```java
import java.util.*;

public class Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1 {
    public int minValidStrings(String[] words,String target){
        int total=0;
        for(String w:words) total+=w.length();
        int maxNodes=total+1,alpha=26;
        int[] next=new int[maxNodes*alpha];
        int[] fail=new int[maxNodes];
        int[] depth=new int[maxNodes];
        int nodes=1; 
        for(String w:words){
            int u=0;
            for(int k=0;k<w.length();k++){
                int c=w.charAt(k)-'a';
                int idx=u*alpha+c;
                if(next[idx]==0){
                    next[idx]=nodes;
                    depth[nodes]=depth[u]+1;
                    nodes++;
                }
                u=next[idx];
            }
        }
        int[] q=new int[nodes];
        int h=0,t=0;
        for(int c=0;c<alpha;c++){
            int v=next[c];
            if(v!=0){ fail[v]=0; q[t++]=v; }
        }
        while(h<t){
            int u=q[h++];
            for(int c=0;c<alpha;c++){
                int v=next[u*alpha+c];
                if(v!=0){
                    int f=fail[u];
                    while(f>0&&next[f*alpha+c]==0) f=fail[f];
                    if(next[f*alpha+c]!=0) f=next[f*alpha+c];
                    fail[v]=f;
                    q[t++]=v;
                }
            }
        }
        int n=target.length();
        int[] len=new int[n];
        int state=0;
        for(int j=0;j<n;j++){
            int c=target.charAt(j)-'a';
            while(state>0&&next[state*alpha+c]==0) state=fail[state];
            if(next[state*alpha+c]!=0) state=next[state*alpha+c];
            else state=0;
            len[j]=depth[state];
        }
        int ans=0,i=0,p=0,far=-1;
        while(i<n){
            while(p<n && (len[p]>0 ? p-len[p]+1 : p+1) <= i){
                far=Math.max(far,p);
                p++;
            }
            if(far<i) return -1;
            i=far+1;
            ans++;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Using kmp to store all the length of prefix and then dp — [`Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2.java`](./Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2.java)

```java
import java.util.*;

public class Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2 {
    Integer[] dp;
    public int minValidStrings(String[] words, String target) {
        int n = target.length();
       dp=new Integer[target.length()];
    //    Arrays.fill(dp, Integer.MAX_VALUE);
//dp[0] = 0;

        List<List<Integer>> matches = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            matches.add(new ArrayList<>());
        }
        char[] targetChars = target.toCharArray();
        for (String word : words) {
            char[] wordChars = word.toCharArray();
            //System.out.println(words);
            int m = wordChars.length;
            int[] pi = new int[m];
            for (int i = 1, j = 0; i < m; i++) {
                while (j > 0 && wordChars[i] != wordChars[j]) {
                    j = pi[j - 1];
                }
                if (wordChars[i] == wordChars[j]) {
                    j++;
                }
                pi[i] = j;
            }

            for (int i = 0, j = 0; i < n; i++) {
                while (j > 0 && targetChars[i] != wordChars[j]) {
                    j = pi[j - 1];
                }
                if (targetChars[i] == wordChars[j]) {
                    j++;
                }
                if (j > 0) {
                    matches.get(i - j + 1).add(j);
                    if (j == m) {
                        j = pi[j - 1]; 
                    }
                }
            }
          
        }
     
        int ans=f(0,matches,words);
        if(ans>=Integer.MAX_VALUE/10)return -1;
        return ans;
    }
    public int f(int idx,List<List<Integer>> matches,String[]words){
       if(idx>=matches.size())return 0;
      if(dp[idx]!=null)return dp[idx];
        int ans=Integer.MAX_VALUE/10;
        for(int len:matches.get(idx)){
           ans=Math.min(ans,1+f(idx+len,matches,words));
        }
    //    ans=Math.min(ans,f(idx+1,matches));
        return dp[idx]=ans;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3292_minimum_number_of_valid_strings_to_form_target_ii/java/Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1Test.java)
- [`Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3292_minimum_number_of_valid_strings_to_form_target_ii/java/Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
