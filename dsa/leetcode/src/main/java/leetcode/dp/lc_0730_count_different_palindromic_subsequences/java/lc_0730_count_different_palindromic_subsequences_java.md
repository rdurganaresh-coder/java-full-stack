<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #730 — Count Different Palindromic Subsequences

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#730** | 🔴 Hard | String, Dynamic Programming | [`Solution0730_CountDifferentPalindromicSubsequences_Approach1.java`](./Solution0730_CountDifferentPalindromicSubsequences_Approach1.java) · [`Solution0730_CountDifferentPalindromicSubsequences_Approach2.java`](./Solution0730_CountDifferentPalindromicSubsequences_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-different-palindromic-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string s, return _the number of different non-empty palindromic subsequences in_ `s`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A subsequence of a string is obtained by deleting zero or more characters from the string.

A sequence is palindromic if it is equal to the sequence reversed.

Two sequences `a_1, a_2, ...` and `b_1, b_2, ...` are different if there is some `i` for which `a_i != b_i`.

**Example 1:**
    
    
    **Input:** s = "bccb"
    **Output:** 6
    **Explanation:** The 6 different non-empty palindromic subsequences are 'b', 'c', 'bb', 'cc', 'bcb', 'bccb'.
    Note that 'bcb' is counted only once, even though it occurs twice.
    

**Example 2:**
    
    
    **Input:** s = "abcdabcdabcdabcdabcdabcdabcdabcddcbadcbadcbadcbadcbadcbadcbadcba"
    **Output:** 104860361
    **Explanation:** There are 3104860382 different non-empty palindromic subsequences, which is 104860361 modulo 10^9 + 7.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'a'`, `'b'`, `'c'`, or `'d'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% — [`Solution0730_CountDifferentPalindromicSubsequences_Approach1.java`](./Solution0730_CountDifferentPalindromicSubsequences_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-different-palindromic-subsequences/solutions/8524229/)_

```java
import java.util.*;

public class Solution0730_CountDifferentPalindromicSubsequences_Approach1 {
    public int countPalindromicSubsequences(String s) {
        int n = s.length();
        int[][] prefix = new int[n][4];//1-based
        Arrays.fill(prefix[0],-1);
        prefix[0][s.charAt(0)-'a'] = 0;
        for(int i=1;i<n;i++){
            int ch = s.charAt(i)-'a';
            for(int j=0;j<4;j++){
                if(j==ch){
                    prefix[i][j] = i;
                }else{
                    prefix[i][j] = prefix[i-1][j];
                }
            }
        }
        int[][] suffix = new int[n+1][4];//0-based
        Arrays.fill(suffix[n],n);
        for(int i=n-1;i>=0;i--){
            int ch = s.charAt(i)-'a';
            for(int j=0;j<4;j++){
                if(j==ch){
                    suffix[i][j] = i;
                }else{
                    suffix[i][j] = suffix[i+1][j];
                }
            }
        }
        Long[][] dp =new Long[n][n];
        return (int)memo(0,n-1,s,prefix,suffix,dp,n);
    }
    long mod = (long)1e9+7;
    public long memo(int i,int j,String s,int[][] pref,int[][] suff,Long[][] dp,int n){
        if(i>j) return 0;
        if(dp[i][j]!=null) return dp[i][j];
        long cnt = 0;
        for(int ch = 0;ch<4;ch++){
            int next = suff[i][ch];
            int prev = pref[j][ch];
            if(next<=j){
                cnt++;
            }
            if(next!=n && prev!=-1 && next<prev){
                cnt = (cnt+1+memo(next+1,prev-1,s,pref,suff,dp,n))%mod;
            }
        }
        return dp[i][j] = cnt;
    }
}
```

### 💡 Approach 2: Java 2D DP Intuitive Solution | 53ms solution — [`Solution0730_CountDifferentPalindromicSubsequences_Approach2.java`](./Solution0730_CountDifferentPalindromicSubsequences_Approach2.java)

#### 📝 Explanation

**Intuition**

When I first read the problem, my brain went:

“Oh, palindromic subsequences? That’s gotta be DP.”

But then: “Wait, not just count… distinct ones. Uh oh, duplicates!”

So I started small:

If the substring is length 1 → easy, each single char is a palindrome.

If the substring is length 2:

If chars differ → just the two singles.

If chars same → "a", "aa".

That already gave me a clue: when the ends are equal, new palindromes appear.

**Approach**

dp[i][j] = number of distinct palindromic subsequences in substring s[i..j].

1. When ends differ (s[i] != s[j])

Palindromes can come from s[i+1..j] or s[i..j-1].

But the overlap (s[i+1..j-1]) gets counted twice, so subtract it.

dp[i][j] = dp[i+1][j] + dp[i][j-1] - dp[i+1][j-1]

2. When ends are same (s[i] == s[j] = a)

Now we focus on palindromes formed with a.

Look inside (i+1, j-1) and check for more a’s:

No other a inside
→ We can add "a" and "aa".

Exactly one a inside
→ We can add only "aaa".

Two or more a inside
→ Everything inside is already counted, but wrapping introduces duplicates.
→ So we do 2 * dp[i+1][j-1] - dp[l+1][r-1] where l, r are first & last inner a.

So the mental picture is:

Case 1 → add a, aa

Case 2 → add aaa

Case 3 → adjust for duplicates

3. Modulo & negatives

Take everything mod 1e9+7 and fix negatives.

**Complexity**

- Time complexity:
O(n^2)

- Space complexity:
O(n^2)

_Explanation source: [original post](https://leetcode.com/problems/count-different-palindromic-subsequences/solutions/7197818/)_

```java
import java.util.*;

public class Solution0730_CountDifferentPalindromicSubsequences_Approach2 {
    public int countPalindromicSubsequences(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        int MOD = 1000000007;

        for (int i = 0; i < n; i++) dp[i][i] = 1;

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = (dp[i+1][j] + dp[i][j-1] - dp[i+1][j-1]) % MOD;
                } else {
                    int l = i + 1, r = j - 1;
                    while (l <= r && s.charAt(l) != s.charAt(i)) l++;
                    while (l <= r && s.charAt(r) != s.charAt(j)) r--;

                    if (l > r) { 
                        dp[i][j] = (2 * dp[i+1][j-1] + 2) % MOD;
                    } else if (l == r) { 
                        dp[i][j] = (2 * dp[i+1][j-1] + 1) % MOD;
                    } else { 
                        dp[i][j] = (2 * dp[i+1][j-1] - dp[l+1][r-1]) % MOD;
                    }
                }
                if (dp[i][j] < 0) dp[i][j] += MOD;
            }
        }

        return dp[0][n-1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0730_CountDifferentPalindromicSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0730_count_different_palindromic_subsequences/java/Solution0730_CountDifferentPalindromicSubsequences_Approach1Test.java)
- [`Solution0730_CountDifferentPalindromicSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0730_count_different_palindromic_subsequences/java/Solution0730_CountDifferentPalindromicSubsequences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
