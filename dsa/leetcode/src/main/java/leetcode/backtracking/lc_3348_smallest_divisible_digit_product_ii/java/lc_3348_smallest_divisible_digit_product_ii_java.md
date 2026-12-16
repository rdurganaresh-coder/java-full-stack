<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #3348 — Smallest Divisible Digit Product II

### *Backtracking · Math, String, Backtracking, Greedy, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3348** | 🔴 Hard | Math, String, Backtracking, Greedy, Number Theory | [`Solution3348_SmallestDivisibleDigitProductIi_Approach1.java`](./Solution3348_SmallestDivisibleDigitProductIi_Approach1.java) · [`Solution3348_SmallestDivisibleDigitProductIi_Approach2.java`](./Solution3348_SmallestDivisibleDigitProductIi_Approach2.java) · [`Solution3348_SmallestDivisibleDigitProductIi_Approach3.java`](./Solution3348_SmallestDivisibleDigitProductIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-divisible-digit-product-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num` which represents a **positive** integer, and an integer `t`.

A number is called **zero-free** if _none_ of its digits are 0.

Return a string representing the **smallest** **zero-free** number greater than or equal to `num` such that the **product of its digits** is divisible by `t`. If no such number exists, return `"-1"`.

**Example 1:**

**Input:** num = "1234", t = 256

**Output:** "1488"

**Explanation:**

The smallest zero-free number that is greater than 1234 and has the product of its digits divisible by 256 is 1488, with the product of its digits equal to 256.

**Example 2:**

**Input:** num = "12355", t = 50

**Output:** "12355"

**Explanation:**

12355 is already zero-free and has the product of its digits divisible by 50, with the product of its digits equal to 150.

**Example 3:**

**Input:** num = "11111", t = 26

**Output:** "-1"

**Explanation:**

No number greater than 11111 has the product of its digits divisible by 26.

**Constraints:**

  * `2 <= num.length <= 2 * 10^5`
  * `num` consists only of digits in the range `['0', '9']`.
  * `num` does not contain leading zeros.
  * `1 <= t <= 10^14`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3348_SmallestDivisibleDigitProductIi_Approach1.java`](./Solution3348_SmallestDivisibleDigitProductIi_Approach1.java)

```java
import java.util.*;

public class Solution3348_SmallestDivisibleDigitProductIi_Approach1 {

    public String smallestNumber(String num, long t) {
        long temp = t;
        for (int i = 2; i <= 9; i++) {
            while (temp % i == 0) {
                temp /= i;
            }
        }
        if (temp > 1) {
            return "-1";
        }

        int n = num.length();
        long[] rem = new long[n + 1];
        rem[0] = t;
        int pos = n - 1;

        char[] numChars = num.toCharArray();
        for (int i = 0; i < n; i++) {
            if (numChars[i] == '0') {
                pos = i;
                break;
            }
            rem[i + 1] = rem[i] / gcd(rem[i], numChars[i] - '0');
        }

        if (rem[n] == 1) {
            return num;
        }

        for (int i = pos; i >= 0; i--) {
            while (++numChars[i] <= '9') {
                long tNow = rem[i] / gcd(rem[i], numChars[i] - '0');
                int k = 9;

                for (int j = n - 1; j > i; j--) {
                    while (tNow % k != 0) {
                        k--;
                    }
                    tNow /= k;
                    numChars[j] = (char) ('0' + k);
                }

                if (tNow == 1) {
                    return new String(numChars);
                }
            }
        }

        StringBuilder ans = new StringBuilder();
        long originalT = t;
        for (int i = 9; i > 1; i--) {
            while (originalT % i == 0) {
                ans.append((char) ('0' + i));
                originalT /= i;
            }
        }

        int padding = Math.max(n + 1 - ans.length(), 0);
        for (int i = 0; i < padding; i++) {
            ans.append('1');
        }

        return ans.reverse().toString();
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
```

### 💡 Approach 2: 125ms | Beats 32.76% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3348_SmallestDivisibleDigitProductIi_Approach2.java`](./Solution3348_SmallestDivisibleDigitProductIi_Approach2.java)

#### 📝 Explanation

---

**Approach**

1. Factorize `t` into counts of `2`, `3`, `5`, and `7`.
2. If `t` still has a remainder greater than `1`, return `"-1"`.
3. Precompute a small DP table that tells us the minimum digits needed to cover any required amount of `2`s and `3`s.
4. Precompute how much each digit from `0` to `9` contributes to the prime factors.
5. Check whether `num` itself is already valid and zero-free.
6. If not, scan from right to left and try increasing one digit.
7. For each candidate replacement digit, check whether the remaining suffix can still satisfy the factor requirements.
8. If yes, build the suffix greedily using the smallest possible digits.
9. If no position works, build a longer valid string from scratch.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-divisible-digit-product-ii/solutions/8446429/)_

