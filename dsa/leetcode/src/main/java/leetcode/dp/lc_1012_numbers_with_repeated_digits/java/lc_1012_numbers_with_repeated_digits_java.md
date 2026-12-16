<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1012 — Numbers With Repeated Digits

### *Dynamic Programming · Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1012** | 🔴 Hard | Math, Dynamic Programming | [`Solution1012_NumbersWithRepeatedDigits_Approach1.java`](./Solution1012_NumbersWithRepeatedDigits_Approach1.java) · [`Solution1012_NumbersWithRepeatedDigits_Approach2.java`](./Solution1012_NumbersWithRepeatedDigits_Approach2.java) | [Open Problem](https://leetcode.com/problems/numbers-with-repeated-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the number of positive integers in the range_`[1, n]`_that have**at least one** repeated digit_.

**Example 1:**
    
    
    **Input:** n = 20
    **Output:** 1
    **Explanation:** The only positive number (<= 20) with at least 1 repeated digit is 11.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** 10
    **Explanation:** The positive numbers (<= 100) with atleast 1 repeated digit are 11, 22, 33, 44, 55, 66, 77, 88, 99, and 100.
    

**Example 3:**
    
    
    **Input:** n = 1000
    **Output:** 262
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 👍 Combinatorial more optimal than DP 👍 — [`Solution1012_NumbersWithRepeatedDigits_Approach1.java`](./Solution1012_NumbersWithRepeatedDigits_Approach1.java)

#### 📝 Explanation

**Complexity**

**Combinatorial**

- Time: $O(D^2)$ due to nested loops over digits
- Space: $O(1)$ extra

**Digit DP**

- Time: $O(D \times 2^D)$, where $D \le 10$, digits in $n$
- Space: $O(D \times 2^D)$ for memo

_Explanation source: [original post](https://leetcode.com/problems/numbers-with-repeated-digits/solutions/6711934/)_

```java
import java.util.*;

public class Solution1012_NumbersWithRepeatedDigits_Approach1 {
    public int numDupDigitsAtMostN(int n) {
        String s = Integer.toString(n);
        int k = s.length();
        
        // permutations helper
        final java.util.function.BiFunction<Integer,Integer,Integer> perm = (m, r) -> {
            int res = 1;
            for (int i = 0; i < r; i++) res *= (m - i);
            return res;
        };
        
        int countUnique = 0;
        for (int len = 1; len < k; len++) {
            countUnique += 9 * perm.apply(9, len - 1);
        }
        boolean[] seen = new boolean[10];
        boolean duplicate = false;
        for (int i = 0; i < k; i++) {
            int d = s.charAt(i) - '0';
            for (int x = (i == 0 ? 1 : 0); x < d; x++) {
                if (!seen[x]) {
                    countUnique += perm.apply(9 - i, k - i - 1);
                }
            }
            if (seen[d]) {
                duplicate = true;
                break;
            }
            seen[d] = true;
        }
        if (!duplicate) countUnique++;
        return n - countUnique;
    }
}
```

### 💡 Approach 2: Digit DP + Bitmask Solution — [`Solution1012_NumbersWithRepeatedDigits_Approach2.java`](./Solution1012_NumbersWithRepeatedDigits_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Instead of counting numbers that contain repeated digits directly, we use the complement approach. Every number in the range from 1 to n either has all distinct digits or has at least one repeated digit, so we first count how many numbers have no repeated digits and subtract this from the total n.

To count numbers with all distinct digits that are less than or equal to n, we use Digit DP. We build the number digit by digit and maintain a bitmask to track which digits have already been used; if a digit is already present in the mask, that choice is skipped to avoid repetition. The tight flag ensures the constructed number never exceeds n, and handling leading zeros allows counting numbers with fewer digits correctly without treating zero as a used digit. The DP counts valid numbers from 0 to n, so we subtract one to exclude 0, and finally subtract this value from n to get the count of numbers that contain at least one repeated digit.

**Approach**

<!-- Describe your approach to solving the problem. -->
We use Digit DP to count numbers less than or equal to n that have all distinct digits.
The DP state is defined as dp(idx, tight, mask), where idx is the current digit index, tight indicates whether the number built so far is still restricted by n, and mask is a bitmask representing which digits have already been used.

At each position, we try all digits that are allowed by the tight condition. If the number has not started yet (leading zeros), we move to the next position without updating the mask. Otherwise, we only choose a digit if it has not appeared before, and update the mask accordingly. The tight flag is updated based on whether the chosen digit matches the corresponding digit of n.

The base case occurs when idx reaches the length of the number, in which case we return 1 to count a valid number. The DP counts all valid numbers in the range from 0 to n with distinct digits, so we subtract one to exclude 0, and finally subtract this count from n to get the number of integers that contain at least one repeated digit.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
The DP state consists of the digit index, the tight flag, and a bitmask of used digits. There are at most len(n) positions, 2 tight states, and 2^10 possible masks. For each state, we try at most 10 digits. Therefore, the overall time complexity is
O(len(n) × 2 × 2¹⁰ × 10), which is small and efficient for the given constraints.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The DP memoization table stores all states defined by the digit index, tight flag, and mask. Hence, the space complexity is
O(len(n) × 2 × 2¹⁰), which easily fits within memory limits.

_Explanation source: [original post](https://leetcode.com/problems/numbers-with-repeated-digits/solutions/7415105/)_

```java
import java.util.*;

public class Solution1012_NumbersWithRepeatedDigits_Approach2 {
    public int f(int idx,String s,boolean tight,int mask,int[][][]dp){
        int n=s.length();
        if(idx==n){
            return 1;
        }
        if(dp[idx][tight ? 1 : 0][mask]!=-1)
            return dp[idx][tight ? 1 : 0][mask];

        int maxi= (tight==true ? s.charAt(idx)-'0' : 9);
        int ans=0;

        for(int i=0;i<=maxi;i++){
            if(mask==0 && i==0){
                boolean new_tight = (tight && i==maxi);
                ans+=f(idx+1,s,new_tight,0,dp);
            }
            else{
                if((mask & (1<<i))==0){
                    boolean new_tight=false; 
                    if(tight==true && i==maxi)new_tight=true;
                    int new_mask = mask | (1<<i);
                    ans+=f(idx+1,s,new_tight,new_mask,dp);
                }
            }
        }

        dp[idx][tight ? 1 : 0][mask]=ans;
        return ans;
    }
    
    public int numDupDigitsAtMostN(int n) {
        String s=String.valueOf(n);
        int sz=s.length();
        int[][][]dp=new int[sz+1][2][1<<10];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        int cnt=f(0,s,true,0,dp);
        int tot=n;
        return tot-(cnt-1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1012_NumbersWithRepeatedDigits_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1012_numbers_with_repeated_digits/java/Solution1012_NumbersWithRepeatedDigits_Approach1Test.java)
- [`Solution1012_NumbersWithRepeatedDigits_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1012_numbers_with_repeated_digits/java/Solution1012_NumbersWithRepeatedDigits_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
