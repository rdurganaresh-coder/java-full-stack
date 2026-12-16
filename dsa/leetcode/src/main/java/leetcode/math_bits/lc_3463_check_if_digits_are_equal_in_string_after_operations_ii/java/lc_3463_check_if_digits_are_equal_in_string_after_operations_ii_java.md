<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3463 — Check If Digits Are Equal in String After Operations II

### *Bit Manipulation & Math · Math, String, Combinatorics, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3463** | 🔴 Hard | Math, String, Combinatorics, Number Theory | [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1.java`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1.java) · [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2.java`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2.java) · [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3.java`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of digits. Perform the following operation repeatedly until the string has **exactly** two digits:

  * For each pair of consecutive digits in `s`, starting from the first digit, calculate a new digit as the sum of the two digits **modulo** 10.
  * Replace `s` with the sequence of newly calculated digits, _maintaining the order_ in which they are computed.



Return `true` if the final two digits in `s` are the **same** ; otherwise, return `false`.

**Example 1:**

**Input:** s = "3902"

**Output:** true

**Explanation:**

  * Initially, `s = "3902"`
  * First operation: 
    * `(s[0] + s[1]) % 10 = (3 + 9) % 10 = 2`
    * `(s[1] + s[2]) % 10 = (9 + 0) % 10 = 9`
    * `(s[2] + s[3]) % 10 = (0 + 2) % 10 = 2`
    * `s` becomes `"292"`
  * Second operation: 
    * `(s[0] + s[1]) % 10 = (2 + 9) % 10 = 1`
    * `(s[1] + s[2]) % 10 = (9 + 2) % 10 = 1`
    * `s` becomes `"11"`
  * Since the digits in `"11"` are the same, the output is `true`.



**Example 2:**

**Input:** s = "34789"

**Output:** false

**Explanation:**

  * Initially, `s = "34789"`.
  * After the first operation, `s = "7157"`.
  * After the second operation, `s = "862"`.
  * After the third operation, `s = "48"`.
  * Since `'4' != '8'`, the output is `false`.



**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s` consists of only digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Detailed Explaination || Combinatorics & Math Solution || C++ || Java || Python — [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1.java`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1.java)

#### 📝 Explanation

**Intuition**

A direct simulation of the process is the most straightforward idea. We can convert the string to a list of integers. Then, in a loop, we create a new list by summing adjacent pairs modulo 10. We repeat this loop until the list (or string) has a length of 2. Finally, we check if the two remaining digits are equal.

Let's trace `s = "3902"` ($n=4$):
1.  `nums = [3, 9, 0, 2]`
2.  `new_nums = [(3+9)%10, (9+0)%10, (0+2)%10] = [2, 9, 2]` ($n=3$)
3.  `new_nums = [(2+9)%10, (9+2)%10] = [1, 1]` ($n=2$)
4.  Stop. Check `1 == 1`. Return `true`.

This works, but let's analyze its complexity. The initial length is $n$. The loop runs $n-2$ times. The work done in each iteration is proportional to the current length, which goes from $n-1$ down to $2$. The total time complexity is $O(n + (n-1) + ... + 2) = O(n^2)$. Given the constraint $n \le 10^5$, an $O(n^2)$ solution will be too slow and will Time Limit Exceed (TLE).

We need a mathematical approach. Let's analyze the contribution of each original digit $d_i$ to the final result.
* **k=0 (start):** $d_0, d_1, d_2, d_3, ...$
* **k=1 (1 op):** $(d_0+d_1), (d_1+d_2), (d_2+d_3), ...$
* **k=2 (2 ops):** $((d_0+d_1) + (d_1+d_2)), ((d_1+d_2) + (d_2+d_3)), ...$
    * $= (d_0 + 2d_1 + d_2), (d_1 + 2d_2 + d_3), ...$
* **k=3 (3 ops):** $((d_0+2d_1+d_2) + (d_1+2d_2+d_3)), ...$
    * $= (d_0 + 3d_1 + 3d_2 + d_3), ...$

