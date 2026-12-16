<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3428 — Maximum and Minimum Sums of at Most Size K Subsequences

### *Dynamic Programming · Array, Math, Dynamic Programming, Sorting, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3428** | 🟡 Medium | Array, Math, Dynamic Programming, Sorting, Combinatorics | [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1.java`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1.java) · [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2.java`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2.java) · [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3.java`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and a positive integer `k`. Return the sum of the **maximum** and **minimum** elements of all **subsequences** of `nums` with **at most** `k` elements.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 24

**Explanation:**

The subsequences of `nums` with at most 2 elements are:

**Subsequence** | Minimum | Maximum | Sum  
---|---|---|---  
`[1]` | 1 | 1 | 2  
`[2]` | 2 | 2 | 4  
`[3]` | 3 | 3 | 6  
`[1, 2]` | 1 | 2 | 3  
`[1, 3]` | 1 | 3 | 4  
`[2, 3]` | 2 | 3 | 5  
**Final Total** |  |  | 24  
  
The output would be 24.

**Example 2:**

**Input:** nums = [5,0,6], k = 1

**Output:** 22

**Explanation:**

For subsequences with exactly 1 element, the minimum and maximum values are the element itself. Therefore, the total is `5 + 5 + 0 + 0 + 6 + 6 = 22`.

**Example 3:**

**Input:** nums = [1,1,1], k = 2

**Output:** 12

**Explanation:**

The subsequences `[1, 1]` and `[1]` each appear 3 times. For all of them, the minimum and maximum are both 1. Thus, the total is 12.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `1 <= k <= min(70, nums.length)`

---

## ☕ Java Solutions

### 💡 Approach 1: Detailed Solution for Java Guys 📝 — [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1.java`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1.java)

#### 📝 Explanation

**Problem: Sum of Min-Max of At Most k Subsequences**

**Intuition**

The problem requires calculating the sum of the minimum and maximum values for all subsequences of length at most k. Explicitly generating all subsequences is computationally expensive, especially for large arrays. Instead, we leverage **combinatorics** to count subsequences efficiently. The key insight is that:

- Each element in the array contributes as the **minimum** or **maximum** value in multiple subsequences.
- Sorting the array allows us to process these contributions systematically, as the minimum or maximum in a subsequence depends on the relative position of the element.

By precomputing factorials and modular inverses, we efficiently calculate binomial coefficients (C(n,r)) to determine how many subsequences include each element as the smallest or largest.

---

**Approach**

**1. Sorting the Array**

- First, sort the array in ascending order. This makes it easy to calculate contributions when an element is the smallest (consider elements to the **right**) or the largest (consider elements to the **left**).

---

**2. Precomputing Factorials and Modular Inverses**

- To efficiently compute C(n,r), precompute:
  - Factorials fact[i] modulo 10^9 + 7 for i = 0, 1, ..., n
  - Modular inverses inv[i] of factorials using Fermat's Little Theorem:

- These allow us to compute C(n,r) in O(1) time after O(n) preprocessing.

---

**3. Calculating Contributions for Each Element**

For each nums[i] in the sorted array:

**Minimum Contribution**

- nums[i] acts as the **smallest** element in subsequences formed using elements **to the right of nums[i]** (including itself).
- The number of subsequences is determined by selecting up to k elements from the (n-i-1) elements on the right:

**Maximum Contribution**

- nums[i] acts as the **largest** element in subsequences formed using elements **to the left of nums[i]** (including itself).
- The number of subsequences is determined by selecting up to k elements from the i elements on the left:

---

**4. Combining Results**

- Add the minimum and maximum contributions for each element to a cumulative sum modulo 10^9 + 7:

---

**5. Return the Result**

After processing all elements, return the total sum modulo 10^9 + 7.

---

**Complexity Analysis**

**Time Complexity**

1. **Sorting**: O(n log n) for sorting the array.
2. **Precomputations**: O(n) for factorials and modular inverses.
3. **Main Loop**: O(n × k), where k is the maximum subsequence size.

