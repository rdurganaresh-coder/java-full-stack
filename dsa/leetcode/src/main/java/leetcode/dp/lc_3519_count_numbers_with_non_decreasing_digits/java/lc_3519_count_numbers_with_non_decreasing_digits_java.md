<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3519 — Count Numbers with Non-Decreasing Digits

### *Dynamic Programming · Math, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3519** | 🔴 Hard | Math, String, Dynamic Programming | [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach1.java`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach1.java) · [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach2.java`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach2.java) · [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach3.java`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers, `l` and `r`, represented as strings, and an integer `b`. Return the count of integers in the inclusive range `[l, r]` whose digits are in **non-decreasing** order when represented in base `b`.

An integer is considered to have **non-decreasing** digits if, when read from left to right (from the most significant digit to the least significant digit), each digit is greater than or equal to the previous one.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** l = "23", r = "28", b = 8

**Output:** 3

**Explanation:**

  * The numbers from 23 to 28 in base 8 are: 27, 30, 31, 32, 33, and 34.
  * Out of these, 27, 33, and 34 have non-decreasing digits. Hence, the output is 3.



**Example 2:**

**Input:** l = "2", r = "7", b = 2

**Output:** 2

**Explanation:**

  * The numbers from 2 to 7 in base 2 are: 10, 11, 100, 101, 110, and 111.
  * Out of these, 11 and 111 have non-decreasing digits. Hence, the output is 2.



**Constraints:**

  * `1 <= l.length <= r.length <= 100`
  * `2 <= b <= 10`
  * `l` and `r` consist only of digits.
  * The value represented by `l` is less than or equal to the value represented by `r`.
  * `l` and `r` do not contain leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beat, Digit 3D DP || Convert num to its corresponding base first then apply DP | Check it — [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach1.java`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach1.java)

#### 📝 Explanation

---------------------------------------------------------
 🚀 Problem: Count Numbers with Non-Decreasing Digits
           in Base `b` between l and r (inclusive)
 ---------------------------------------------------------

 🎯 **GOAL**

 Since `l` and `r` can be up to 100 digits long, we can't process them
 directly as integers. Instead, we'll use digit-based operations.

 ---------------------------------------------------------
 🔧 STEP 1: Why Convert to Base First?
 ---------------------------------------------------------

 Let's say: r = "3456" and b = 8

 We want to count numbers from 1 to 3456 **whose base-8 representation**
 has non-decreasing digits.

 ❌ We can't apply digit DP directly on "3456" (it's in base 10).
 ✅ So we convert "3456" into its base-8 representation first.

 Example:
   3456 (base 10) = [6, 6, 0, 0] (base 8)

 Now we want to generate all numbers from 1 to 6600 (in base 8)
 and apply digit DP over them to count how many are non-decreasing.

 ---------------------------------------------------------
 🔁 STEP 2: Subtract 1 From `l` (l - 1)
 ---------------------------------------------------------

 We compute:
   **result = count(1 to r) - count(1 to l - 1)**

 So we must subtract 1 from string `l` before converting to base `b`.

 **How to subtract 1 from a string number:**
 1. Start from the end of the char array.
 2. While the digit is '0', replace it with '9'.
 3. When a non-zero digit is found, subtract 1 from it.
 4. Remove any leading zeros from the result.

 Example:
   l = "1000" → subtracting 1 → "0999" → becomes "999"

 ---------------------------------------------------------
 🧠 STEP 3: Digit DP Explained
 ---------------------------------------------------------

 We use **Digit Dynamic Programming (Digit DP)** to count valid numbers.

 Function: solve(i, arr, tight, base, last, dp)
 ----------------------------------------------
 - `i`: Current index in the digit array
 - `arr`: Base-b representation of the number
 - `tight`: 1 if we're bound by the original number
 - `base`: The base we're working in
 - `last`: Last digit placed so far (for non-decreasing check)
 - `dp`: Memoization cache

 Base Case:
   - If `i == arr.length`, return 1 (valid number)

 ---------------------------------------------------------
 ⚙️ Final Result Flow
 ---------------------------------------------------------

 1. Convert `r` to base-b and apply digit DP → find(r)
 2. Subtract 1 from `l`, then convert to base-b and apply DP → find(l - 1)
 3. Final Result = (find(r) - find(l - 1) + MOD) % MOD

 ---------------------------------------------------------
 📊 Complexity
 ---------------------------------------------------------

 - Time Complexity:  O(n * base * base) + O(n^3)
   where n = number of digits in base-b

 - Space Complexity: O(n * base * base) for DP

 ---------------------------------------------------------
 ✅ Final Thought
 ---------------------------------------------------------

 That’s it! You now understand how to count numbers with non-decreasing
 digits between two large integers in any base using Digit DP. 🎉

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/solutions/6645859/)_

```java
import java.util.*;

public class Solution3519_CountNumbersWithNonDecreasingDigits_Approach1 {
      public static int countNumbers(String l, String r, int b) {
        long ans1 = find(r.toCharArray(), b);
        char[] start = subTractOne(l.toCharArray());
        long ans2 = find(start, b);
        return (int) ((ans1 - ans2) % 1000000007l);
    }

    static long find(char[] arr, int b) {
        int[] nums = convertNumToBase(arr, b);
        Long[][][] dp = new Long[nums.length][2][11];
        long ans = solve(0, nums, 1, b, 0, dp) - 1;
        return ans;
    }

    static long solve(int i, int[] arr, int tight, int base, int last, Long[][][] dp) {
        if (i == arr.length) return 1l;
        
        if(dp[i][tight][last] != null) return dp[i][tight][last];

        int till = base - 1;
        if (tight == 1) till = arr[i];

        long ans = 0;
        for (int j = 0; j <= till; j++) {
            if (j >= last) ans = (ans + solve(i + 1, arr, tight & (j == arr[i] ? 1 : 0), base, j, dp)) ;
        }

        return dp[i][tight][last] = ans ;
    }

    static char[] subTractOne(char[] arr) {
        int n = arr.length, i = n - 1;
        while (i >= 0 && arr[i] == '0') arr[i--] = '9';
         
        int x = (int) (arr[i] - '0') - 1;
        arr[i] = (char) (x + '0');
        int j = 0, idx = 0;

        while (j < n && arr[j] == '0') j++;
        char[] res = new char[n - j];
        for (int k = j; k < n; k++) res[idx++] = arr[k];

        return res;
    }

    public static int[] convertNumToBase(char[] arr, int base) {
        int n = arr.length;
        int[] num = new int[n];
        int i = 0;
        while (i < n) num[i] = arr[i++] - '0';
        List<Integer> temp = new ArrayList<>();
        int len = n;
        while (len > 0) {
            int rem = 0;
            int[] next = new int[len];
            int newLen = 0;
            int j = 0;
            while (j < len) {
                long cur = rem * 10L + num[j];
                int q = (int) (cur / base);
                rem = (int) (cur % base);
                if (newLen > 0 || q != 0) {
                    next[newLen] = q;
                    newLen++;
                }
                j++;
            }
            temp.add(rem);
            num = next;
            len = newLen;
        }

        int[] res = new int[temp.size()];
        int k = 0, size = temp.size();
        while (k < size) {
            res[k] = temp.get(size - 1 - k);
            k++;
        }
        return res;
    }
}
```

### 💡 Approach 2: ✅ 🔢 Most Descriptive Solution So Far - A Digit DP Approach — [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach2.java`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach2.java)