```java
import java.util.*;

public class Solution3348_SmallestDivisibleDigitProductIi_Approach2 {
    public String smallestNumber(String num, long t) {
        int req2 = 0, req3 = 0, req5 = 0, req7 = 0;
        long temp = t;
        while (temp % 2 == 0) { temp /= 2; req2++; }
        while (temp % 3 == 0) { temp /= 3; req3++; }
        while (temp % 5 == 0) { temp /= 5; req5++; }
        while (temp % 7 == 0) { temp /= 7; req7++; }
        if (temp > 1) return "-1";

        int[][] dp = new int[60][40];
        for (int i = 0; i < 60; ++i) {
            for (int j = 0; j < 40; ++j) {
                dp[i][j] = 1000000000;
            }
        }
        dp[0][0] = 0;
        
        int[][] trans = {{1, 0}, {0, 1}, {2, 0}, {1, 1}, {3, 0}, {0, 2}};
        for (int i = 0; i < 60; ++i) {
            for (int j = 0; j < 40; ++j) {
                if (dp[i][j] == 1000000000) continue;
                for (int[] tr : trans) {
                    int ni = Math.min(59, i + tr[0]);
                    int nj = Math.min(39, j + tr[1]);
                    dp[ni][nj] = Math.min(dp[ni][nj], dp[i][j] + 1);
                }
            }
        }
        
        for (int i = 59; i >= 0; --i) {
            for (int j = 39; j >= 0; --j) {
                if (i < 59) dp[i][j] = Math.min(dp[i][j], dp[i + 1][j]);
                if (j < 39) dp[i][j] = Math.min(dp[i][j], dp[i][j + 1]);
            }
        }

        int[] F2 = {0, 0, 1, 0, 2, 0, 1, 0, 3, 0};
        int[] F3 = {0, 0, 0, 1, 0, 0, 1, 0, 0, 2};
        int[] F5 = {0, 0, 0, 0, 0, 1, 0, 0, 0, 0};
        int[] F7 = {0, 0, 0, 0, 0, 0, 0, 1, 0, 0};

        int n = num.length();
        boolean hasZero = false;
        int firstZero = n;
        for (int i = 0; i < n; ++i) {
            if (num.charAt(i) == '0') {
                hasZero = true;
                firstZero = i;
                break;
            }
        }

        if (!hasZero) {
            int r2 = req2, r3 = req3, r5 = req5, r7 = req7;
            for (int i = 0; i < n; i++) {
                int d = num.charAt(i) - '0';
                r2 = Math.max(0, r2 - F2[d]);
                r3 = Math.max(0, r3 - F3[d]);
                r5 = Math.max(0, r5 - F5[d]);
                r7 = Math.max(0, r7 - F7[d]);
            }
            if (r2 == 0 && r3 == 0 && r5 == 0 && r7 == 0) return num;
        }

        int limit = Math.min(n - 1, firstZero);
        int p2 = 0, p3 = 0, p5 = 0, p7 = 0;
        for (int i = 0; i < limit; ++i) {
            int d = num.charAt(i) - '0';
            p2 += F2[d];
            p3 += F3[d];
            p5 += F5[d];
            p7 += F7[d];
        }

        for (int i = limit; i >= 0; --i) {
            int startD = (num.charAt(i) - '0') + 1;
            for (int d = startD; d <= 9; ++d) {
                int n2 = Math.max(0, req2 - p2 - F2[d]);
                int n3 = Math.max(0, req3 - p3 - F3[d]);
                int n5 = Math.max(0, req5 - p5 - F5[d]);
                int n7 = Math.max(0, req7 - p7 - F7[d]);
                int L = n - 1 - i;
                
                if (n7 + n5 + dp[n2][n3] <= L) {
                    StringBuilder ans = new StringBuilder(num.substring(0, i));
                    ans.append(d);
                    int rem2 = n2, rem3 = n3, rem5 = n5, rem7 = n7;
                    for (int pos = 0; pos < L; ++pos) {
                        for (int x = 1; x <= 9; ++x) {
                            int nn2 = Math.max(0, rem2 - F2[x]);
                            int nn3 = Math.max(0, rem3 - F3[x]);
                            int nn5 = Math.max(0, rem5 - F5[x]);
                            int nn7 = Math.max(0, rem7 - F7[x]);
                            if (nn7 + nn5 + dp[nn2][nn3] <= L - 1 - pos) {
                                ans.append(x);
                                rem2 = nn2; rem3 = nn3; rem5 = nn5; rem7 = nn7;
                                break;
                            }
                        }
                    }
                    return ans.toString();
                }
            }
            if (i > 0) {
                int d = num.charAt(i - 1) - '0';
                p2 -= F2[d];
                p3 -= F3[d];
                p5 -= F5[d];
                p7 -= F7[d];
            }
        }

        int minLenNeeded = req7 + req5 + dp[req2][req3];
        int M = Math.max(n + 1, minLenNeeded);
        StringBuilder ans = new StringBuilder();
        int rem2 = req2, rem3 = req3, rem5 = req5, rem7 = req7;
        
        for (int pos = 0; pos < M; ++pos) {
            for (int x = 1; x <= 9; ++x) {
                int nn2 = Math.max(0, rem2 - F2[x]);
                int nn3 = Math.max(0, rem3 - F3[x]);
                int nn5 = Math.max(0, rem5 - F5[x]);
                int nn7 = Math.max(0, rem7 - F7[x]);
                if (nn7 + nn5 + dp[nn2][nn3] <= M - 1 - pos) {
                    ans.append(x);
                    rem2 = nn2; rem3 = nn3; rem5 = nn5; rem7 = nn7;
                    break;
                }
            }
        }
        return ans.toString();
    }
}
```