**Overall**: O(n log n + n × k).

---

**Space Complexity**

- O(n) for storing factorials and inverses.

**Overall**: O(n).

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/solutions/6300925/)_

```java
import java.util.*;

public class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1 {
    static final int mod = (int) 1e9 + 7;
    static long[] fact;
    static long[] inv;
    
    static void precomputeFactorials(int n) {
        fact = new long[n + 1];
        inv = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = (fact[i - 1] * i) % mod;
        }
        inv[n] = power(fact[n], mod - 2, mod);
        for (int i = n - 1; i >= 0; i--) {
            inv[i] = (inv[i + 1] * (i + 1)) % mod;
        }
    }
    
    static long power(long a, long b, int m) {
        long val = 1;
        a = a % m;
        while (b > 0) {
            if ((b & 1) == 1) val = (val * a) % m;
            b = b >> 1;
            a = (a * a) % m;
        }
        return val;
    }
    
    static long nCr(int n, int r) {
        if (r < 0 || r > n) return 0;
        return (fact[n] * inv[r] % mod * inv[n - r]) % mod;
    }
    
    public int minMaxSums(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        precomputeFactorials(n);
        
        long sum = 0;
        for (int i = 0; i < n; i++) {
            long val = 0;
            int a = i;
            int b = n - 1 - i;
            
            for (int j = 0; j < k && j <= a; j++) {
                val = (val + nCr(a, j)) % mod;
            }
            sum = (sum + (val * nums[i]) % mod) % mod;
            
            val = 0;
            for (int j = 0; j < k && j <= b; j++) {
                val = (val + nCr(b, j)) % mod;
            }
            sum = (sum + (val * nums[i]) % mod) % mod;
        }
        
        return (int) sum;
    }
}
```

### 💡 Approach 2: Well Explained and Efficient Solution | Java Implementation | Combinatorics — [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2.java`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2.java)

#### 📝 Explanation

**Intuition**

Find the contribution for each number in nums and then sum them up.

**Approach**

- Initially, sort the array. Consideration of maxima and minima are now easier.
- Now, for any element $$nums[i]$$, $$nums[i]$$ is the minima for all subsequences in $$nums[i:]$$ and the maxima for all subsequences in $$nums[:i]$$ that contains $$nums[i]$$. Lets us consider the Maxima.
- Since we can choose only at most $$k$$ elements, we've got to choose at most $$k - 1$$ elements within $$nums[:i]$$

The number of possibilities for choosing at most $$x$$ (here $$x = k - 1$$) elements within $$n$$ elements is given by:

$$f(n) = \binom{n}{0} + \binom{n}{1} + \dots + \binom{n}{x}$$

If you consider $$n$$ elements for the index $$i$$, you need to consider $$n + 1$$ elements for the index $$i + 1$$.

$$f(n + 1) = \binom{n + 1}{0} + \binom{n + 1}{1} + \dots + \binom{n + 1}{x}$$

Now to find a relaltion between $$f(n)$$ and $$f(n + 1)$$, we use the following formula:

$$\binom{n + 1}{r} - \binom{n}{r} = \binom{n}{r - 1}$$

Therefore,

$$f(n + 1) - f(n) = (\binom{n + 1}{0} - \binom{n}{0}) + (\binom{n + 1}{1} - \binom{n}{1}) + \dots + (\binom{n + 1}{x} - \binom{n}{x})$$

which gives,

$$f(n + 1) - f(n) = \binom{n}{-1} + \binom{n}{0} + \dots + \binom{n}{x - 1}$$

$$f(n + 1) - f(n) = f(n) - \binom{n}{x}$$

$$f(n + 1)  = 2 *  f(n) - \binom{n}{x}$$

This formula with $$O(1)$$ complexity is much more efficient when compared to the brute approach with $$O(nk)$$ complexity.

The same formula applies in the reverse order for Minima.
The contribution value for the $$Maxima(nums[i]) = Minima(nums[n - i - 1])$$