#### 📝 Explanation

**✅ It surprises me how posts with absolutely no explanation receive so many upvotes!!**

**Intuition**

My first thought was to convert the numbers to the required base and then check if each number has non-decreasing digits. However, this would be inefficient for large ranges.

Instead, I can use digit DP to count numbers with non-decreasing digits up to a certain value, and then use the principle of inclusion-exclusion to get the count in the range `[l, r]`.

**Approach**

The main idea is to:

1. Convert the boundaries `l` and `r` to base `b` representation.
2. Use digit DP to count numbers with non-decreasing digits up to `r`.
3. Use digit DP to count numbers with non-decreasing digits up to `l-1`.
4. Return the difference to get the count in the range `[l, r]`.

The digit DP approach builds numbers digit by digit, keeping track of:
- Current position in the number
- Whether we're still constrained by the upper bound
- Whether we've started placing non-zero digits
- The previous digit placed (to ensure non-decreasing order)

**Example Walkthrough**

Let's walk through the solution for Example 1:

First, let's convert each number in the range from 23 to 28 to base 8:
- 23 in decimal = 27 in base 8 (2×8¹ + 7×8⁰)
- 24 in decimal = 30 in base 8 (3×8¹ + 0×8⁰)
- 25 in decimal = 31 in base 8 (3×8¹ + 1×8⁰)
- 26 in decimal = 32 in base 8 (3×8¹ + 2×8⁰)
- 27 in decimal = 33 in base 8 (3×8¹ + 3×8⁰)
- 28 in decimal = 34 in base 8 (3×8¹ + 4×8⁰)

Now, let's check which of these have non-decreasing digits:
- 27: 2 < 7, so it has non-decreasing digits
- 30: 3 > 0, so it doesn't have non-decreasing digits
- 31: 3 > 1, so it doesn't have non-decreasing digits
- 32: 3 > 2, so it doesn't have non-decreasing digits
- 33: 3 = 3, so it has non-decreasing digits
- 34: 3 < 4, so it has non-decreasing digits

