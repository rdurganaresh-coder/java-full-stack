<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2827 — Number of Beautiful Integers in the Range

### *Dynamic Programming · Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2827** | 🔴 Hard | Math, Dynamic Programming | [`Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1.java`](./Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1.java) · [`Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2.java`](./Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-beautiful-integers-in-the-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given positive integers `low`, `high`, and `k`.

A number is **beautiful** if it meets both of the following conditions:

  * The count of even digits in the number is equal to the count of odd digits.
  * The number is divisible by `k`.



Return _the number of beautiful integers in the range_ `[low, high]`.

**Example 1:**
    
    
    **Input:** low = 10, high = 20, k = 3
    **Output:** 2
    **Explanation:** There are 2 beautiful integers in the given range: [12,18]. 
    - 12 is beautiful because it contains 1 odd digit and 1 even digit, and is divisible by k = 3.
    - 18 is beautiful because it contains 1 odd digit and 1 even digit, and is divisible by k = 3.
    Additionally we can see that:
    - 16 is not beautiful because it is not divisible by k = 3.
    - 15 is not beautiful because it does not contain equal counts even and odd digits.
    It can be shown that there are only 2 beautiful integers in the given range.
    

**Example 2:**
    
    
    **Input:** low = 1, high = 10, k = 1
    **Output:** 1
    **Explanation:** There is 1 beautiful integer in the given range: [10].
    - 10 is beautiful because it contains 1 odd digit and 1 even digit, and is divisible by k = 1.
    It can be shown that there is only 1 beautiful integer in the given range.
    

**Example 3:**
    
    
    **Input:** low = 5, high = 5, k = 2
    **Output:** 0
    **Explanation:** There are 0 beautiful integers in the given range.
    - 5 is not beautiful because it is not divisible by k = 2 and it does not contain equal even and odd digits.
    

**Constraints:**

  * `0 < low <= high <= 10^9`
  * `0 < k <= 20`

---

## ☕ Java Solutions

### 💡 Approach 1: Digit DP Approach Explained! — [`Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1.java`](./Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to count beautiful integers in a range `[low, high]`.

A number is beautiful if:
- the count of odd digits equals the count of even digits
- the number is divisible by `k`

This is a classic digit DP problem:
- build numbers digit by digit
- keep track of remainder modulo `k`
- keep track of odd/even digit counts
- keep track of whether we are still bounded by the limit (`tight`)
- keep track of whether the number has actually started (`started`)

The answer for a range is:
- count numbers in `[0, high]`
- subtract count numbers in `[0, low-1]`

---

**Approach**

For a number represented as a string `s`, define:

`solve2(s, k, i, tight, rem, odd, even, started)`

Meaning:
- `i` = current digit index
- `tight` = whether current prefix is still equal to prefix of `s`
- `rem` = current remainder modulo `k`
- `odd` = number of odd digits used so far
- `even` = number of even digits used so far
- `started` = whether we have placed a non-leading-zero digit

Transitions:
- try every digit `d` allowed at this position
- update remainder
- update odd/even count
- update tight
- if the number has not started and `d == 0`, keep it not started

At the end:
- valid only if `started == 1`
- `odd == even`
- `rem == 0`

---

**Complexity**

- Time complexity:
  - `O(len * 2 * k * len * len * 2 * 10)`
  - because of the DP state dimensions and digit transitions

- Space complexity:
  - `O(len * 2 * k * len * len * 2)`

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-beautiful-integers-in-the-range/solutions/7965879/)_

