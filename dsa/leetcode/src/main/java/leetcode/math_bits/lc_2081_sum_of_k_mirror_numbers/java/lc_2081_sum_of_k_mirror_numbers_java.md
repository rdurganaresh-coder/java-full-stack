<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2081 — Sum of k-Mirror Numbers

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2081** | 🔴 Hard | Math, Enumeration | [`Solution2081_SumOfKMirrorNumbers_Approach1.java`](./Solution2081_SumOfKMirrorNumbers_Approach1.java) · [`Solution2081_SumOfKMirrorNumbers_Approach2.java`](./Solution2081_SumOfKMirrorNumbers_Approach2.java) · [`Solution2081_SumOfKMirrorNumbers_Approach3.java`](./Solution2081_SumOfKMirrorNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-k-mirror-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **k-mirror number** is a **positive** integer **without leading zeros** that reads the same both forward and backward in base-10 **as well as** in base-k.

  * For example, `9` is a 2-mirror number. The representation of `9` in base-10 and base-2 are `9` and `1001` respectively, which read the same both forward and backward.
  * On the contrary, `4` is not a 2-mirror number. The representation of `4` in base-2 is `100`, which does not read the same both forward and backward.



Given the base `k` and the number `n`, return _the**sum** of the_ `n` _**smallest** k-mirror numbers_.

**Example 1:**
    
    
    **Input:** k = 2, n = 5
    **Output:** 25
    **Explanation:** The 5 smallest 2-mirror numbers and their representations in base-2 are listed as follows:
      base-10    base-2
        1          1
        3          11
        5          101
        7          111
        9          1001
    Their sum = 1 + 3 + 5 + 7 + 9 = 25. 
    

**Example 2:**
    
    
    **Input:** k = 3, n = 7
    **Output:** 499
    **Explanation:** The 7 smallest 3-mirror numbers are and their representations in base-3 are listed as follows:
      base-10    base-3
        1          1
        2          2
        4          11
        8          22
        121        11111
        151        12121
        212        21212
    Their sum = 1 + 2 + 4 + 8 + 121 + 151 + 212 = 499.
    

**Example 3:**
    
    
    **Input:** k = 7, n = 17
    **Output:** 20379000
    **Explanation:** The 17 smallest 7-mirror numbers are:
    1, 2, 3, 4, 5, 6, 8, 121, 171, 242, 292, 16561, 65656, 2137312, 4602064, 6597956, 6958596
    

**Constraints:**

  * `2 <= k <= 9`
  * `1 <= n <= 30`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2081_SumOfKMirrorNumbers_Approach1.java`](./Solution2081_SumOfKMirrorNumbers_Approach1.java)

```java
import java.util.*;

public class Solution2081_SumOfKMirrorNumbers_Approach1 {

    private int[] digit = new int[100];

    public long kMirror(int k, int n) {
        int left = 1,
            count = 0;
        long ans = 0;
        while (count < n) {
            int right = left * 10;
            // op = 0 indicates enumerating odd-length palindromes
            // op = 1 indicates enumerating even-length palindromes
            for (int op = 0; op < 2; ++op) {
                // enumerate i'
                for (int i = left; i < right && count < n; ++i) {
                    long combined = i;
                    int x = (op == 0 ? i / 10 : i);
                    while (x > 0) {
                        combined = combined * 10 + (x % 10);
                        x /= 10;
                    }
                    if (isPalindrome(combined, k)) {
                        ++count;
                        ans += combined;
                    }
                }
            }
            left = right;
        }
        return ans;
    }

    private boolean isPalindrome(long x, int k) {
        int length = -1;
        while (x > 0) {
            ++length;
            digit[length] = (int) (x % k);
            x /= k;
        }
        for (int i = 0, j = length; i < j; ++i, --j) {
            if (digit[i] != digit[j]) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2081_SumOfKMirrorNumbers_Approach2.java`](./Solution2081_SumOfKMirrorNumbers_Approach2.java)

```java
import java.util.*;

public class Solution2081_SumOfKMirrorNumbers_Approach2 {

    public long kMirror(int k, int n) {
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += ans[k - 2][i];
        }
        return sum;
    }

    private static final long[][] ans = {
        {
            1L,
            3L,
            5L,
            7L,
            9L,
            33L,
            99L,
            313L,
            585L,
            717L,
            7447L,
            9009L,
            15351L,
            32223L,
            39993L,
            53235L,
            53835L,
            73737L,
            585585L,
            1758571L,
            1934391L,
            1979791L,
            3129213L,
            5071705L,
            5259525L,
            5841485L,
            13500531L,
            719848917L,
            910373019L,
            939474939L,
        },
        {
            1L,
            2L,
            4L,
            8L,
            121L,
            151L,
            212L,
            242L,
            484L,
            656L,
            757L,
            29092L,
            48884L,
            74647L,
            75457L,
            76267L,
            92929L,
            93739L,
            848848L,
            1521251L,
            2985892L,
            4022204L,
            4219124L,
            4251524L,
            4287824L,
            5737375L,
            7875787L,
            7949497L,
            27711772L,
            83155138L,
        },
        {
            1L,
            2L,
            3L,
            5L,
            55L,
            373L,
            393L,
            666L,
            787L,
            939L,
            7997L,
            53235L,
            55255L,
            55655L,
            57675L,
            506605L,
            1801081L,
            2215122L,
            3826283L,
            3866683L,
            5051505L,
            5226225L,
            5259525L,
            5297925L,
            5614165L,
            5679765L,
            53822835L,
            623010326L,
            954656459L,
            51717171715L,
        },
        {
            1L,
            2L,
            3L,
            4L,
            6L,
            88L,
            252L,
            282L,
            626L,
            676L,
            1221L,
            15751L,
            18881L,
            10088001L,
            10400401L,
            27711772L,
            30322303L,
            47633674L,
            65977956L,
            808656808L,
            831333138L,
            831868138L,
            836131638L,
            836181638L,
            2512882152L,
            2596886952L,
            2893553982L,
            6761551676L,
            12114741121L,
            12185058121L,
        },
        {
            1L,
            2L,
            3L,
            4L,
            5L,
            7L,
            55L,
            111L,
            141L,
            191L,
            343L,
            434L,
            777L,
            868L,
            1441L,
            7667L,
            7777L,
            22022L,
            39893L,
            74647L,
            168861L,
            808808L,
            909909L,
            1867681L,
            3097903L,
            4232324L,
            4265624L,
            4298924L,
            4516154L,
            4565654L,
        },
        {
            1L,
            2L,
            3L,
            4L,
            5L,
            6L,
            8L,
            121L,
            171L,
            242L,
            292L,
            16561L,
            65656L,
            2137312L,
            4602064L,
            6597956L,
            6958596L,
            9470749L,
            61255216L,
            230474032L,
            466828664L,
            485494584L,
            638828836L,
            657494756L,
            858474858L,
            25699499652L,
            40130703104L,
            45862226854L,
            61454945416L,
            64454545446L,
        },
        {
            1L,
            2L,
            3L,
            4L,
            5L,
            6L,
            7L,
            9L,
            121L,
            292L,
            333L,
            373L,
            414L,
            585L,
            3663L,
            8778L,
            13131L,
            13331L,
            26462L,
            26662L,
            30103L,
            30303L,
            207702L,
            628826L,
            660066L,
            1496941L,
            1935391L,
            1970791L,
            4198914L,
            55366355L,
        },
        {
            1L,
            2L,
            3L,
            4L,
            5L,
            6L,
            7L,
            8L,
            191L,
            282L,
            373L,
            464L,
            555L,
            646L,
            656L,
            6886L,
            25752L,
            27472L,
            42324L,
            50605L,
            626626L,
            1540451L,
            1713171L,
            1721271L,
            1828281L,
            1877781L,
            1885881L,
            2401042L,
            2434342L,
            2442442L,
        },
    };
}
```

### 💡 Approach 3: Mirror half-digits, form palindromes, validate base-k, fast mathematics, elegant O(10⁵). 🚀✨🔢😊 — [`Solution2081_SumOfKMirrorNumbers_Approach3.java`](./Solution2081_SumOfKMirrorNumbers_Approach3.java)

#### 📝 Explanation

**1. 📝 Problem Understanding**
We need to find the **sum** of the first `n` positive integers that are palindromes **both** in base-10 and in base-k.

* These special numbers are called **k-mirror numbers**.
* For example, when `k=3` and `n=7`, the first seven 3-mirror numbers are

  because each reads the same forward/backward in decimal **and** in base-3.

---

**2. 💡 Intuition (WHY we thought this 😊)**

* 🔍 **Brute-force**: test every integer `x = 1, 2, 3…` by converting to string in base-10 and base-k, checking palindrome → **too slow**!
* ✨ **Key insight**: *Only* decimal palindromes can become k-mirrors, so **generate** them directly, in ascending order, by “mirroring half their digits.”
* 🎯 Then test each palindrome once in base-k. We stop after collecting the first `n`.

---

**3. 🧠 Logic Breakdown (HOW we thought this 🛠️)**

1. **State variables**

   * `req = n` 🔄 remaining k-mirrors to find
   * `ans = 0` ➕ running sum
2. **Generate decimal palindromes**

   * Maintain two arrays of “seeds”:

   * To **build** each L-digit palindrome:

     1. Extract the `ceil(L/2)` digits of `numArr[idx]` into `arr[0…ceil(L/2)−1]`
     2. **Mirror** them into `arr[ceil(L/2)…L−1]`
   * Convert `arr[]` → a `long pal`.
3. **Check base-k palindrome**

   * Convert `pal` to base-k digits and verify.
   * If ✅: `ans += pal`, `req--`. If `req == 0`, stop.
4. **Advance to next palindrome seed**

   * If the current seed is **all 9’s** (e.g. 9, 99, 999):

     * Increase `L` by 1, compute the new seed accordingly.
   * Else simply `numArr[idx]++`, keep the same `L`.

---

**step‐by‐step walkthrough**

 illustrating with the running example **k = 3, n = 7**.

---

**🚀 Step 1: Initialization**

* **A** & **B**: `ans` accumulates the sum; `req` counts down from 7→0.
* **C**: We’ll treat these two arrays like a FIFO “stack” of upcoming palindromes to build.
* **D**: The smallest base-10 palindrome is 1 (a single digit), so we start with left half = 1, size = 1.
* **E**: `idx` points to where we’ll push the *next* palindrome parameters.

|       Var | Value After Init |
| --------: | :--------------- |
|     `ans` | 0                |
|     `req` | 7                |
|  `numArr` | \[1, …]          |
| `sizeArr` | \[1, …]          |
|     `idx` | 1                |

---

**🔄 Step 2: Pop the Next Palindrome Parameters**

* We `--idx` first, then read `(num, size)`.
* **Iteration 1**: `idx` goes from 1→0, so `(num=1, size=1)`.
* **Why a stack not queue?** Either works since we enqueue exactly one per pop; LIFO behaves as FIFO here.

---

**🛠️ Step 3: Extract Decimal Digits & Detect “All Nine”**

* **len** = number of digits of `num`.

  * For `num=1`, `len=1`.
* We fill `arr[len−1]` down to `arr[0]` with those digits.

  * Now `arr=[1]`.
* We also set `isAllNine=false` because digit=1≠9.

---

**🔄 Step 4: Mirror Left Half into Right Half**

* `kIdx = len - 1` marks the boundary: positions `0…kIdx` are our “left half.”
* We copy them in reverse order to positions `size−1…kIdx+1`.
* **For size=1**: `j=0`, `kIdx=0` → `j>kIdx` false → no mirroring → `arr` stays `[1]`.
* **For size=3** and `arr=[1,2,_]`:

  * `j=2`, `kIdx=1`, `i=0` → copy `arr[0]→arr[2]` → gets `[1,2,1]`.

---

**🔍 Step 5: Convert to `long number`**

* Build the actual integer from its digit array.
* **Iteration 1**: `arr=[1]` → `number=1`.

---

**🔄 Step 6: Check Base-k Palindrome**

* We convert `number` into base-k digits in `buf[0…idx−1]`, then run a two-pointer palindrome check.
* **Iteration 1**: `number=1` → `buf=[1]` → palindrome ✓ → `ans=1, req=6`.

---

**🔄 Step 7: Enqueue the Next Palindrome Parameters**

---

**🚀 Transitioning from All-9’s Palindromes**

When you generate a decimal palindrome and discover **all its digits are 9**, you’ve just built the **largest** palindrome of that length. To continue in ascending order, you must:

1. **Increase the total length** from `L` to `L+1`.
2. **Compute the smallest “left half”** for the new length, then mirror it.

---

**🎯 Why the Formula Works**

* **OldSize = L (all 9’s)**

  * Palindrome = `999…999` (L digits)
  * Left-half `num` has ⌈L/2⌉ digits, all 9’s.

* **NewSize = L + 1**

  * If **L is odd** (e.g. 3 → newSize=4):

    * Old left-half had 2 digits (⌈3/2⌉=2).
    * `(num + 1)` becomes 100 (3 digits), but we need exactly 2 digits → **divide by 10**.
    * → new left-half = `(99 + 1) / 10 = 10` → mirror → **1001**.

  * If **L is even** (e.g. 4 → newSize=5):

    * Old left-half had 2 digits.
    * `(num + 1)` = 100 (3 digits), which matches ⌈5/2⌉=3 → **use directly**.
    * → mirror → **10001**.

---

**🔑 Examples**

| L | num | Old Pal | NewSize | NewLeft      | New Pal |
| - | --- | ------- | ------- | ------------ | ------- |
| 3 | 99  | 999     | 4       | (99+1)/10=10 | 1001    |
| 4 | 99  | 9999    | 5       | 99+1=100     | 10001   |

By this **odd/even** trick, your next palindrome is always the smallest of the new length, preserving **ascending order**. 🎉

---

**▶️ Complete Trace for k=3, n=7**

| Step | Pop `(num,size)` | Build `arr` & `isAllNine` | `number` |  base-3 | Valid? | ans | req | Next `(num,size)` |
| :--: | :--------------: | :-----------------------: | :------: | :-----: | :----: | :-: | :-: | :---------------: |
|   1  |       (1,1)      |        `[1]`, false       |     1    |   `1`   |    ✅   |  1  |  6  |       (2,1)       |
|   2  |       (2,1)      |        `[2]`, false       |     2    |   `2`   |    ✅   |  3  |  5  |       (3,1)       |
|   3  |       (3,1)      |        `[3]`, false       |     3    |   `10`  |    ❌   |  3  |  5  |       (4,1)       |
|   4  |       (4,1)      |        `[4]`, false       |     4    |   `11`  |    ✅   |  7  |  4  |       (5,1)       |
|   5  |       (5,1)      |        `[5]`, false       |     5    |   `12`  |    ❌   |  7  |  4  |       (6,1)       |
|   6  |       (6,1)      |        `[6]`, false       |     6    |   `20`  |    ❌   |  7  |  4  |       (7,1)       |
|   7  |       (7,1)      |        `[7]`, false       |     7    |   `21`  |    ❌   |  7  |  4  |       (8,1)       |
|   8  |       (8,1)      |        `[8]`, false       |     8    |   `22`  |    ✅   |  15 |  3  |       (9,1)       |
|   9  |       (9,1)      |        `[9]`, true        |     9    |  `100`  |    ❌   |  15 |  3  |     **(0,2)**     |
|  10  |       (0,2)      |    `[0,0]`, true? false   |     0    |   `0`   |    ❌   |  15 |  3  |       (1,2)       |
|  11  |       (1,2)      |       `[1,1]`, false      |    11    |  `102`  |    ❌   |  15 |  3  |       (2,2)       |
|  12  |       (2,2)      |       `[2,2]`, false      |    22    |  `211`  |    ❌   |  15 |  3  |       (3,2)       |
|   …  |         …        |             …             |     …    |    …    |    …   |  …  |  …  |         …         |
|  15  |       (5,2)      |       `[5,5]`, false      |    55    |  `1201` |    ❌   |  15 |  3  |       (6,2)       |
|  19  |       (9,2)      |       `[9,9]`, true       |    99    | `10100` |    ❌   |  15 |  3  |       (1,3)       |
|  20  |       (1,3)      |      `[1,0,1]`, false     |    101   | `10202` |    ❌   |  15 |  3  |       (2,3)       |
|  21  |       (2,3)      |      `[2,1,2]`, false     |    212   | `21212` |    ✅   | 27? |  2? |         …         |

> We stop once **7** valid numbers are found: steps **1,2,4,8,12,15,21** → **sum = 499**.

---

**🔑 What’s happening at **every** step?**

1. **Pop** a pair `(num,size)` describing the *next* palindrome to build.
2. **Extract** `len` digits from `num` into `arr[0…len−1]`.
3. **Detect** if every digit was 9 (so we know when to bump the length).
4. **Mirror** the left half into the right half to complete the palindrome.
5. **Convert** that digit array into the integer `number`.
6. **Check** if `number` is palindromic in base-k. If yes → add to `ans`, decrement `req`.
7. **Compute** the *next* `(numArr[idx], sizeArr[idx])`:

   * If we exhausted all palindromes of this `size` (`isAllNine`=true) → move to `size+1`.
   * Else → same `size`, just `num+1`.
8. **Repeat** until `req` hits zero.

---
---

---

**⏱️ Complexity & Summary**

* **Time**: \~`n` palindromes, each built in O(digits) and tested in O(logₖ number) → **O(n)** for `n≤30`.
* **Space**: O(1) extra beyond fixed arrays and small buffers.

By walking *every* single line and iteration, you can see precisely how your code marches through the decimal-palindrome space, tests in base-k, and accumulates the sum of the first `n` k-mirror numbers.

---

**7. 📌 Summary**

* 🌟 **Generate** only decimal palindromes by mirroring half their digits.
* 🔢 **Test** each in base-k exactly once.
* ⏹ **Stop** after collecting `n` results.
* This yields a **fast**, **elegant**, and **easy-to-implement** solution for `n ≤ 30`, `k ≤ 9`.

---

**8. 🚫 Edge Cases & Common Mistakes**

* ❌ *Leading zeros*: don’t pad seeds—start at the smallest non-zero for each length.
* ❌ *All-9’s bump*: must correctly handle seed = 9, 99, 999 → next length.
* ❌ *Mirroring indices off-by-one*: ensure half-length and full-length match exactly.
* ❌ *Overflow*: but with max \~14 decimal digits, `long` is safe.

---

💬 *Comment below if you have questions or need help!*

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-mirror-numbers/solutions/6874949/)_

```java
import java.util.*;

public class Solution2081_SumOfKMirrorNumbers_Approach3 {
     static int req;
    static long ans;

    static public long kMirror(int k, int n) {
        ans = 0;
        req = n;
        int[] numArr = new int[1000000];
        int[] sizeArr = new int[1000000];
        numArr[0] = 1;
        sizeArr[0] = 1;
        int idx = 1;
        while (req > 0) {
            int num = numArr[--idx], size = sizeArr[idx];

            int[] arr = new int[size];
            int temp = num;
            int len = 0;
            while(temp > 0){
                len++;
                temp /= 10;
            }
            temp = num;
            int i = len - 1, kIdx = i, j = size - 1;
            boolean isAllNine = true;

            while (i >= 0) {
                arr[i] = temp % 10;
                if (arr[i] != 9)
                    isAllNine = false;
                temp /= 10;
                i--;
            }
            i = 0;
            while (j > kIdx) {
                arr[j--] = arr[i++];
            }

            long number = getLong(arr);
            if (isBaseKPalindrome(number, k)) {
                ans += number;
                req--;
                if (req == 0) break;
            }

            if (isAllNine) {
                int nextSize = size + 1;
                int nextNum = (size % 2 == 1) ? ((num + 1) / 10) : (num + 1);
                numArr[idx] = nextNum;
                sizeArr[idx] = nextSize;
            } else {
                numArr[idx] = num + 1;
                sizeArr[idx] = size ;
            }
            idx++;
        }

        return ans;
    }

    private static boolean isBaseKPalindrome(long num, int k) {
        long[] buf = new long[64];
        int idx = 0;
        while (num > 0) {
            buf[idx++] = num % k;
            num /= k;
        }
        return isPalindrome(buf, idx);
    }

    private static boolean isPalindrome(long[] array, int len) {
        int i = 0, j = len - 1;
        while (i < j) {
            if (array[i] != array[j])
                return false;
            i++;
            j--;
        }
        return true;
    }

    private static long getLong(int[] arr) {
        long num = 0;
        for (int d : arr) {
            num = num * 10l + (long) d;
        }
        return num;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2081_SumOfKMirrorNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2081_sum_of_k_mirror_numbers/java/Solution2081_SumOfKMirrorNumbers_Approach1Test.java)
- [`Solution2081_SumOfKMirrorNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2081_sum_of_k_mirror_numbers/java/Solution2081_SumOfKMirrorNumbers_Approach2Test.java)
- [`Solution2081_SumOfKMirrorNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2081_sum_of_k_mirror_numbers/java/Solution2081_SumOfKMirrorNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