In total, there are 3 numbers with non-decreasing digits: 27, 33, and 34.

Using our digit DP approach:
1. Convert "28" to base 8: [3, 4]
2. Count numbers with non-decreasing digits up to "28" in base 8 using digit DP.
3. Convert "23-1"="22" to base 8: [2, 6]
4. Count numbers with non-decreasing digits up to "22" in base 8 using digit DP.
5. Subtract to get the count in the range [23, 28].

Let's trace through the DP for counting numbers up to "28" (which is [3, 4] in base 8):

For position 0 (most significant digit):
- For digit 0: We can place 0, which means we haven't started placing non-zero digits yet.
- For digit 1: We can place 1, starting with non-zero digits, prev = 1.
- For digit 2: We can place 2, starting with non-zero digits, prev = 2.
- For digit 3: We can place 3, starting with non-zero digits, prev = 3. Since 3 equals the upper limit at this position, we remain constrained by the upper bound.

For position 1 (least significant digit), following digit 3:
- If we're still constrained, we can only place digits 0 to 4, with the condition that they must be >= 3 (prev).
- This gives us the digits 3 and 4, resulting in the numbers 33 and 34.

Similarly, for digits 0, 1, and 2 placed at position 0, we compute the count of valid numbers.

Combining all counts, we get the total number of valid numbers up to "28" in base 8.

We then perform a similar calculation for "22" in base 8, and the difference gives us the count in the range [23, 28], which is 3, matching our expected output.

**Complexity**

- **Time complexity:** $O(log(r) * b * 2 * 2 * b)$, which simplifies to $$O(b² * log(r))$$. Here, log(r) represents the number of digits in r when converted to base b.

- **Space complexity:** $O(log(r) * 2 * 2 * b)$ for the memoization array, which simplifies to $O(b * log(r))$.

**✅ It surprises me how posts with absolutely no explanation receive so many upvotes!!**

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/solutions/6646263/)_

```java
import java.util.*;

public class Solution3519_CountNumbersWithNonDecreasingDigits_Approach2 {
    private static final long MOD = 1000000007;
    
    private List<Integer> convertToBaseRepresentation(String number, int base) {
        List<Integer> result = new ArrayList<>();
        while (!number.equals("0")) {
            int remainder = 0;
            StringBuilder newNumber = new StringBuilder();
            for (char digit : number.toCharArray()) {
                int current = remainder * 10 + (digit - '0');
                int quotient = current / base;
                remainder = current % base;
                if (newNumber.length() > 0 || quotient > 0) newNumber.append((char)(quotient + '0'));
            }
            result.add(remainder);
            number = newNumber.length() == 0 ? "0" : newNumber.toString();
        }
        Collections.reverse(result);
        if (result.isEmpty()) result.add(0);
        return result;
    }
    
    private String decrementString(String number) {
        char[] digits = number.toCharArray();
        int index = digits.length - 1;
        while (index >= 0 && digits[index] == '0') {
            digits[index] = '9';
            index--;
        }
        if (index >= 0) digits[index] = (char)(digits[index] - 1);
        number = new String(digits);
        while (number.length() > 1 && number.charAt(0) == '0') number = number.substring(1);
        return number;
    }
    
    private long calculateDPCount(int position, int tight, int started, int prev, List<Integer> digits, int base, long[][][][] memo) {
        if (position == digits.size()) return 1;
        if (memo[position][tight][started][prev] != -1) return memo[position][tight][started][prev];
        
        int upperLimit = tight == 1 ? digits.get(position) : base - 1;
        long count = 0;
        
        for (int digit = 0; digit <= upperLimit; digit++) {
            if (started == 1 && digit < prev) continue;
            int newTight = (tight == 1 && digit == upperLimit) ? 1 : 0;
            int newStarted = started, newPrev = prev;
            
            if (started == 0) {
                if (digit > 0) {
                    newStarted = 1;
                    newPrev = digit;
                }
            } else {
                newPrev = digit;
            }
            
            count = (count + calculateDPCount(position + 1, newTight, newStarted, newPrev, digits, base, memo)) % MOD;
        }
        
        return memo[position][tight][started][prev] = count;
    }
    
    private long countValidNumbersUpTo(String number, int base) {
        List<Integer> digits = convertToBaseRepresentation(number, base);
        int length = digits.size();
        
        long[][][][] memo = new long[length][2][2][base];
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    Arrays.fill(memo[i][j][k], -1);
                }
            }
        }
        
        return calculateDPCount(0, 1, 0, 0, digits, base, memo);
    }
    
    public int countNumbers(String left, String right, int base) {
        long rightCount = countValidNumbersUpTo(right, base);
        long leftCount = left.equals("0") ? 0 : countValidNumbersUpTo(decrementString(left), base);
        return (int)((rightCount - leftCount + MOD) % MOD);
    }
}
```

