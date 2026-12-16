<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1278 — Palindrome Partitioning III

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1278** | 🔴 Hard | String, Dynamic Programming | [`Solution1278_PalindromePartitioningIii_Approach1.java`](./Solution1278_PalindromePartitioningIii_Approach1.java) · [`Solution1278_PalindromePartitioningIii_Approach2.java`](./Solution1278_PalindromePartitioningIii_Approach2.java) | [Open Problem](https://leetcode.com/problems/palindrome-partitioning-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` containing lowercase letters and an integer `k`. You need to :

  * First, change some characters of `s` to other lowercase English letters.
  * Then divide `s` into `k` non-empty disjoint substrings such that each substring is a palindrome.



Return _the minimal number of characters that you need to change to divide the string_.

**Example 1:**
    
    
    **Input:** s = "abc", k = 2
    **Output:** 1
    **Explanation:** You can split the string into "ab" and "c", and change 1 character in "ab" to make it palindrome.
    

**Example 2:**
    
    
    **Input:** s = "aabbc", k = 3
    **Output:** 0
    **Explanation:** You can split the string into "aa", "bb" and "c", all of them are palindrome.

**Example 3:**
    
    
    **Input:** s = "leetcode", k = 8
    **Output:** 0
    

**Constraints:**

  * `1 <= k <= s.length <= 100`.
  * `s` only contains lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 7/10/26 - DP + Memoization — [`Solution1278_PalindromePartitioningIii_Approach1.java`](./Solution1278_PalindromePartitioningIii_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/palindrome-partitioning-iii/solutions/8560363/)_

```java
import java.util.*;

// INTUITION:
//
// We need to do two things:
// 1. Split the string into exactly k non-empty parts.
// 2. Make every part a palindrome with minimum character changes.
//
// The important observation is:
//
// For any substring s[l...r], we can calculate how many characters
// need to be changed to make it a palindrome.
//
// Example:
// "abc"
// Compare a with c -> different -> 1 change.
// The middle character does not matter.
// So cost("abc") = 1.
//
//
//
// DP STATE:
//
// dp[i][s][k]
//
// means:
//
// We are currently at index i.
// The current palindrome/subarray started at index s.
// We still need to create k partitions.
//
// The state stores the minimum number of changes needed
// from this situation onward.
//
//
// WHY DO WE NEED BOTH i AND s?
//
// i = where we are currently considering making a split.
// s = where the current substring started.
//
// So the current substring is:
//
// s ... i
//
// When we decide to split at i:
//
// The substring s...i becomes one partition.
// Then the next partition starts at i + 1.
//
//
//
// AT EVERY INDEX, WE HAVE TWO CHOICES:
//
// Choice 1: DON'T SPLIT
//
// Move i forward:
//
// i -> i + 1
//
// The current partition becomes:
//
// s ... i+1
//
// We haven't created a new partition yet,
// so k stays the same.
//
//
//
// Choice 2: SPLIT
//
// Make the current substring:
//
// s ... i
//
// into one partition.
//
// Its cost is:
//
// minPalindrome(s, i)
//
// Then start the next partition at:
//
// i + 1
//
// Since we have created one partition,
// the number of partitions still needed decreases:
//
// k -> k - 1
//
// So:
//
// split cost
// = cost of making s...i a palindrome
//   + cost of solving the remaining suffix
//
//
//
// WHY DOES minPalindrome WORK?
//
// A palindrome compares characters from both ends:
//
// s[l] with s[r]
// s[l+1] with s[r-1]
// ...
//
// Whenever the two characters are different,
// one of them must be changed.
//
// Therefore:
//
// number of mismatched pairs
// = minimum number of changes needed
//
// Example:
//
// "abcda"
//
// a == a       -> 0 changes
// b != d       -> 1 change
// c             -> middle, ignore
//
// cost = 1
//
//
//
// BASE CASE 1:
//
// if k < 1
//
// We cannot create a valid partition anymore.
//
// So return MAX.
//
// This represents an impossible state.
//
//
//
// BASE CASE 2:
//
// When i reaches the last character:
//
// i == n - 1
//
// There is no room to continue splitting.
//
// The only possibility is that the remaining substring
// s...i becomes the final partition.
//
// Therefore:
//
// If k == 1:
//
//     make s...i a palindrome
//
// Otherwise:
//
//     impossible
//
//
//
// WHY k == 1 AT THE END?
//
// Suppose we are at the last character and:
//
// k = 1
//
// Perfect.
// The remaining substring can become the final partition.
//
// But if:
//
// k > 1
//
// We still need more partitions,
// but there are no characters left to create them.
//
// So the state is impossible.
//
//
//
// THE MAIN RECURRENCE:
//
// We calculate two possibilities:
//
// 1. Don't split here:
//
//    helper(i + 1, s, k)
//
//
//
// 2. Split here:
//
//    minPalindrome(s, i)
//    + helper(i + 1, i + 1, k - 1)
//
//
//
// Then take:
//
// min(don't split, split)
//
//
//
// WHY MEMOIZATION?
//
// The same (i, s, k) state can be reached through many
// different sequences of previous split decisions.
//
// Without memoization, we would repeatedly solve the same state.
//
// dp[i][s][k] stores the answer once we calculate it.
//
// So the next time we encounter the same state,
// we immediately return the stored answer.
//
//
//
// SIMPLE WAY TO VISUALIZE:
//
// Suppose:
//
// s = "abcba"
// k = 2
//
// We start with:
//
// i = 0
// s = 0
// k = 2
//
// We keep extending the first partition:
//
// "a"
// "ab"
// "abc"
// "abcb"
// "abcba"
//
// At every position we ask:
//
// "Should I end the first partition here?"
//
// If YES:
//
// The current substring becomes partition 1.
//
// Then:
//
// Start = i + 1
// k = k - 1
//
// And recursively solve the rest.
//
//
//
// THE WHOLE DP IS BASICALLY:
//
// "At every position, decide whether to put a partition
// boundary here or continue the current partition."
//
// For every possible boundary,
// calculate the cost of making the resulting substring
// a palindrome.
//
// Finally choose the set of boundaries with minimum total cost.
//
//
//
// ONE IMPORTANT DETAIL:
//
// The substring cost is calculated only when we choose to split.
//
// So:
//
// minPalindrome(s, i)
//
// means:
//
// "If I end my current partition at i,
// how many changes are required to make this partition a palindrome?"
//
//
//
// COMPLEXITY:
//
// Number of states:
//
// O(n² * k)
//
// because we have:
//
// i -> O(n)
// s -> O(n)
// k -> O(k)
//
// For each state, minPalindrome() can take O(n)
// in the worst case.
//
// Therefore this implementation is:
//
// Time: O(n³ * k)
// Space: O(n² * k)
//
// The DP itself has O(n² * k) states,
// but calculating the palindrome cost inside each state
// adds the extra O(n) factor.
//
//
//
// CORE IDEA TO REMEMBER:
//
// This is a "partition DP".
//
// At every index:
//
//     DON'T SPLIT
//         OR
//     SPLIT HERE
//
// If we split:
//
//     cost of current substring becoming palindrome
//     +
//     answer for the remaining substring
//
// Then take the minimum.
//
// That is the entire logic behind the solution.
public class Solution1278_PalindromePartitioningIii_Approach1 {
    int MAX = 1_000_000_000;
    Integer dp[][][];
    public int palindromePartition(String s, int k) {
        char ch[] = s.toCharArray();
        int n = ch.length;

        dp = new Integer[n][n][k+1];

        return helper(ch,n,0,0,k);
    }

    private int helper(char ch[],int n,int i,int s,int k){
        if(k < 1)
            return MAX;
        
        if(dp[i][s][k] != null)
            return dp[i][s][k];

        int t = 0 , nT = 0;

        if(i == n-1){
            dp[i][s][k] = MAX;
            if(k == 1)
                dp[i][s][k] = minPalindrome(ch,i,s);
            return dp[i][s][k];
        }

        t = helper(ch,n,i+1,s,k);
        nT = minPalindrome(ch,i,s) + helper(ch,n,i+1,i+1,k-1);

        return dp[i][s][k] = Math.min(t,nT);
    }

    private int minPalindrome(char ch[],int r,int l){
        int res = 0;

        while(l <= r){
            if(ch[l] != ch[r])
                res++;
            l++;
            r--;
        }

        return res;
    }
}
```

### 💡 Approach 2: Palindrome Partitioning III using Recursion + Memoization (Top-Down DP) — [`Solution1278_PalindromePartitioningIii_Approach2.java`](./Solution1278_PalindromePartitioningIii_Approach2.java)

#### 📝 Explanation

One of the best question of DP i solved till now , on starting it seems that every variable is dyanamic but on solving first it will give u TLE because you are doing with recusrion then when u add memo into it
it will surely work perfectly, i personally learn alot from this , will recommend you to solve PP-I && PP-II first then jump into this
---

**🏷️ **Title**

**Palindrome Partitioning III using Recursion + Memoization (Top-Down DP)**

---

**🧠 Intuition**

The problem asks us to split a string into `k` non-empty parts such that every part is a palindrome after performing the minimum number of character changes.

My first thought was:

* Try **all possible ways to place cuts** in the string
* For each substring formed, calculate how many characters must be changed to make it a palindrome
* Among all valid `k`-part partitions, pick the one with **minimum total cost**

This naturally leads to a **recursive solution**, where at each step we decide the end of the current partition and let recursion handle the rest.

---

**🚀 Approach**

The solution uses **top-down dynamic programming (recursion + memoization)** with two helper components:

**1️⃣ Palindrome Cost (`subCost`)**

* `subCost(i, j)` returns the minimum number of changes needed to make `s[i..j]` a palindrome.
* We compare characters at both ends:

  * If equal → no cost, move inward
  * If different → 1 change + inward cost
* Results are memoized in `pal[i][j]` to avoid recomputation.

**2️⃣ Recursive Partitioning (`f`)**

* `f(idx, k)` returns the minimum cost to partition substring `s[idx..n-1]` into `k` palindromic parts.
* Base cases:

  * If remaining characters are fewer than `k` → impossible
  * If `k == 1` → make the whole remaining substring a palindrome
* Otherwise:

  * Try all possible cuts starting at `idx`
  * For each cut, add:

    * cost of current substring
    * cost of recursively partitioning the rest
* Memoize results in `dp[idx][k]`.

This ensures all overlapping subproblems are solved only once.

---

**⏱️ Complexity**

* **Time Complexity:**
  [
  O(n^2 \cdot k)
  ]

  * `O(n^2)` for palindrome cost states
  * `O(n·k)` DP states, each trying up to `n` cuts

* **Space Complexity:**
  [
  O(n^2 + n \cdot k)
  ]

  * `pal[][]` for palindrome costs
  * `dp[][]` for memoized partition results

---

**💻 Code**

---

**🔥 Final Note**

This solution **stays true to the brute-force intuition** but optimizes it using memoization to meet the constraints.
It’s clean, recursive, and very **interview-friendly**.

If you want, I can also:

* Rewrite this in **bottom-up DP**
* Add **inline comments** for LeetCode discussion
* Create a **1-minute interview explanation**

Just say 👍

_Explanation source: [original post](https://leetcode.com/problems/palindrome-partitioning-iii/solutions/7481664/)_

```java
import java.util.*;

public class Solution1278_PalindromePartitioningIii_Approach2 {
    private int subCost(String s,int i,int j,int[][]dp, int[][]pal){
        if(i>=j){
            return 0;
        }
        if(pal[i][j]!=-1){
            return pal[i][j];
        }
        if(s.charAt(i)==s.charAt(j)){
             pal[i][j]=subCost(s,i+1,j-1,dp,pal);
        }
        else{
             pal[i][j]=1+subCost(s,i+1,j-1,dp,pal);
        }
        return pal[i][j];
    }

    private int f(String s,int idx,int k, int[][]dp, int[][]pal){
        int n=s.length();

        if(n-idx < k){
            return Integer.MAX_VALUE;
        }
        if(k==1){
            return subCost(s,idx,n-1,dp,pal);
        }
        if(dp[idx][k]!=-1){
            return dp[idx][k];
        }

        int ans=Integer.MAX_VALUE;
        for(int i=idx;i<=n-k;i++){
            int curr=subCost(s,idx,i,dp,pal);
            int next=f(s,i+1,k-1,dp,pal);
            if(next!=Integer.MAX_VALUE){
                ans=Math.min(ans,curr+next);
            }
        }
        return dp[idx][k]=ans;
    }

    public int palindromePartition(String s, int k) {
        int n=s.length();

        int[][] pal=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(pal[i],-1);
        }

        int[][] dp=new int[n][k+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return f(s,0,k,dp,pal);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1278_PalindromePartitioningIii_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1278_palindrome_partitioning_iii/java/Solution1278_PalindromePartitioningIii_Approach1Test.java)
- [`Solution1278_PalindromePartitioningIii_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1278_palindrome_partitioning_iii/java/Solution1278_PalindromePartitioningIii_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
