<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2719 — Count of Integers

### *Dynamic Programming · Math, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2719** | 🔴 Hard | Math, String, Dynamic Programming | [`Solution2719_CountOfIntegers_Approach1.java`](./Solution2719_CountOfIntegers_Approach1.java) · [`Solution2719_CountOfIntegers_Approach2.java`](./Solution2719_CountOfIntegers_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-of-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two numeric strings `num1` and `num2` and two integers `max_sum` and `min_sum`. We denote an integer `x` to be _good_ if:

  * `num1 <= x <= num2`
  * `min_sum <= digit_sum(x) <= max_sum`.



Return _the number of good integers_. Since the answer may be large, return it modulo `10^9 + 7`.

Note that `digit_sum(x)` denotes the sum of the digits of `x`.

**Example 1:**
    
    
    **Input:** num1 = "1", num2 = "12", min_sum = 1, max_sum = 8
    **Output:** 11
    **Explanation:** There are 11 integers whose sum of digits lies between 1 and 8 are 1,2,3,4,5,6,7,8,10,11, and 12. Thus, we return 11.
    

**Example 2:**
    
    
    **Input:** num1 = "1", num2 = "5", min_sum = 1, max_sum = 5
    **Output:** 5
    **Explanation:** The 5 integers whose sum of digits lies between 1 and 5 are 1,2,3,4, and 5. Thus, we return 5.
    

**Constraints:**

  * `1 <= num1 <= num2 <= 10^22`
  * `1 <= min_sum <= max_sum <= 400`

---

## ☕ Java Solutions

### 💡 Approach 1: Recursion + DP || Simple Solution || Easy to Understand — [`Solution2719_CountOfIntegers_Approach1.java`](./Solution2719_CountOfIntegers_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-of-integers/solutions/7578617/)_

```java
import java.util.*;

public class Solution2719_CountOfIntegers_Approach1 {
    long[][][] dp;
    int n;
    String s;
    int max;
    int min;
    int mod = 1000000007;

    public long func(int ind, int tight, int sum) {
        if(ind == s.length()) {
            if(sum <= max) return 1;
            return 0;
        }

        if(dp[ind][tight][sum] != -1) return dp[ind][tight][sum];

        int lim = ((tight == 1) ? (s.charAt(ind)-'0') : 9);
        long ans = 0;

        for(int i=0; i<=lim; i++) {
            int ntight = ((tight == 1) && i == lim) ? 1 : 0;
            ans = (ans + func(ind+1, ntight, sum+i)) % mod;
        }

        return dp[ind][tight][sum] = ans;
    }


String minusOne(String s) {
    StringBuilder sb = new StringBuilder(s);
    int i = sb.length() - 1;

    while(i >= 0 && sb.charAt(i) == '0') {
        sb.setCharAt(i, '9');
        i--;
    }

    if(i >= 0) {
        sb.setCharAt(i, (char)(sb.charAt(i) - 1));
    }

    // remove leading zeros
    while(sb.length() > 1 && sb.charAt(0) == '0') {
        sb.deleteCharAt(0);
    }

    return sb.toString();
}

    public int count(String num1, String num2, int min_sum, int max_sum) {
        s = num2;
        n = s.length();

        dp = new long[n][2][401];
        for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = max_sum;
        long ans1 = func(0, 1, 0);

        for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = min_sum - 1;
        ans1 = (ans1 - func(0 ,1, 0) + mod) % mod;

        s = minusOne(num1);
        n = s.length();

        for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = max_sum;
        long ans2 = func(0, 1, 0);

       for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = min_sum - 1;
        ans2 = (ans2 - func(0 ,1, 0) + mod) % mod;

        return (int)(ans1 - ans2  + mod) % mod;
    }
}
```

### 💡 Approach 2: Digit DP + Memoization | Position + Tight + Digit Sum State | O(L × MaxSum × 10) — [`Solution2719_CountOfIntegers_Approach2.java`](./Solution2719_CountOfIntegers_Approach2.java)

#### 📝 Explanation

**Intuition**

Instead of counting valid integers directly in the range `[num1, num2]`, compute the count of valid integers from `0` to a given bound using Digit DP. The required answer is obtained by subtracting the count for `num1 - 1` from the count for `num2`.

While constructing a number digit by digit, the only additional information needed is the current digit sum. Once all digits are processed, we simply check whether the digit sum lies within the required range.

**Approach**

1. Implement a helper function `count(num)` that counts valid integers in the range `[0, num]`.
2. Convert `num1` to `num1 - 1` using string subtraction to support very large numbers.
3. Use Digit DP with the state `(position, tight, currentSum)`:
   - `position` represents the current digit index.
   - `tight` indicates whether the constructed prefix is still equal to the prefix of the bound.
   - `currentSum` stores the sum of digits chosen so far.
4. If `currentSum` exceeds `max_sum`, stop exploring that path.
5. When all digits are processed, count the number only if `min_sum <= currentSum <= max_sum`.
6. Memoize states when `tight == false` to avoid recomputation.
7. The final answer is:
   - `count(num2) - count(num1 - 1)` (modulo `10^9 + 7`).

**Complexity**

- **Time complexity:** `O(L × MaxSum × 10)`, where `L` is the number of digits.

- **Space complexity:** `O(L × MaxSum)`

_Explanation source: [original post](https://leetcode.com/problems/count-of-integers/solutions/8445628/)_

```java
import java.util.*;

public class Solution2719_CountOfIntegers_Approach2 {
    int mod=1000000007;
    private String subtractOne(String s) {
        char[] arr = s.toCharArray();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > '0') {
                arr[i]--;
                break;
            }
            arr[i] = '9';
        }
        int start = 0;
        while (start < arr.length - 1 && arr[start] == '0') {
            start++;
        }
        return new String(arr, start, arr.length - start);
    }
    private int solve(int pos,boolean tight,int currSum,int mn,int mx,int len,String digits,int[][] dp){
        if(currSum>mx) return 0;
        if(pos==len){
           if(currSum>=mn && currSum<=mx) return 1;
           return 0;
        }
        if(!tight && dp[pos][currSum]!=-1) return dp[pos][currSum];

        int limit= tight ? digits.charAt(pos)-'0' : 9;
        long ans=0;

        for(int digit=0;digit<=limit;digit++){
            boolean newTight= tight && (digit == limit);
            ans+=solve(pos+1,newTight,currSum+digit,mn,mx,len,digits,dp);
            ans=ans%mod;
        }
        if(!tight) dp[pos][currSum]=(int)ans;
        return (int)ans;
    }
    public int count(String num1, String num2, int min_sum, int max_sum) {
        num1=subtractOne(num1);
        int[][] dp1=new int[num2.length()][23*9+1];
        for(int i=0;i<num2.length();i++){
            Arrays.fill(dp1[i],-1);
        }
        int[][] dp2=new int[num1.length()][23*9+1];
        for(int i=0;i<num1.length();i++){
            Arrays.fill(dp2[i],-1);
        }
        return (solve(0,true,0,min_sum,max_sum,num2.length(),num2,dp1)-solve(0,true,0,min_sum,max_sum,num1.length(),num1,dp2)+mod)%mod;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2719_CountOfIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2719_count_of_integers/java/Solution2719_CountOfIntegers_Approach1Test.java)
- [`Solution2719_CountOfIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2719_count_of_integers/java/Solution2719_CountOfIntegers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
