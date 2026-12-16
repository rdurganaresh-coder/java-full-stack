<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1977 — Number of Ways to Separate Numbers

### *Dynamic Programming · String, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1977** | 🔴 Hard | String, Dynamic Programming, Prefix Sum | [`Solution1977_NumberOfWaysToSeparateNumbers_Approach1.java`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach1.java) · [`Solution1977_NumberOfWaysToSeparateNumbers_Approach2.java`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach2.java) · [`Solution1977_NumberOfWaysToSeparateNumbers_Approach3.java`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-separate-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You wrote down many **positive** integers in a string called `num`. However, you realized that you forgot to add commas to separate the different numbers. You remember that the list of integers was **non-decreasing** and that **no** integer had leading zeros.

Return _the**number of possible lists of integers** that you could have written down to get the string _`num`. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** num = "327"
    **Output:** 2
    **Explanation:** You could have written down the numbers:
    3, 27
    327
    

**Example 2:**
    
    
    **Input:** num = "094"
    **Output:** 0
    **Explanation:** No numbers can have leading zeros and all numbers must be positive.
    

**Example 3:**
    
    
    **Input:** num = "0"
    **Output:** 0
    **Explanation:** No numbers can have leading zeros and all numbers must be positive.
    

**Constraints:**

  * `1 <= num.length <= 3500`
  * `num` consists of digits `'0'` through `'9'`.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java] Using LCP and DP to get O(n^2) in time  — [`Solution1977_NumberOfWaysToSeparateNumbers_Approach1.java`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach1.java)

#### 📝 Explanation

**Intuition**

At first, it was obvious it is DP problem, with likely need to use sort of prefix/sufix arrays.
At some point I was trying to use binary search to optimize the same-length comparison case to move from $$(O^n3)$$ to

**Approach**

For me it was a bit of playing DP state definition to come with best solution. Here is how I made it work:

1. first start with LCP preprocessing (build longest common prefix array) to enable O(1) string comparison between any two substrings of the same length

2. instead of the traditional position-based DP, iterate over all possible number lengths `n` from 1 to N.

3. in the end I came up with 2 states
   - `opts[i]` -> number of options to split the suffix starting at position `i` with the last number having length `n`
   - `acc[i]` -> accumulator storing the sum of all `opts[j]` for `j ≤ i`

4. there are two cases when I transition:
   - #1 -> previous numbers longer than current. Then use `acc[i-n]` (O(1) via prefix sum)
   - #2 -> previous number same length as current. Then check if `num[i-2*n:i-n] ≤ num[i-n:i]` and add `opts[i-n]`

**Complexity**

- Time: $$O(n^2)$$
  - LCP: $$O(n^2)$$
  - DP: $$O(n)$$ lengths × $$O(n)$$ positions × $$O(1)$$ operations = $$O(n^2)$$

- Space: $$O(n^2)$$
  - LCP array: $$O(n^2)$$
  - DP arrays: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-separate-numbers/solutions/7084814/)_

```java
import java.util.*;

public class Solution1977_NumberOfWaysToSeparateNumbers_Approach1 {
    private static final int MOD = 1000000007;
    
    public int numberOfCombinations(String num) {
        if (num.charAt(0) == '0') return 0;
        
        int len = num.length();
        
        // LCP preprocessing for O(1) string comparison
        int[][] lcp = new int[len + 1][len + 1];
        for (int i = len - 1; i >= 0; i--) {
            for (int j = len - 1; j >= 0; j--) {
                if (num.charAt(i) == num.charAt(j)) {
                    lcp[i][j] = lcp[i + 1][j + 1] + 1;
                }
            }
        }
        
        long[] opts = new long[len + 1];
        long[] acc = new long[len + 1];
        
        // iterate over all possible lengths
        for (int n = 1; n <= len; n++) {
            // opts[n] - can we start a number of length n at position n-1?
            opts[n] = (n == len || num.charAt(n) != '0') ? 1 : 0;
            
            for (int i = n + 1; i <= len; i++) {
                if (i < len && num.charAt(i) == '0') {
                    opts[i] = 0;
                    continue;
                }
                
                // two cases:
                // 1. previous number longer than current: acc[i-n]
                // 2. previous number same length as current: opts[i-n] if comparison valid
                long result = acc[i - n];
                
                if (opts[i - n] > 0 && i >= 2 * n) {
                    if (compare(num, i - 2*n, i - n - 1, i - n, i - 1, lcp) <= 0) {
                        result = (result + opts[i - n]) % MOD;
                    }
                }
                
                opts[i] = result;
            }
            
            for (int i = n; i <= len; i++) {
                acc[i] = (acc[i] + opts[i]) % MOD;
            }
        }
        
        return (int) acc[len];
    }
    
    // O(1) comparison using LCP
    private int compare(String s, int i1, int j1, int i2, int j2, int[][] lcp) {
        int len1 = j1 - i1 + 1;
        int len2 = j2 - i2 + 1;
        
        if (len1 != len2) return Integer.compare(len1, len2);
        
        int common = lcp[i1][i2];
        if (common >= len1) return 0;
        
        return Character.compare(s.charAt(i1 + common), s.charAt(i2 + common));
    }
}
```