```java
import java.util.*;

public class Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1 {
    int count;
    // HashSet<String> dp;
    public void solve(int n, int k, int num, int odd, int even){ // will give TLE
        if(num>n) return;

        if(num<=n && odd==even && num%k==0){
            count++;
        }

        String key = num+" "+odd+" "+even;
        // if(dp.contains(key)) return;
        // dp.add(key);

        for(int i=0; i<=9; i++){
            if(num==0 && i==0) continue;
            if(i%2==0){
                solve(n, k, num*10+i, odd, even+1);
            }else{
                solve(n, k, num*10+i, odd+1, even);
            }
        }
    }

    Integer[][][][][][] dp;
    public int solve2(String s, int k, int i, int tight, int rem, int odd, int even, int started){
        if(i>=s.length()){
            if(started==1 && odd==even && rem==0) return 1;
            return 0;
        }

        if(dp[i][tight][rem][odd][even][started]!=null) return dp[i][tight][rem][odd][even][started];

        int res = 0;
        int ub = Integer.parseInt(s.charAt(i)+"");
        for(int d=0; (tight==1? d<=ub : d<=9); d++){
            if(started==0 && d==0){ // if not started yet
                res += solve2(s, k, i+1, 0, 0, 0, 0, 0); // neither even, nor odd
                continue;
            }
            if(tight==1){ // restricted
                if(d==ub){
                    if(d%2==0){ // even
                        res += solve2(s, k, i+1, 1, (rem*10+d)%k, odd, even+1, 1);
                    }else{ // odd
                        res += solve2(s, k, i+1, 1, (rem*10+d)%k, odd+1, even, 1);
                    }
                }else{
                    if(d%2==0){ // even
                        res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd, even+1, 1);
                    }else{ // odd
                        res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd+1, even, 1);
                    }
                }
            }else{ // not restricted
                if(d%2==0){ // even
                    res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd, even+1, 1);
                }else{ // odd
                    res += solve2(s, k, i+1, 0, (rem*10+d)%k, odd+1, even, 1);
                }
            }
        }
        return dp[i][tight][rem][odd][even][started] = res;
    }
    public int numberOfBeautifulIntegers(int low, int high, int k) {
        // dp = new HashSet<>();

        // count = 0;
        // solve(high, k, 0, 0, 0);
        // int c1 = count;


        // count = 0;
        // solve(low-1, k, 0, 0, 0);
        // int c2 = count;


        // Approach-2 (Optimal)
        String h = high+"";
        dp = new Integer[h.length()][2][k][h.length()+1][h.length()+1][2];
        int c2 = solve2(h, k, 0, 1, 0, 0, 0, 0);

        if(low==0) return c2; // range [0, high]


        String l = (low-1)+"";
        dp = new Integer[l.length()][2][k][l.length()+1][l.length()+1][2];
        int c1 = solve2(l, k, 0, 1, 0, 0, 0, 0);
        return c2-c1;
    }
}
```

### 💡 Approach 2: simple solution — [`Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2.java`](./Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2.java)

```java
import java.util.*;

import java.util.Arrays;

public class Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2 {
    int[][][][][] dp;

    public int solve(String r, int k, int idx, int tight, int zero, int cnt, int mod) {
        if (idx == r.length()) {
            return (cnt == 0 && mod == 0) ? 1 : 0;
        }
        // String key = idx+","+tight+","+zero+","+cnt_even+","+cnt_odd+","+mod;
        if (dp[idx][tight][zero][cnt+10][mod] != -1) {
            return dp[idx][tight][zero][cnt+10][mod];
        }
        // if(dp.containsKey(key))
        //     return dp.get(key);
        
        int limit = (tight == 1) ? (r.charAt(idx) - '0') : 9;
        int ans = 0;

        for (int i = 0; i <= limit; i++) {
            int newTight = (tight == 1 && i == limit) ? 1 : 0;
            int newZero = (zero == 1 && i == 0) ? 1 : 0;
            int even = (i % 2 == 0 && !(zero == 1 && i == 0)) ? 1 : 0;
            int odd = (i % 2 == 1) ? - 1 : 0;
            int newMod = (mod * 10 + i)%k; // Store only modulo value

            ans += solve(r, k, idx + 1, newTight, newZero, cnt+even+odd, newMod);
        }
        // dp.put(key, ans);
        return dp[idx][tight][zero][cnt+10][mod] = ans;
        // return ans;
    }

    public int helper(int num, int k) {
        String str = String.valueOf(num);
        dp = new int[str.length()][2][2][21][k]; // Increased size to avoid overflows
        // for(int v[][][][][] :dp)
            for (int[][][][] x : dp)
                for (int[][][] y : x)
                    for (int[][] z : y)
                        for (int[] w : z)
                            Arrays.fill(w, -1);
        
        // dp = new HashMap<>();
        return solve(str, k, 0, 1, 1, 0, 0);
    }

    public int numberOfBeautifulIntegers(int low, int high, int k) {
        return helper(high, k) - helper(low - 1, k);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2827_number_of_beautiful_integers_in_the_range/java/Solution2827_NumberOfBeautifulIntegersInTheRange_Approach1Test.java)
- [`Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2827_number_of_beautiful_integers_in_the_range/java/Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