### 💡 Approach 3: Digit DP Solution — [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach3.java`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A number is non-decreasing if every digit is greater than or equal to the previous digit (from left to right).

The same number can look different in different bases. For example:

10 in base 10 is "10" → not non-decreasing.

10 in base 2 is "1010" → also not non-decreasing.

So we need to work in the base b representation of numbers.

**Approach**

<!-- Describe your approach to solving the problem. -->
Convert l and r to base b.

Decrement l by 1, to make the range inclusive for both bounds.

Use Digit DP to:

Count valid numbers ≤ r.

Count valid numbers ≤ l - 1.

Return the difference.

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/solutions/6672380/)_

```java
import java.util.*;

public class Solution3519_CountNumbersWithNonDecreasingDigits_Approach3 {
    private long[][][][] dp; // DP array: dp[pos][leading][tight][previous]
    private final long mod = 1_000_000_007; // Modulo for results
    private String number; // Current number in base 'b'
    private int b; // Base 'b'

    /**
     * Count numbers with non-decreasing digits in the range [l, r] in base 'b'.
     */
    public int countNumbers(String l, String r, int b) {
        this.b = b;
        l = decrement(l); // Decrement l to handle inclusive range
        String lb = toBase(l, b);
        String rb = toBase(r, b);

        long high = counter(rb); // Count numbers <= r
        long low = counter(lb); // Count numbers < l

        return (int) ((high - low + mod) % mod); // Return result modulo 10^9 + 7
    }

    /**
     * Count valid non-decreasing numbers <= n in base 'b'.
     */
    private long counter(String n) {
        this.number = n;
        int len = n.length();
        dp = new long[len + 1][2][2][b]; // Initialize DP table

        // Initialize DP array to -1 (unvisited)
        for (int i = 0; i <= len; i++)
            for (int j = 0; j < 2; j++)
                for (int k = 0; k < 2; k++)
                    for (int p = 0; p < b; p++)
                        dp[i][j][k][p] = -1;

        return helper(0, 1, 1, 0); // Start DP from position 0
    }

    /**
     * Recursive function to count valid numbers from position 'pos'.
     */
    private long helper(int pos, int leading, int tight, int prev) {
        if (pos == number.length()) return 1; // Base case: reached end
        if (dp[pos][leading][tight][prev] != -1) return dp[pos][leading][tight][prev]; // Memoization

        int limit = tight == 1 ? number.charAt(pos) - '0' : b - 1; // Determine limit for current digit
        long count = 0;

        for (int digit = 0; digit <= limit; digit++) {
            int newLeading = (leading == 1 && digit == 0) ? 1 : 0;
            int newTight = (tight == 1 && digit == limit) ? 1 : 0;

            if (newLeading == 1 || digit >= prev) { // Non-decreasing check
                int newPrev = (newLeading == 1) ? 0 : digit;
                count = (count + helper(pos + 1, newLeading, newTight, newPrev)) % mod; // Recursion
            }
        }

        return dp[pos][leading][tight][prev] = count; // Memoize result
    }

    /**
     * Decrement a number string by 1.
     */
    public String decrement(String num) {
        if (num.equals("0")) return "0"; // Handle '0' case

        StringBuilder sb = new StringBuilder(num);
        int i = sb.length() - 1;

        while (i >= 0) {
            char c = sb.charAt(i);
            if (c > '0') {
                sb.setCharAt(i, (char)(c - 1)); // Decrement current digit
                break;
            } else {
                sb.setCharAt(i, '9'); // Borrow from previous digit
                i--;
            }
        }

        int start = 0;
        while (start < sb.length() - 1 && sb.charAt(start) == '0') {
            start++; // Remove leading zeros
        }
        return sb.substring(start); // Return result
    }

    /**
     * Convert decimal number string to base 'b'.
     */
    public String toBase(String decimalStr, int base) {
        java.math.BigInteger num = new java.math.BigInteger(decimalStr);
        return num.toString(base); // Convert to base 'b'
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3519_count_numbers_with_non_decreasing_digits/java/Solution3519_CountNumbersWithNonDecreasingDigits_Approach1Test.java)
- [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3519_count_numbers_with_non_decreasing_digits/java/Solution3519_CountNumbersWithNonDecreasingDigits_Approach2Test.java)
- [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3519_count_numbers_with_non_decreasing_digits/java/Solution3519_CountNumbersWithNonDecreasingDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
