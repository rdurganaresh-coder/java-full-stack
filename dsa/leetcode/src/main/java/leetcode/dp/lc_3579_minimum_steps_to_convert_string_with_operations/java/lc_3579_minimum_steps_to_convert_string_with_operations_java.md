<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3579 — Minimum Steps to Convert String with Operations

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3579** | 🔴 Hard | String, Dynamic Programming | [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach1.java`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach1.java) · [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach2.java`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach2.java) · [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach3.java`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings, `word1` and `word2`, of equal length. You need to transform `word1` into `word2`.

For this, divide `word1` into one or more **contiguous substrings**. For each substring `substr` you can perform the following operations:

  1. **Replace:** Replace the character at any one index of `substr` with another lowercase English letter.

  2. **Swap:** Swap any two characters in `substr`.

  3. **Reverse Substring:** Reverse `substr`.




Each of these counts as **one** operation and each character of each substring can be used in each type of operation at most once (i.e. no single index may be involved in more than one replace, one swap, or one reverse).

Return the **minimum number of operations** required to transform `word1` into `word2`.

**Example 1:**

**Input:** word1 = "abcdf", word2 = "dacbe"

**Output:** 4

**Explanation:**

Divide `word1` into `"ab"`, `"c"`, and `"df"`. The operations are:

  * For the substring `"ab"`, 
    * Perform operation of type 3 on `"ab" -> "ba"`.
    * Perform operation of type 1 on `"ba" -> "da"`.
  * For the substring `"c"` do no operations.
  * For the substring `"df"`, 
    * Perform operation of type 1 on `"df" -> "bf"`.
    * Perform operation of type 1 on `"bf" -> "be"`.



**Example 2:**

**Input:** word1 = "abceded", word2 = "baecfef"

**Output:** 4

**Explanation:**

Divide `word1` into `"ab"`, `"ce"`, and `"ded"`. The operations are:

  * For the substring `"ab"`, 
    * Perform operation of type 2 on `"ab" -> "ba"`.
  * For the substring `"ce"`, 
    * Perform operation of type 2 on `"ce" -> "ec"`.
  * For the substring `"ded"`, 
    * Perform operation of type 1 on `"ded" -> "fed"`.
    * Perform operation of type 1 on `"fed" -> "fef"`.



**Example 3:**

**Input:** word1 = "abcdef", word2 = "fedabc"

**Output:** 2

**Explanation:**

Divide `word1` into `"abcdef"`. The operations are:

  * For the substring `"abcdef"`, 
    * Perform operation of type 3 on `"abcdef" -> "fedcba"`.
    * Perform operation of type 2 on `"fedcba" -> "fedabc"`.



**Constraints:**

  * `1 <= word1.length == word2.length <= 100`
  * `word1` and `word2` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beat || 2D DP || Recursion + Memo || DP + Greedy || O(n^3) — [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach1.java`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach1.java)

#### 📝 Explanation

`CPP`

🧠 INTUITION BEHIND THE APPROACH

We are given two strings of equal length, `word1` and `word2`, and we need to **transform `word1` into `word2`** with **minimum operations** using:
- ✅ Replace any character in a substring.
- 🔄 Swap any two characters in a substring.
- 🔁 Reverse the entire substring.

⚡️ The trick is to split `word1` into **contiguous substrings** and perform the minimum number of operations on each such substring to convert it to the corresponding part in `word2`.

---

🔍 CORE IDEA

We use **Dynamic Programming** with 2 choices at every step:
1. **Don't include current `j` index** in the current substring (i.e. skip expanding and check next `j+1`)
2. **End current substring at `j`** and calculate the minimum operations required to convert `word1[i...j]` → `word2[i...j]` using 3 operations greedily.

Then move to the next substring starting at `j+1`.

---

**🧮 Function Explanation**

**🔧 `mininumOpr(arr1, arr2, i, j, isReversed)`**

Greedily calculates minimum operations needed to convert a substring from `arr1[i...j]` to `arr2[i...j]` or its reverse.

