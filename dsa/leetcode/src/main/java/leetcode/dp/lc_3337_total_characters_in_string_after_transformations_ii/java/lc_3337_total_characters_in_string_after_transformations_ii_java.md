<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3337 — Total Characters in String After Transformations II

### *Dynamic Programming · Hash Table, Math, String, Dynamic Programming, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3337** | 🔴 Hard | Hash Table, Math, String, Dynamic Programming, Counting | [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1.java`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1.java) · [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2.java`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2.java) · [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3.java`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/total-characters-in-string-after-transformations-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters, an integer `t` representing the number of **transformations** to perform, and an array `nums` of size 26. In one **transformation** , every character in `s` is replaced according to the following rules:

  * Replace `s[i]` with the **next** `nums[s[i] - 'a']` consecutive characters in the alphabet. For example, if `s[i] = 'a'` and `nums[0] = 3`, the character `'a'` transforms into the next 3 consecutive characters ahead of it, which results in `"bcd"`.
  * The transformation **wraps** around the alphabet if it exceeds `'z'`. For example, if `s[i] = 'y'` and `nums[24] = 3`, the character `'y'` transforms into the next 3 consecutive characters ahead of it, which results in `"zab"`.



Return the length of the resulting string after **exactly** `t` transformations.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "abcyy", t = 2, nums = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,2]

**Output:** 7

**Explanation:**

  * **First Transformation (t = 1):**

    * `'a'` becomes `'b'` as `nums[0] == 1`
    * `'b'` becomes `'c'` as `nums[1] == 1`
    * `'c'` becomes `'d'` as `nums[2] == 1`
    * `'y'` becomes `'z'` as `nums[24] == 1`
    * `'y'` becomes `'z'` as `nums[24] == 1`
    * String after the first transformation: `"bcdzz"`
  * **Second Transformation (t = 2):**

    * `'b'` becomes `'c'` as `nums[1] == 1`
    * `'c'` becomes `'d'` as `nums[2] == 1`
    * `'d'` becomes `'e'` as `nums[3] == 1`
    * `'z'` becomes `'ab'` as `nums[25] == 2`
    * `'z'` becomes `'ab'` as `nums[25] == 2`
    * String after the second transformation: `"cdeabab"`
  * **Final Length of the string:** The string is `"cdeabab"`, which has 7 characters.




**Example 2:**

**Input:** s = "azbk", t = 1, nums = [2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2]

**Output:** 8

**Explanation:**

  * **First Transformation (t = 1):**

    * `'a'` becomes `'bc'` as `nums[0] == 2`
    * `'z'` becomes `'ab'` as `nums[25] == 2`
    * `'b'` becomes `'cd'` as `nums[1] == 2`
    * `'k'` becomes `'lm'` as `nums[10] == 2`
    * String after the first transformation: `"bcabcdlm"`
  * **Final Length of the string:** The string is `"bcabcdlm"`, which has 8 characters.




**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.
  * `1 <= t <= 10^9`
  * `nums.length == 26`
  * `1 <= nums[i] <= 25`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1.java`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1.java)

```java
import java.util.*;

public class Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1 {

    private static final int MOD = (int) 1e9 + 7;
    private static final int L = 26;

    private static class Mat {

        int[][] a = new int[L][L];

        Mat() {}

        Mat(Mat copyFrom) {
            for (int i = 0; i < L; i++) {
                System.arraycopy(copyFrom.a[i], 0, this.a[i], 0, L);
            }
        }

        Mat mul(Mat other) {
            Mat result = new Mat();
            for (int i = 0; i < L; i++) {
                for (int j = 0; j < L; j++) {
                    for (int k = 0; k < L; k++) {
                        result.a[i][j] = (int) ((result.a[i][j] +
                                (long) this.a[i][k] * other.a[k][j]) %
                            MOD);
                    }
                }
            }
            return result;
        }
    }

    /* identity matrix */
    private Mat I() {
        Mat m = new Mat();
        for (int i = 0; i < L; i++) {
            m.a[i][i] = 1;
        }
        return m;
    }

    /* matrix exponentiation by squaring */
    private Mat quickmul(Mat x, int y) {
        Mat ans = I();
        Mat cur = new Mat(x);
        while (y > 0) {
            if ((y & 1) == 1) {
                ans = ans.mul(cur);
            }
            cur = cur.mul(cur);
            y >>= 1;
        }
        return ans;
    }