The coefficients are the binomial coefficients from **Pascal's triangle**.
After $k$ operations, the $i$-th digit is:
$D(k, i) = \left( \sum_{j=0}^{k} C(k, j) \cdot d_{i+j} \right) \% 10$
where $C(k, j)$ is "k choose j".

The process stops when the length is 2. This takes exactly $k = n-2$ operations (where $n$ is the original length).
The final two digits are $D(k, 0)$ and $D(k, 1)$ with $k = n-2$.
* Final $D_0 = D(n-2, 0) = \left( \sum_{i=0}^{n-2} C(n-2, i) \cdot d_i \right) \% 10$
* Final $D_1 = D(n-2, 1) = \left( \sum_{i=0}^{n-2} C(n-2, i) \cdot d_{i+1} \right) \% 10$

We need to check if $D_0 = D_1$. Since $D_0$ and $D_1$ are single digits, this is equivalent to checking:
$D_0 \equiv D_1 \pmod{10}$

By the **Chinese Remainder Theorem**, this condition holds if and only if both of the following are true:
1.  $D_0 \equiv D_1 \pmod 2$
2.  $D_0 \equiv D_1 \pmod 5$

This allows us to solve the problem by checking two separate, simpler modular arithmetic conditions.

**Approach**

Our approach is to verify the modulo 2 and modulo 5 conditions independently. Let $n$ be the original length, $k = n-2$ be the number of operations, and $m = n-1$.

**1. Modulo 2 Check ($D_0 \equiv D_1 \pmod 2$)**

We need to check if $(D_0 - D_1) \equiv 0 \pmod 2$.
In modulo 2, $a - b$ is the same as $a + b$. So we check $D_0 + D_1 \equiv 0 \pmod 2$.
$D_0 + D_1 = \sum C(k, i)d_i + \sum C(k, i)d_{i+1} = \sum C(k, i)(d_i + d_{i+1})$
This sum is exactly the formula for the *next* operation, $D(k+1, 0)$.
So, $D_0 + D_1 = D(k+1, 0) = D(n-1, 0)$.
Let $m = n-1$. We need to check if $D(m, 0) \equiv 0 \pmod 2$.
$D(m, 0) = \left( \sum_{i=0}^{m} C(m, i) \cdot d_i \right) \equiv 0 \pmod 2$

To compute $C(m, i) \% 2$ efficiently, we use **Lucas's Theorem**. For $p=2$, the theorem simplifies:
$C(m, i) \equiv 1 \pmod 2$ if and only if `(m & i) == i` (meaning all set bits in `i` are also set in `m`).
$C(m, i) \equiv 0 \pmod 2$ otherwise.

So, we can compute `sum_mod2` by iterating $i$ from $0$ to $m$. If `(m & i) == i`, we add $d_i$ to the sum (modulo 2).
If the final `sum_mod2` is not 0, we return `false`.

**2. Modulo 5 Check ($D_0 \equiv D_1 \pmod 5$)**

We need to check if $D_0 \equiv D_1 \pmod 5$, where:
* $D_0 \equiv \left( \sum_{i=0}^{k} C(k, i) \cdot d_i \right) \pmod 5$
* $D_1 \equiv \left( \sum_{i=0}^{k} C(k, i) \cdot d_{i+1} \right) \pmod 5$

Here, we must compute $C(k, i) \% 5$ for $i$ from $0$ to $k = n-2$. We again use **Lucas's Theorem**.
For a prime $p$ (like 5), $C(N, K) \equiv \prod_{j} C(N_j, K_j) \pmod p$, where $N_j$ and $K_j$ are the digits of $N$ and $K$ in base $p$.
The `get_lucas_mod5(n_val, k_val)` function implements this. It repeatedly takes $n\_val \% 5$ and $k\_val \% 5$, looks up $C(n\_digit, k\_digit) \% 5$ from the precomputed `pascal_mod_5` table, and multiplies this into the result. It then continues with $n\_val / 5$ and $k\_val / 5$.