✅ **If reverse is allowed**, we simulate reversal first (`idx` and `mul` help simulate forward/reverse).

🧠 We use a 2D array `freqOfMismatched[26][26]` to **track mismatched pairs**.
- When we find a mismatch `(wanted, got)` at current index:
  - If we already had `(got, wanted)` stored earlier → implies a **swap opportunity** ✅. So we **cancel** that mismatch.
  - Else, we store the mismatch and **count it as 1 replace operation**.

🚀 If `isReversed` = true, add `+1` operation upfront.

**✨ Why greedy?**

Greedy works here because:
- If we can **swap two chars** to bring both in correct places, that's optimal! 🔄
- Otherwise, we must replace the char (no better option).

Example:

---

**🔁 `solve(i, j)`**

We use top-down recursion with memoization:

🧠 We try to expand the current substring till index `j`, and then **either stop expanding** or **cut it here** and process `i...j`.

---

**📊 Time & Space Complexity**

- `solve(i, j)` is called for `n^2` combinations (i.e. `O(n^2)` DP states)
- `mininumOpr()` runs in `O(n)` time per call due to looping from `i` to `j`
- Overall time complexity: **O(n³)** in worst case
- Space complexity: **O(n²)** for DP

---

**🧪 Example Walkthrough**

Input:

Split: "ab" + "c" + "df"

Operations:
- "ab" → reverse → "ba", replace → "da" (2 ops)
- "c" → no operation needed (0 ops)
- "df" → replace 'd' → 'b', replace 'f' → 'e' (2 ops)
Total = ✅ **4 operations**

---

📌 This solution efficiently balances optimal substring splitting using DP and greedy in-place conversion using swaps and replacements.

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Tabulation(bottom-up)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/solutions/6822712/)_

```java
import java.util.*;

public class Solution3579_MinimumStepsToConvertStringWithOperations_Approach1 {
    static public int minOperations(String word1, String word2) {
        char[] arr1 = word1.toCharArray();
        char[] arr2 = word2.toCharArray();
        int n = arr1.length;
        Integer[][] dp = new Integer[n][n];
        int ans = solve(0, 0, arr1, arr2, n, dp);
        return ans;
    }

    static int solve(int i, int j, char[] arr1, char[] arr2, int n, Integer[][] dp) {
        if (i >= n) return 0;
        if (j >= n) return 100000;

        if (dp[i][j] != null) return dp[i][j];

        int startSubstr = 0, dontStartSubstr = 0;
        dontStartSubstr = solve(i, j + 1, arr1, arr2, n, dp);
        startSubstr = Math.min(mininumOpr(arr1, arr2, i, j, false), mininumOpr(arr1, arr2, i, j, true)) + solve(j + 1, j + 1, arr1, arr2, n, dp);
        return dp[i][j] = Math.min(startSubstr, dontStartSubstr);
    }

    static int mininumOpr(char[] arr1, char[] arr2, int i, int j, boolean isReversed) {
        int operations = (isReversed ? 1 : 0), x = i, y = 0, n = arr1.length, idx = (isReversed ? j : i), mul = (isReversed ? -1 : 1);
        int[][] freqOfMismatched = new int[26][26];
        for (int k = i; k <= j; k++) {
            if (arr1[x] != arr2[idx]) {
                char wanted = arr1[x], got = arr2[idx];
                if (freqOfMismatched[got - 'a'][wanted - 'a'] > 0) {
                    freqOfMismatched[got - 'a'][wanted - 'a']--;
                } else {
                    freqOfMismatched[wanted - 'a'][got - 'a']++;
                    operations++;
                }
            }
            x++;
            idx = idx + 1 * mul;
        }
        return operations;
    }

}
```

### 💡 Approach 2: DP | n^3 | Java — [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach2.java`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach2.java)

#### 📝 Explanation

**Intuition**

For all the possible substring partition, calculate minimum operations

**Approach**

Generate possible substring in partition

// Operation 1
Calculate the minimum operations needed to convert one substring to another. Keeping word1 same or reversing it

