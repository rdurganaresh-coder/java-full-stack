<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3490 — Count Beautiful Numbers

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3490** | 🔴 Hard | Dynamic Programming | [`Solution3490_CountBeautifulNumbers_Approach1.java`](./Solution3490_CountBeautifulNumbers_Approach1.java) · [`Solution3490_CountBeautifulNumbers_Approach2.java`](./Solution3490_CountBeautifulNumbers_Approach2.java) · [`Solution3490_CountBeautifulNumbers_Approach3.java`](./Solution3490_CountBeautifulNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-beautiful-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers, `l` and `r`. A positive integer is called **beautiful** if the product of its digits is divisible by the sum of its digits.

Return the count of **beautiful** numbers between `l` and `r`, inclusive.

**Example 1:**

**Input:** l = 10, r = 20

**Output:** 2

**Explanation:**

The beautiful numbers in the range are 10 and 20.

**Example 2:**

**Input:** l = 1, r = 15

**Output:** 10

**Explanation:**

The beautiful numbers in the range are 1, 2, 3, 4, 5, 6, 7, 8, 9, and 10.

**Constraints:**

  * `1 <= l <= r < 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Digit DP - Detailed Explanation - Easy to Understand - Python/Java/C++ — [`Solution3490_CountBeautifulNumbers_Approach1.java`](./Solution3490_CountBeautifulNumbers_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**Breaking Down the Number**

A number is represented as a sequence of digits. We process these digits from the most significant (left) to the least significant (right).

**Maintaining State**

For each position in the number, we maintain a state that includes:

- **pos:** The current position in the digit list.
- **tight:** A flag that indicates if the number we are building is still "tight" with the prefix of the upper bound $x$. (If `tight` is `True`, then the digit we choose can only go up to the corresponding digit in $x$; otherwise, we can choose any digit 0–9.)
- **started:** A flag to indicate whether we have started placing nonzero digits (to handle leading zeros correctly).
- **has_zero:** A flag indicating whether we have already placed a 0. If true, the product will be 0, and then the condition $0 \mod \text{sum} = 0$ will automatically hold.
- **s:** The sum of the digits chosen so far.
- **p:** The product of the digits chosen so far (if a zero has been placed, $p$ becomes 0).

**Base Case**

Once all positions have been processed (i.e. when `pos = n`, the length of the number), we check:

- If no digit has been chosen (i.e., still in leading zeros), the number is not valid.
- If a zero has been encountered, we count the number as beautiful (since $0 \mod s = 0$ for any $s > 0$).
- Otherwise, we check if the product $p$ is divisible by the sum $s$.

**Transition**

For each digit $d$ that we can place at position `pos`:

- **Update `tight`:** It remains true if $d$ is exactly equal to the limit digit (and the current state was `tight`).
- **Update `started`:** If $d$ is nonzero and we haven’t started, then we mark it as started.
- **Update `has_zero`:** If we choose $d = 0$ after starting, then set `has_zero` to true.
- **Update `s` and `p`:** If $d$ is nonzero, add it to the sum and multiply it to the product.

**Memoization (Caching)**

Since many states can be reached repeatedly, the DP function is decorated with `@lru_cache(maxsize=None)` to save and reuse computed results. This is essential to keep the solution efficient.

**Shortcut Optimization**

If the number has already started and we have encountered a zero and we’re no longer tight, then all completions for the remaining positions are valid (each choice is free, so there are $10^{(n-pos)}$ ways). We return that directly.

**Complexity**

- Time complexity: $O(n^29^n)$ (I think so)
The DP function’s state is defined by:

- **pos:** the current digit position (there are at most $ n $ positions, where $ n $ is the number of digits in $ x $).
- **tight:** 2 possible values.
- **started:** 2 possible values.
- **has_zero:** 2 possible values.
- **s:** the sum of digits so far, which can range from 0 to at most $ 9 \times n $.
- **p:** the product of digits so far. In the worst case (when no zero appears), $ p $ can be as high as $ 9^n $.

Thus, in the worst-case scenario the number of distinct states could be roughly:

$$
O\Big(n \times 2 \times 2 \times 2 \times (9 \times n) \times (9^n)\Big)
= O\Big(n \times 8 \times (9 \times n) \times (9^n)\Big)
$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-numbers/solutions/6541432/)_

```java
import java.util.*;

public class Solution3490_CountBeautifulNumbers_Approach1 {
    public int beautifulNumbers(int l, int r) {
        long countR = count(r);
        long countL = count(l - 1);
        return (int)(countR - countL);
    }
    
    private long count(int x) {
        if (x < 1) return 0;
        String s = Integer.toString(x);
        int n = s.length();
        int[] digits = new int[n];
        for (int i = 0; i < n; i++) {
            digits[i] = s.charAt(i) - '0';
        }
        Map<String, Long> memo = new HashMap<>();
        return dp(0, true, false, false, 0, 1, digits, n, memo);
    }
    
    private long dp(int pos, boolean tight, boolean started, boolean hasZero, int sum, int prod, int[] digits, int n, Map<String, Long> memo) {
        if (pos == n) {
            if (!started) return 0;
            if (hasZero) return 1;
            return (prod % sum == 0) ? 1 : 0;
        }
        
        String key = pos + "_" + (tight ? 1 : 0) + "_" + (started ? 1 : 0) + "_" + (hasZero ? 1 : 0) + "_" + sum + "_" + prod;
        if (memo.containsKey(key)) return memo.get(key);
        
        long ans = 0;
        int limit = tight ? digits[pos] : 9;
        
        if (started && hasZero && !tight) {
            long ways = (long) Math.pow(10, n - pos);
            memo.put(key, ways);
            return ways;
        }
        
        for (int d = 0; d <= limit; d++) {
            boolean newTight = tight && (d == limit);
            if (!started) {
                if (d == 0) {
                    ans += dp(pos + 1, newTight, false, false, 0, 1, digits, n, memo);
                } else {
                    ans += dp(pos + 1, newTight, true, false, d, d, digits, n, memo);
                }
            } else {
                if (hasZero) {
                    ans += dp(pos + 1, newTight, true, true, sum + d, 0, digits, n, memo);
                } else {
                    if (d == 0) {
                        ans += dp(pos + 1, newTight, true, true, sum, 0, digits, n, memo);
                    } else {
                        ans += dp(pos + 1, newTight, true, false, sum + d, prod * d, digits, n, memo);
                    }
                }
            }
        }
        
        memo.put(key, ans);
        return ans;
    }
}
```

### 💡 Approach 2: Digit DP || Java || Easy to Understand || Easiest || HashMap || Beats 100% — [`Solution3490_CountBeautifulNumbers_Approach2.java`](./Solution3490_CountBeautifulNumbers_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Digit DP
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-numbers/solutions/6546681/)_

```java
import java.util.*;

public class Solution3490_CountBeautifulNumbers_Approach2 {
    public int beautifulNumbers(int l, int r) {
        // System.out.println(calc(r) +" "+calc(l-1));
        return calc(r) - calc(l-1);
    }

    public int calc(int l){
        String s = String.valueOf(l);
        // System.out.println(s);
        HashMap<String, Integer> dp = new HashMap<>();
        return helper(s, 0, 1, 0, 1, dp);
        // return 0;
    }

    public int helper(String num, int i, int tight, int sum, int prod, HashMap<String, Integer> dp){
        if(i==num.length()) return (sum>0 && prod%sum==0)?1:0;
        String key = i + "." + tight +"."+sum+"."+prod;
        if(dp.containsKey(key)) return dp.get(key);

        int ans=0;
        for(int digi = 0; digi<=(tight==1 ? num.charAt(i)-'0' : 9);digi++){
            int newSum = sum+digi;
            int newProd = newSum>0 ? prod*digi : prod;
            int temp = (digi==num.charAt(i)-'0' ? 1 :0);
            int newTight=tight;
            if(temp==0) newTight = 0;
            ans += helper(num, i+1, newTight, newSum, newProd, dp);
        }

        dp.put(key, ans);
        return ans;


    }
}
```

### 💡 Approach 3: Java Digit DP Using hashmap for large product. — [`Solution3490_CountBeautifulNumbers_Approach3.java`](./Solution3490_CountBeautifulNumbers_Approach3.java)

#### 📝 Explanation

Digit dp approach, but instead of storing the product as another dimension in the memo, store hashmaps in the memo to map to the product. This is because the product can get REALLY big, 9^9 big, so having it with all other (typically small but can multiply alot because many dim in digit dp) dimensions would make for an ungodly high space complexity. Solve this issue using hashmaps instead!

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-numbers/solutions/6541830/)_

```java
import java.util.*;

public class Solution3490_CountBeautifulNumbers_Approach3 {
    public int beautifulNumbers(int l, int r) {
        /*sounds like that one digit dp problem by the name, also desc makes it seem like one
        from product of digits to be divisible by sum look at properties.
        
        Trivial cases:
            all 1 digit numbers are both their  product and sum so trivially beaut
            all number with a 0 in their digits have a product of 0, which is trivially divisible by everything and thus beaut
            
        beyond
        non-trivials:
        22, 36, 44, 63, 66, 88, 123, 132, 138, 145, 154, .....
        
        note: since prod and sum both commute, if one permutation of digiits is beaut, all are
        so really just looking at digit choices
        
        for all n digit numbers, can go through all possible 
            
        ehh screew these properties, I'll just try digit dp with the sum and product.
        
        */
        String leftStr = String.valueOf(l-1), rightStr = String.valueOf(r);
        Map<Integer, Integer>[][][] memo1 = new HashMap[leftStr.length()][2][leftStr.length() * 9 + 1];
        Map<Integer, Integer>[][][] memo2 = new HashMap[rightStr.length()][2][rightStr.length() * 9 + 1];
        for(int i = 0; i < memo1.length; i++) {
            for(int j = 0; j < memo1[i].length; j++) for(int k = 0; k < memo1[i][j].length; k++) memo1[i][j][k] = new HashMap<>();
        }
        for(int i = 0; i < memo2.length; i++) {
            for(int j = 0; j < memo2[i].length; j++) for(int k = 0; k < memo2[i][j].length; k++) memo2[i][j][k] = new HashMap<>();
        }
   
        return dp(rightStr, 0, true, 0, 1, memo2) - dp(leftStr, 0, true, 0, 1, memo1);
    }
    
    private int dp(String num, int index, boolean tight, int sum, int product, Map<Integer, Integer>[][][] memo) {
        if(index == num.length()) {
            return (sum > 0 && product % sum == 0) ? 1 : 0;
        }
        if(memo[index][tight ? 1 : 0][sum].containsKey(product)) {
            return memo[index][tight ? 1 : 0][sum].get(product);
        }
        int res = 0;
        for(int d = 0; d <= (tight ? num.charAt(index)-'0' : 9); d++) {
            int nextSum = d + sum;
            int nextProduct = nextSum == 0 ? 1 : product*d; //stay 1 if sum is 0, as no digits have been chosen so am in leading zeros
            res += dp(num, index + 1, tight && d == num.charAt(index)-'0', nextSum, nextProduct, memo);
        }
        
        memo[index][tight ? 1 : 0][sum].put(product, res);
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3490_CountBeautifulNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3490_count_beautiful_numbers/java/Solution3490_CountBeautifulNumbers_Approach1Test.java)
- [`Solution3490_CountBeautifulNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3490_count_beautiful_numbers/java/Solution3490_CountBeautifulNumbers_Approach2Test.java)
- [`Solution3490_CountBeautifulNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3490_count_beautiful_numbers/java/Solution3490_CountBeautifulNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