We loop $i$ from $0$ to $k$. In each iteration, we find `coeff_mod5 = get_lucas_mod5(k, i)`.
If this coefficient is non-zero, we add it to our two sums:
* `d0_mod5 = (d0_mod5 + coeff_mod5 * nums[i]) % 5`
* `d1_mod5 = (d1_mod5 + coeff_mod5 * nums[i+1]) % 5`

After the loop, we check if `d0_mod5 == d1_mod5`. If they are not equal, we return `false`.

**3. Final Result**

If the code passes both the modulo 2 and modulo 5 checks, it means $D_0 \equiv D_1 \pmod{10}$. Since $D_0$ and $D_1$ are single digits, this implies $D_0 = D_1$. We return `true`.

**Complexity**

- Time complexity:
Let $n$ be the length of the string `s`.
1.  **Initialization**: Converting `s` to the `nums` vector takes $O(n)$ time.
2.  **Modulo 2 Check**: This involves a single loop from $i=0$ to $n-1$. Inside the loop, the bitwise AND operation `(m & i)` is $O(1)$. This check takes $O(n)$ time.
3.  **Modulo 5 Check**: This involves a loop from $i=0$ to $k = n-2$. Inside the loop, we call `get_lucas_mod5(k, i)`. The runtime of `get_lucas_mod5` is proportional to the number of digits of $k$ in base 5, which is $O(\log_5 k) = O(\log k) = O(\log n)$.
    * Therefore, the total time for this check is $O(k \cdot \log n) = O(n \log n)$.

The dominant part is the Modulo 5 check.
**Total Time Complexity: $O(n \log n)$**

- Space complexity:
1.  We store the `nums` vector, which requires $O(n)$ space.
2.  The `pascal_mod_5` table is constant space, $O(5^2) = O(1)$.
3.  The `get_lucas_mod5` function is iterative and uses only a few variables, so it takes $O(1)$ extra space per call.

The dominant factor is the `nums` vector.
**Total Space Complexity: $O(n)$**

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/solutions/7293986/)_

```java
import java.util.*;

public class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1 {
    // Precomputed C(n, k) % 5 for n, k < 5
    private final int[][] pascal_mod_5 = {
        {1, 0, 0, 0, 0},
        {1, 1, 0, 0, 0},
        {1, 2, 1, 0, 0},
        {1, 3, 3, 1, 0},
        {1, 4, 1, 4, 1}
    };

    /**
     * Calculates C(n_val, k_val) % 5 using Lucas's Theorem.
     */
    private int get_lucas_mod5(int n_val, int k_val) {
        if (k_val < 0 || k_val > n_val) {
            return 0;
        }
        
        long res = 1; // Use long for intermediate product
        
        // Process digits in base 5
        while (n_val > 0 || k_val > 0) {
            int n_digit = n_val % 5;
            int k_digit = k_val % 5;
            
            // C(n, k) % p = PROD( C(n_i, k_i) % p )
            res = (res * this.pascal_mod_5[n_digit][k_digit]) % 5;
            
            if (res == 0) {
                // If any C(n_i, k_i) is 0, the whole product is 0.
                break;
            }
                
            n_val /= 5;
            k_val /= 5;
        }
        
        return (int)res;
    }

    /**
     * Checks if the final two digits after all operations are the same.
     */
    public boolean hasSameDigits(String s) {
        int n = s.length();
        if (n == 2) {
            return s.charAt(0) == s.charAt(1);
        }
        
        // Convert string to an array of integers
        int[] nums = new int[n];
        for (int i = 0; i < n; ++i) {
            nums[i] = s.charAt(i) - '0';
        }
        
        // k = number of operations = n - 2
        int k = n - 2;
        // m = n - 1 (used for mod 2 check)
        int m = n - 1;

        // 1. Check Modulo 2
        // We check if (SUM(C(m, i) * d[i] for i=0..m)) % 2 == 0
        int sum_mod2 = 0;
        for (int i = 0; i < n; ++i) { // i from 0 to m (which is n-1)
            // C(m, i) % 2 == 1 iff (m & i) == i (Lucas's Theorem for p=2)
            if ((m & i) == i) {
                sum_mod2 = (sum_mod2 + nums[i]) % 2;
            }
        }
        
        if (sum_mod2 != 0) {
            // D0 % 2 != D1 % 2, so they can't be equal
            return false;
        }

        // 2. Check Modulo 5
        // We check if D0 % 5 == D1 % 5
        // D0 = (SUM(C(k, i) * d[i] for i=0..k)) % 5
        // D1 = (SUM(C(k, i) * d[i+1] for i=0..k)) % 5
        
        int d0_mod5 = 0;
        int d1_mod5 = 0;
        
        for (int i = 0; i <= k; ++i) { // i from 0 to k
            // Get C(k, i) % 5 using Lucas's Theorem
            int coeff_mod5 = get_lucas_mod5(k, i);
            
            if (coeff_mod5 != 0) {
                // Use long for intermediate multiplication to avoid overflow before modulo
                d0_mod5 = (int)((d0_mod5 + (long)coeff_mod5 * nums[i]) % 5);
                d1_mod5 = (int)((d1_mod5 + (long)coeff_mod5 * nums[i+1]) % 5);
            }
        }

        if (d0_mod5 != d1_mod5) {
            // D0 % 5 != D1 % 5, so they can't be equal
            return false;
        }
        
        // 3. Final Result
        // If both mod 2 and mod 5 checks pass, then D0 % 10 == D1 % 10
        return true;
    }
}
```