    public int lengthAfterTransformations(String s, int t, List<Integer> nums) {
        Mat T = new Mat();
        for (int i = 0; i < L; i++) {
            for (int j = 1; j <= nums.get(i); j++) {
                T.a[(i + j) % L][i] = 1;
            }
        }

        Mat res = quickmul(T, t);
        int[] f = new int[L];
        for (char ch : s.toCharArray()) {
            f[ch - 'a']++;
        }
        int ans = 0;
        for (int i = 0; i < L; i++) {
            for (int j = 0; j < L; j++) {
                ans = (int) ((ans + (long) res.a[i][j] * f[j]) % MOD);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Matrix Exponentation |✅Explained Step-Wise [C++/Python/Java] — [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2.java`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We're given a string `s` an array `nums` and a integer `t` where, we need to perform `t` operations on the string `s`.
- In every operations we need to replace every `s[i]` in string `s` by `nums[s[i] - 'a'] consecutive characters after `s[i]`.
- After `t` such operations we need to return the length of the string modulo 1e9 + 7.
---
**🚀 Using Matrix Exponentiation Approach**

- We model `t` rounds of character shifts as **matrix exponentiation** over a 26*26 transition matrix.
- Then we apply the powered matrix to a `1*26` frequency vector of `s` to get final counts.

**1️⃣ Step 1 → Build Transition Matrix**

- We create a `26×26` matrix where `transform[i][j]` is the count of ways letter `i` can become letter `j` in one step.
- `(i + 1 + shift) % 26` handles the circular shift through ‘a’–‘z’.
---
**2️⃣ Step 2 → Exponentiate Transition Matrix**

- We compute `matrix^exp % mod` in $$O(log \ exp)$$ by repeated squaring.
- `result` starts as the identity matrix, then multiplies in whenever the current bit of `exp` is 1.
---
**3️⃣ Step 3 → Matrix Multiplication**

- Multiplies two matrices `A(r × c)` and `B(c × cB)` under modulo.
---
**4️⃣ Step 4 → Build Initial Frequency Vector**

- Creates a `1×26` row vector where `freq[0][i]` is the count of letter `i` in the original string `s`.
---
**5️⃣ Step 5 → Apply Powered Matrix & Sum**

- First exponentiate the transition matrix to `t`.
- Then apply it to `freq` to get the counts after `t` transformations.
- Finally **sum all** entries of `freq[0]` modulo `1e9 + 7` to get the answer.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-ii/solutions/6742258/)_

```java
import java.util.*;

public class Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2 {
    private static final int mod = 1000000007;

    private long[][] multiplyMatrices(long[][] A, long[][] B) {
        int rowsA = A.length, colsA = A[0].length, colsB = B[0].length;
        long[][] result = new long[rowsA][colsB];
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                long sum = 0;
                for (int k = 0; k < colsA; k++) {
                    sum = (sum + (A[i][k] * B[k][j]) % mod) % mod;
                }
                result[i][j] = sum;
            }
        }
        return result;
    }

    private long[][] powerMatrix(long[][] matrix, long exponent) {
        int n = matrix.length;
        long[][] result = new long[n][n];
        for (int i = 0; i < n; i++) result[i][i] = 1;
        while (exponent > 0) {
            if ((exponent & 1) == 1) result = multiplyMatrices(result, matrix);
            matrix = multiplyMatrices(matrix, matrix);
            exponent >>= 1;
        }
        return result;
    }

    public int lengthAfterTransformations(String s, int t, List<Integer> nums) {
        long[][] transform = new long[26][26];
        for (int i = 0; i < 26; i++) {
            for (int shift = 0; shift < nums.get(i); shift++) {
                transform[i][(i + 1 + shift) % 26]++;
            }
        }
        transform = powerMatrix(transform, t);
        long[][] freq = new long[1][26];
        for (char ch : s.toCharArray()) {
            freq[0][ch - 'a']++;
        }
        freq = multiplyMatrices(freq, transform);
        long total = 0;
        for (long cnt : freq[0]) {
            total = (total + cnt) % mod;
        }
        return (int)total;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3.java`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3.java)

#### 📝 Explanation

----
----

---

**🧠 **Intuition**

Instead of simulating transformations step by step (which becomes inefficient for large `t`), we use **matrix exponentiation**. Each transformation step can be represented as a matrix multiplication, and raising this transformation matrix to the power `t` simulates all `t` steps efficiently.

---

**🧭 **Approach**

1. **Matrix Representation of Rules:**
   Build a `26x26` matrix `T` where `T[i][j]` indicates how character `i` contributes to character `j` after **one transformation**. This is built based on the `nums` list, where `nums[i]` tells how many positions ahead `i` can go.

2. **Matrix Exponentiation:**
   Compute `T^t` using fast exponentiation (divide-and-conquer) to simulate all `t` transformation steps efficiently.

3. **Count Initial Characters:**
   Count how many times each character appears in the original string `s`.

4. **Final Transformation:**
   Multiply the initial frequency vector with the powered transformation matrix to get the final count of each character after `t` transformations.

5. **Sum Resulting Lengths:**
   Add up all the transformed character counts to get the final length of the string after transformations.

---

**Purpose of each function**

---

**1. `getTransformationMatrix(List<int> nums)`**

**Purpose**

Creates a **26×26 transformation matrix `T`**, where each row corresponds to a position (0 to 25), and the number at each position indicates how many ways one can reach another position using the steps allowed by `nums`.

**Logic**

* For each index `i` in the input list `nums`:

  * It loops through all valid steps from 1 to `nums[i]`.
  * For each step, it increments the count of transitions from index `i` to `(i + step) % 26`.

**Code Explanation**

**Example**

If `nums = [2, 0, 1, ...]`, for index `0`, we can go to:

* `(0 + 1) % 26 = 1`
* `(0 + 2) % 26 = 2`

So `T[0][1]++` and `T[0][2]++`.

---

**2. `getIdentityMatrix(int size)`**

**Purpose**

Creates a square **identity matrix** of the given size.

**Identity Matrix Definition**

A square matrix `I` is an identity matrix if:

* `I[i][i] = 1` for all `i`
* All other entries are 0

**3. `matrixMult(List<List<int>> A, List<List<int>> B)`**

**Purpose**

Performs **matrix multiplication** between matrices `A` and `B`, both of size `N × N`, and returns the result modulo `MOD`.

**Formula**

For matrix `C = A × B`:

**4. `matrixPow(List<List<int>> M, int n)`**

**Purpose**

Computes the **n-th power of matrix `M`** using **fast exponentiation** (a divide-and-conquer approach), modulo `MOD`.

**Key Idea**

* If `n == 0`, return identity matrix.
* If `n` is odd, return `M * matrixPow(M, n - 1)`
* If `n` is even, compute `half = matrixPow(M, n / 2)` and return `half * half`

**🧠 Summary**

| Function                        | Description                                                                            |
| ------------------------------- | -------------------------------------------------------------------------------------- |
| `getTransformationMatrix(nums)` | Builds a 26×26 matrix showing how steps can move from index to index, based on `nums`. |
| `getIdentityMatrix(size)`       | Generates an identity matrix of given size.                                            |
| `matrixMult(A, B)`              | Multiplies two matrices modulo `MOD`.                                                  |
| `matrixPow(M, n)`               | Raises matrix `M` to the power `n` using fast exponentiation.                          |

---

**⏱️ **Complexity**

* **Time Complexity:**

  * Building the matrix: **O(26 × max(nums))**
  * Matrix exponentiation: **O(26³ × log t)**
  * Final multiplication: **O(26²)**
  * So overall: **O(26³ × log t) ≈ constant** for practical purposes

* **Space Complexity:**

  * **O(26²)** for storing matrices

> This approach is highly optimized for large `t`, making it preferable over brute-force simulation.

---

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-ii/solutions/6742827/)_

```java
import java.util.*;

public class Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3 {
    static final int MOD = 1_000_000_007;

    public int lengthAfterTransformations(String s, int t, int[] nums) {
        int[][] T = getTransformationMatrix(nums);
        int[][] poweredT = matrixPow(T, t);
        int[] count = new int[26];
        int[] lengths = new int[26];

        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < 26; j++) {
                lengths[j] = (int)((lengths[j] + 1L * count[i] * poweredT[i][j]) % MOD);
            }
        }

        int total = 0;
        for (int len : lengths) {
            total = (total + len) % MOD;
        }

        return total;
    }

    private int[][] getTransformationMatrix(int[] nums) {
        int[][] T = new int[26][26];
        for (int i = 0; i < nums.length; i++) {
            for (int step = 1; step <= nums[i]; step++) {
                T[i][(i + step) % 26]++;
            }
        }
        return T;
    }

    private int[][] getIdentityMatrix(int size) {
        int[][] I = new int[size][size];
        for (int i = 0; i < size; i++) {
            I[i][i] = 1;
        }
        return I;
    }

    private int[][] matrixMult(int[][] A, int[][] B) {
        int size = A.length;
        int[][] C = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                long sum = 0;
                for (int k = 0; k < size; k++) {
                    sum = (sum + 1L * A[i][k] * B[k][j]) % MOD;
                }
                C[i][j] = (int)sum;
            }
        }
        return C;
    }

    private int[][] matrixPow(int[][] M, int n) {
        if (n == 0) return getIdentityMatrix(M.length);
        if (n % 2 == 1) return matrixMult(M, matrixPow(M, n - 1));
        int[][] half = matrixPow(M, n / 2);
        return matrixMult(half, half);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3337_total_characters_in_string_after_transformations_ii/java/Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1Test.java)
- [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3337_total_characters_in_string_after_transformations_ii/java/Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2Test.java)
- [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3337_total_characters_in_string_after_transformations_ii/java/Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