### 💡 Approach 3:  Smallest Divisible Digit Product II | Animation + Visual Explanation | Greedy + Prime Factorization — [`Solution3348_SmallestDivisibleDigitProductIi_Approach3.java`](./Solution3348_SmallestDivisibleDigitProductIi_Approach3.java)

#### 📝 Explanation

---

**Intuition**

The product of digits can only contain the prime factors:

So the first step is to factorize `t`.

If `t` contains any prime other than these four, the answer is impossible.

Instead of checking every possible number (which is impossible), we greedily build the **smallest valid number**.

The idea is:

- Convert `t` into required prime counts.
- Try to keep the original number unchanged.
- If needed, increase one digit.
- Fill the remaining suffix with the smallest possible digits that satisfy the remaining prime factors.

This guarantees the lexicographically smallest valid answer.

---

**Approach**

**Step 1 — Prime Factorize `t`**

Break `t` into

Example

If anything remains after factorization,

because digits can never produce that prime.

---

**Step 2 — Check Minimum Required Length**

Using the remaining prime counts,

calculate the minimum number of digits required.

For example,

instead of

Similarly,

This helps keep the answer as short as possible.

---

**Step 3 — Try to Keep the Original Number**

Traverse the digits from left to right.

For every digit,

remove its prime contribution.

If all required primes are already satisfied,

the original number is already valid.

Return it.

---

**Step 4 — Increase One Digit**

If the current number cannot satisfy the requirement,

move from right to left.

Try increasing one digit.

For every new digit,

check

If yes,

build the smallest possible suffix.

---

**Step 5 — Build the Smallest Suffix**

Use larger composite digits whenever possible.

Example

instead of using many small digits.

Finally,

fill any remaining positions with

because they don't affect the digit product and keep the number lexicographically smallest.

---

**Complexity**

Let **n** be the length of `num`.

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(n)`

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-divisible-digit-product-ii/solutions/8444352/)_

```java
import java.util.*;

public class Solution3348_SmallestDivisibleDigitProductIi_Approach3 {
    int primes[] = new int[] { 2, 3, 5, 7 };
    int maxPrime = primes[primes.length - 1];