### 💡 Approach 2: ✔️ Easiest Solution & Beginner Friendly ✔️ | 🌟 O(N * Log(N)) 🌟 |🔥 Modular Arithmetic + Greedy 🔥  — [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2.java`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2.java)

#### 📝 Explanation

**Intuition**

The function checks whether the alternating `sum` of **adjacent digits** in a string remains the same for all such pairs. Instead of computing all possible sums **directly**, it leverages **modular arithmetic** and properties of **binomial coefficients** to efficiently determine the result. By breaking down binomial coefficients modulo **10** using **mod 2** and **mod 5** separately and then reconstructing them via the **Chinese Remainder Theorem**, the approach avoids redundant calculations, making it highly efficient.

**Approach**

`Step 1` **Initialize Variables**
- Store the given string `s` in `helperS`
- Define `size = s.length()`, and `set X = size - 2`
- Initialize `x = 0` and `y = 0`, which will hold the computed alternating `sums`.

`Step 2` **Compute Alternating Sum Using Binomial Coefficients**
- Iterate over the range `0 - X`
- Compute the **binomial coefficient** `modulo 10` using `binomialMod10(X, j)`.
- Add this weighted value to both `x` and `y` using modular arithmetic.

`Step 3` **Compare Alternating Sums**
- If `x == y`, return `true`; otherwise, return `false`.

`Step 4` **Compute Binomial Coefficient Modulo 10**
- Compute **binomial coefficients** separately for `mod 2` and `mod 5` using `binomialMod2` and `binomialMod5`.
- Use the **Chinese Remainder Theorem** to reconstruct the binomial coefficient `modulo 10`.

`Step 5` **Compute Binomial Coefficients Modulo 2 and Modulo 5**
- **For mod 2**: Use **bitwise operations** `n & k` to determine the `result` efficiently.
- **For mod 5**: Use a **lookup table** for **Pascal’s Triangle** properties `modulo 5` to get the value efficiently.

**Complexity**

- Time complexity : $$O(n * log(n))$$
- Space complexity : $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/solutions/6457445/)_