Now it is easier to find the solution by running a single loop by considering both forward(minima) and reverse(maxima) order traversals by using the same contributions values for both.

**Complexity**

- Time complexity: $$O(nlogn)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/solutions/6303193/)_

```java
import java.util.*;

public class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2 {
    private int mod = 1_000_000_007;
    private long[] fact;
    private long pow(long a, long b, int mod) {
        long res = 1;
        while (b > 0) {
            if ((b & 1) == 1)
                res = res * a % mod;
            a = a * a % mod;
            b >>= 1;
        }
        return res;
    }
    private long comb(int n, int k) {
        if (n < k)
            return 0;
        return fact[n] * pow(fact[k], mod - 2, mod) % mod * pow(fact[n - k], mod - 2, mod) % mod;
    }
    public int minMaxSums(int[] nums, int k) {
        int n = nums.length;
        fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++)
            fact[i] = fact[i - 1] * i % mod;
        Arrays.sort(nums);
        long ans = 0;
        long cur = 1;
        for (int i = 0; i < n; i++) {
            ans = (ans + (nums[i] + nums[n - i - 1]) * cur) % mod;
            cur = (2 * cur - comb(i, k - 1) + mod) % mod;
        }
        return (int) ans;
    }
}
```

### 💡 Approach 3: Using nCr with fermats little theoram — [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3.java`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3.java)

#### 📝 Explanation

**Intuition**

Sort the array. now see all items how many times each item become minimum & maximum in subsequence for all possible subsets of size r.
consider ex:

if you sea the numbers it is nCr combinations.
so, you can iterate from n-1 to 1 find the value and multiple with nums[i] and add to result.

to find nCr it is most common technique. you can read about **fermats little theoram**. it says,
If p is a prime number and a is an integer, then:
    a^p  ≡ a  (mod p)
ex: a=2, p=5
    LHS 2^5 (mod 5) = 32 (mod 5) = 2
    RHS 2

**Complexity**

- Time complexity:
O(n*k)

- Space complexity:
O(n*k)

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/solutions/6300986/)_

```java
import java.util.*;

public class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3 {
    static final int mod = 1000000007;
	static int[][] fif = enumFIF(100005, mod);
    public static long nCr(int n, int r, int mod, int[][] fif) {
		if (n < 0 || r < 0 || r > n) return 0;
			return (long) fif[0][n] * fif[1][r] % mod * fif[1][n - r] % mod;
	}

	public static int[][] enumFIF(int n, int mod) {
		int[] f = new int[n + 1];
		int[] invf = new int[n + 1];
		f[0] = 1;
		for (int i = 1; i <= n; i++) {
			f[i] = (int) ((long) f[i - 1] * i % mod);
		}
		long a = f[n];
		long b = mod;
		long p = 1, q = 0;
		while (b > 0) {
			long c = a / b;
			long d;
			d = a;
			a = b;
			b = d % b;
			d = p;
			p = q;
			q = d - c * q;
		}
		invf[n] = (int) (p < 0 ? p + mod : p);
		for (int i = n - 1; i >= 0; i--) {
			invf[i] = (int) ((long) invf[i + 1] * (i + 1) % mod);
		}
		return new int[][]{f, invf};
    }	

	static long pow(long base, long exp) {
        long result = 1;
        while (exp > 0) {
            if (exp % 2 == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp /= 2;
        }
        return result;
    }
    public int minMaxSums(int[] nums, int k) {
        long res = 0;
        int n = nums.length;
        Arrays.sort(nums);
        int len = n-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<=Math.min(k-1,len);j++){
                res = (res + (nums[i] * nCr(len, j, mod, fif)) % mod) % mod;
            }
            len--;
        }
        len = n-1;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<=Math.min(k-1,len);j++){
                res = (res + (nums[i] * nCr(len, j, mod, fif)) % mod) % mod;
            }
            len--;
        }
        
        return (int)res % mod;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences/java/Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1Test.java)
- [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences/java/Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2Test.java)
- [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences/java/Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