    public String smallestNumber(String num, long t) {
        int primeCount[] = new int[maxPrime + 1];
        int numLength = num.length();
        int minLength;
        int firstZeroIndexFromLeft = 0;

        for (int prime : primes) {
            while (t % prime == 0) {
                t /= prime;
                primeCount[prime]++;
            }
        }

        if (t != 1) {
            return "-1";
        }

        minLength = getMinLength(primeCount);

        if (numLength < minLength) {
            return buildSuffix(primeCount, minLength, new char[minLength]);
        }

        char[] result = new char[numLength + 1];

        for (int i = 0; firstZeroIndexFromLeft < numLength
                && (result[++i] = num.charAt(firstZeroIndexFromLeft)) != '0'; firstZeroIndexFromLeft++) {
            logNum(primeCount, result[i], -1);
        }

        if (getMinLength(primeCount) == 0) {
            if (firstZeroIndexFromLeft == numLength) {
                return num;
            }
            Arrays.fill(result, ++firstZeroIndexFromLeft, result.length, '1');
            return new String(result, 1, numLength);
        }

        for (int last = numLength - 1, end = Math.min(firstZeroIndexFromLeft, last); end >= 0; end--) {
            for (logNum(primeCount, result[end + 1], 1); ++result[end + 1] <= '9'; logNum(primeCount, result[end + 1], 1)) {
                logNum(primeCount, result[end + 1], -1);
                if (getMinLength(primeCount) <= last - end) {
                    return buildSuffix(primeCount, last - end, result);
                }
            }
        }

        return buildSuffix(primeCount, result.length, result);
    }

    void logNum(int[] primeCount, int num, int value) {
        if (num < '2') {
            return;
        }

        if (num == '9') {
            primeCount[3] += value << 1;
        } else if (num == '4') {
            primeCount[2] += value << 1;
        } else if (num == '8') {
            primeCount[2] += value * 3;
        } else if (num == '6') {
            primeCount[2] += value;
            primeCount[3] += value;
        } else {
            primeCount[num - '0'] += value;
        }
    }

    String buildSuffix(int[] primeCount, int targetLength, char[] result) {
        int index = result.length;

        while (primeCount[3] > 1) {
            primeCount[3] -= 2;
            result[--index] = '9';
        }

        while (primeCount[2] > 2) {
            primeCount[2] -= 3;
            result[--index] = '8';
        }

        while (primeCount[7]-- > 0) {
            result[--index] = '7';
        }

        if (primeCount[2] > 0 && primeCount[3] > 0) {
            result[--index] = '6';
            primeCount[2]--;
            primeCount[3]--;
        }

        while (primeCount[5]-- > 0) {
            result[--index] = '5';
        }

        while (primeCount[2] > 1) {
            primeCount[2] -= 2;
            result[--index] = '4';
        }

        while (primeCount[3] > 0) {
            primeCount[3]--;
            result[--index] = '3';
        }

        while (primeCount[2] > 0) {
            primeCount[2]--;
            result[--index] = '2';
        }

        while (index + targetLength != result.length) {
            result[--index] = '1';
        }

        return targetLength == result.length ? new String(result) : new String(result, 1, result.length - 1);
    }

    int getMinLength(int[] primeCount) {
        int count2 = Math.max(0, primeCount[2]);
        int count3 = Math.max(0, primeCount[3]);
        int count23 = (count3 & 1) + (count2 % 3);

        return (count3 >> 1) + (count2 / 3) + Math.max(0, primeCount[7]) + Math.max(0, primeCount[5])
                + (count23 == 3 ? 2 : count23 > 0 ? 1 : 0);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3348_SmallestDivisibleDigitProductIi_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_3348_smallest_divisible_digit_product_ii/java/Solution3348_SmallestDivisibleDigitProductIi_Approach1Test.java)
- [`Solution3348_SmallestDivisibleDigitProductIi_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_3348_smallest_divisible_digit_product_ii/java/Solution3348_SmallestDivisibleDigitProductIi_Approach2Test.java)
- [`Solution3348_SmallestDivisibleDigitProductIi_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_3348_smallest_divisible_digit_product_ii/java/Solution3348_SmallestDivisibleDigitProductIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