```java
import java.util.*;

public class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2 
{
    public boolean hasSameDigits(String s) 
    {
        // Step 1: Initialize Variables
        int size = s.length();
        int X = size - 2;
        int x = 0, y = 0;

        // Step 2: Compute Alternating Sum Using Binomial Coefficients
        for (int j = 0; j <= X; j++) 
        {
            int coeff = binomialMod10(X, j);
            x = (x + coeff * (s.charAt(j) - '0')) % 10;
            y = (y + coeff * (s.charAt(j + 1) - '0')) % 10;
        }

        // Step 3: Compare Alternating Sums
        return x == y;
    }

    // Step 4: Compute Binomial Coefficient Modulo 10
    private int binomialMod10(int n, int k) 
    {
        int i = binomialMod2(n, k);
        int j = binomialMod5(n, k);

        for (int x = 0; x < 10; x++) 
        {
            if (x % 2 == i && x % 5 == j) 
            {
                return x;
            }
        }
        return 0;
    }

    // Step 5: Compute Binomial Coefficient Modulo 2
    private int binomialMod2(int n, int k) 
    {
        return ((n & k) == k) ? 1 : 0;
    }

    // Step 6: Compute Binomial Coefficient Modulo 5 Using Lookup Table
    private int binomialMod5(int n, int k) 
    {
        int[][] tuples = {{1}, {1, 1}, {1, 2, 1}, {1, 3, 3, 1}, {1, 4, 1, 4, 1}};
        int result = 1;

        while (n > 0 || k > 0) 
        {
            int nthd = n % 5;
            int kthd = k % 5;

            if (kthd > nthd) return 0;

            result = (result * tuples[nthd][kthd]) % 5;
            n /= 5;
            k /= 5;
        }
        return result;
    }
}
```

### 💡 Approach 3: NCR || Pascal triangle sequence || O(n.logn) || Simple — [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3.java`](./Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-ii/solutions/6457363/)_

```java
import java.util.*;

public class Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3 {
     static int nCrMod10(int n, int r) {
        int mod2 = nCrMod2(n, r);
        int mod5 = nCrMod5(n, r);
        return (5 * mod2 + 6 * mod5) % 10;
    }
    
    static int nCrMod2(int n, int r) {
        return ((n & r) == r) ? 1 : 0;
    }
    
    static int nCrMod5(int n, int r) {
        if (r > n) return 0;
        int[] fact = {1, 1, 2, 1, 4};
        int[] invFact = new int[5];
        for (int i = 0; i < 5; i++) {
            invFact[i] = modInverse5(fact[i]);
        }
        int anss = 1;
        while (n > 0 || r > 0) {
            int n_i = n % 5;
            int r_i = r % 5;
            n /= 5;
            r /= 5;
            if (r_i > n_i) return 0;
            int term = fact[n_i];
            term = (int) (((long) term * invFact[r_i]) % 5);
            term = (int) (((long) term * invFact[n_i - r_i]) % 5);
            anss = (anss * term) % 5;
        }
        return anss;
    }
    
    static int modInverse5(int x) {
        return power(x, 3, 5);
    }
    
    static int power(int x, int y, int mod) {
        int res = 1;
        while (y > 0) {
            if ((y & 1) == 1)
                res = (res * x) % mod;
            x = (x * x) % mod;
            y >>= 1;
        }
        return res;
    }
    
    static boolean hasSameDigits(String s) {
        char[] nums = s.toCharArray();
        int n = nums.length;
        int x = n - 2, y = 0;
        int ans = 0;
        for (int i = 0; i < n - 1; i++) {
            int val = nCrMod10(x, y++);
            ans = (ans + ((int)(nums[i] - '0') * val)) % 10;
        }
        int temo = ans;
        y = 0;
        int one = 0;
        for (int i = 1; i < n; i++) {
            int val = nCrMod10(x, y);
            one = (one + ((int)(nums[i] - '0') * val)) % 10;
            y++;
        }
        return temo == one;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3463_check_if_digits_are_equal_in_string_after_operations_ii/java/Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1Test.java)
- [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3463_check_if_digits_are_equal_in_string_after_operations_ii/java/Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach2Test.java)
- [`Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3463_check_if_digits_are_equal_in_string_after_operations_ii/java/Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