// Opearatiron 2 or 3
Optimally count swaps required between mismatched character pairs. Remaining character will be replace

**Complexity**

- Time complexity:
O(n^3)

_Explanation source: [original post](https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/solutions/6821986/)_

```java
import java.util.*;

public class Solution3579_MinimumStepsToConvertStringWithOperations_Approach2 {
    public int minOperations(String word1, String word2) {
        int dp[]=new int[word1.length()];
        Arrays.fill(dp,-1);
        return fn(0,word1,word2,dp);
    }
    int fn(int ind,String word1,String word2,int dp[]){
        if(ind==word1.length()){
            return 0;
        }
        if(dp[ind]!=-1){
            return dp[ind];
        }
        int ans=Integer.MAX_VALUE;
        StringBuilder sb=new StringBuilder();
        StringBuilder sb2=new StringBuilder();
        for(int i=ind;i<word1.length();i++){
            sb.append(word1.charAt(i));
            sb2.append(word2.charAt(i));
            ans=Math.min(ans,minOper(sb.toString(),sb2.toString())+fn(i+1,word1,word2,dp));
        }
        return dp[ind]=ans;
    }
    int minOper(String word1,String word2){
        String reverse=new StringBuilder(word1).reverse().toString();
        return Math.min(minOperAfterreverse(word1,word2),1+minOperAfterreverse(reverse,word2));
    }
    int minOperAfterreverse(String word1,String word2){
        Map<String,Integer> mp=new HashMap<>();
        int ans=0;
        for(int i=0;i<word1.length();i++){
            if(word1.charAt(i)!=word2.charAt(i)){
                String s=word1.charAt(i)+""+word2.charAt(i);
                if(mp.containsKey(s)){
                    ans++;
                    int val=mp.get(s);
                    if(val==1){
                        mp.remove(s);
                    }
                    else{
                        mp.put(s,val-1);
                    }
                }
                else{
                    s=word2.charAt(i)+""+word1.charAt(i);
                    mp.put(s,mp.getOrDefault(s,0)+1);
                }
            }
        }
        for(int val:mp.values()){
            ans+=val;
        }
        return ans;
    }
}
```

### 💡 Approach 3: [Java] bottom-up 1D DP — [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach3.java`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Try every possible substring

**Complexity**

- Time complexity: $$O(n^3)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/solutions/7061116/)_

```java
import java.util.*;

public class Solution3579_MinimumStepsToConvertStringWithOperations_Approach3 {
    public int minOperations(String word1, String word2) {
        char[] cs = word1.toCharArray(), ct = word2.toCharArray();
        int n = cs.length;
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; ++i) {
            dp[i] = Integer.MAX_VALUE;
            for (int j = 1; j <= i; ++j) {
                int normal = compute(cs, ct, j - 1, i - 1, false);
                int reverse = compute(cs, ct, j - 1, i - 1, true) + 1;                
                dp[i] = Math.min(dp[i], dp[j - 1] + Math.min(normal, reverse));
            }
        }
        return dp[n];
    }
    private int compute(char[] cs, char[] ct, int start, int end, boolean reverse) {
        int[][] swap = new int[26][26];
        int cost = 0;
        for (int i = reverse ? end : start, step = reverse ? -1 : 1; start <= end; start++, i += step) {
            if (cs[i] == ct[start]) continue;
            int a = cs[i] - 'a', b = ct[start] - 'a';
            if (0 < swap[b][a]) swap[b][a]--;
            else {
                swap[a][b]++;
                cost++;
            }
        }
        return cost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3579_minimum_steps_to_convert_string_with_operations/java/Solution3579_MinimumStepsToConvertStringWithOperations_Approach1Test.java)
- [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3579_minimum_steps_to_convert_string_with_operations/java/Solution3579_MinimumStepsToConvertStringWithOperations_Approach2Test.java)
- [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3579_minimum_steps_to_convert_string_with_operations/java/Solution3579_MinimumStepsToConvertStringWithOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