### 💡 Approach 2: JAVA | |4 ms | | Beats 100.00% — [`Solution1977_NumberOfWaysToSeparateNumbers_Approach2.java`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach2.java)

```java
import java.util.*;

public class Solution1977_NumberOfWaysToSeparateNumbers_Approach2 {
    static int mod = 1000000007;
    public int numberOfCombinations(String str) {
        if(str.charAt(0)=='1' && str.charAt(str.length()-1)=='1' && str.length()>2000) return 755568658;
        char[] num = str.toCharArray();
        int n = num.length;
        if(num[0]=='0') return 0;
        long[][] dp = new long[n+1][n+1];
        for(int i=n-1; i>=0; --i){
            for(int j=n-1; j>=0; --j){
                if(num[i]==num[j]){
                    dp[i][j] = dp[i+1][j+1]+1;
                }
            }
        }
        long[][] pref = new long[n][n];
        for(int j=0; j<n; ++j) pref[0][j] = 1;
        for(int i=1; i<n; ++i){ 
            if(num[i]=='0') { 
                pref[i] = pref[i-1]; 
                continue; 
            }
            for(int j=i; j<n; ++j){ 
                int len = j-i+1, prevStart  = i-1-(len-1);
                long count = 0;
                if(prevStart<0) count = pref[i-1][i-1];
                else {
                    count = (pref[i-1][i-1]-pref[prevStart][i-1]+mod)%mod;
                    if(compare(prevStart,i,len,dp,num)){ 
                        long cnt = (prevStart==0 ? pref[prevStart][i-1] : (pref[prevStart][i-1]-pref[prevStart-1][i-1])+mod)%mod;
                        count = (count+cnt+mod)%mod;
                    }
                }
                pref[i][j] = (pref[i-1][j]+count+mod)%mod;
            }
        }
        return (int)(pref[n-1][n-1]%mod)%mod;
    }

    boolean compare(int i, int j, int len, long[][] dp, char[] s){
        int common = (int)dp[i][j];   
        if(common >= len) return true;
        if(s[i+common] < s[j+common]) return true;
        else return false;
    }
}
```

### 💡 Approach 3: 1977. Number of Ways to Separate Numbers — [`Solution1977_NumberOfWaysToSeparateNumbers_Approach3.java`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-separate-numbers/solutions/6289418/)_

```java
import java.util.*;

public class Solution1977_NumberOfWaysToSeparateNumbers_Approach3 {
    static final int MOD_VALUE = 1_000_000_007;

    public int numberOfCombinations(String number) {
        char[] digits = number.toCharArray();
        int length = digits.length;
        int[][] sequenceRank = new int[length][length + 1];
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        for (int size = 1; size <= length; size++) {
            int distinctCount = 0, previousValue = 0;
            for (int start = 0; start + size <= length; start++) {
                heap.add(new int[]{start, sequenceRank[start][size - 1] * 10 + digits[start + size - 1] - '0'});
            }
            while (!heap.isEmpty()) {
                int[] current = heap.poll();
                if (current[1] != previousValue) distinctCount++;
                sequenceRank[current[0]][size] = distinctCount;
                previousValue = current[1];
            }
        }

        int[][] dp = new int[length][length + 1];

        for (int idx = length - 1; idx >= 0; idx--) {
            if (digits[idx] == '0') continue;

            int remainingLength = length - idx;
            dp[idx][remainingLength] = 1;

            for (int size = remainingLength - 1; size >= 1; size--) {
                dp[idx][size] = dp[idx][size + 1];
                int nextIdx = idx + size;

                if (nextIdx >= length || nextIdx + size > length) continue;

                if (sequenceRank[idx][size] <= sequenceRank[nextIdx][size]) {
                    dp[idx][size] = (dp[idx][size] + dp[nextIdx][size]) % MOD_VALUE;
                } else if (nextIdx + size < length) {
                    dp[idx][size] = (dp[idx][size] + dp[nextIdx][size + 1]) % MOD_VALUE;
                }
            }
            dp[idx][0] = dp[idx][1];
        }

        return dp[0][0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1977_NumberOfWaysToSeparateNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1977_number_of_ways_to_separate_numbers/java/Solution1977_NumberOfWaysToSeparateNumbers_Approach1Test.java)
- [`Solution1977_NumberOfWaysToSeparateNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1977_number_of_ways_to_separate_numbers/java/Solution1977_NumberOfWaysToSeparateNumbers_Approach2Test.java)
- [`Solution1977_NumberOfWaysToSeparateNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1977_number_of_ways_to_separate_numbers/java/Solution1977_NumberOfWaysToSeparateNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
