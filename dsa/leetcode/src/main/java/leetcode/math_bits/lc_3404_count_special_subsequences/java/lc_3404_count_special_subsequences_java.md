<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3404 — Count Special Subsequences

### *Bit Manipulation & Math · Array, Hash Table, Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3404** | 🟡 Medium | Array, Hash Table, Math, Enumeration | [`Solution3404_CountSpecialSubsequences_Approach1.java`](./Solution3404_CountSpecialSubsequences_Approach1.java) · [`Solution3404_CountSpecialSubsequences_Approach2.java`](./Solution3404_CountSpecialSubsequences_Approach2.java) · [`Solution3404_CountSpecialSubsequences_Approach3.java`](./Solution3404_CountSpecialSubsequences_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-special-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of positive integers.

A **special subsequence** is defined as a subsequence of length 4, represented by indices `(p, q, r, s)`, where `p < q < r < s`. This subsequence **must** satisfy the following conditions:

  * `nums[p] * nums[r] == nums[q] * nums[s]`
  * There must be _at least_ **one** element between each pair of indices. In other words, `q - p > 1`, `r - q > 1` and `s - r > 1`.



Return the _number_ of different **special** **subsequences** in `nums`.

**Example 1:**

**Input:** nums = [1,2,3,4,3,6,1]

**Output:** 1

**Explanation:**

There is one special subsequence in `nums`.

  * `(p, q, r, s) = (0, 2, 4, 6)`: 
    * This corresponds to elements `(1, 3, 3, 1)`.
    * `nums[p] * nums[r] = nums[0] * nums[4] = 1 * 3 = 3`
    * `nums[q] * nums[s] = nums[2] * nums[6] = 3 * 1 = 3`



**Example 2:**

**Input:** nums = [3,4,3,4,3,4,3,4]

**Output:** 3

**Explanation:**

There are three special subsequences in `nums`.

  * `(p, q, r, s) = (0, 2, 4, 6)`: 
    * This corresponds to elements `(3, 3, 3, 3)`.
    * `nums[p] * nums[r] = nums[0] * nums[4] = 3 * 3 = 9`
    * `nums[q] * nums[s] = nums[2] * nums[6] = 3 * 3 = 9`
  * `(p, q, r, s) = (1, 3, 5, 7)`: 
    * This corresponds to elements `(4, 4, 4, 4)`.
    * `nums[p] * nums[r] = nums[1] * nums[5] = 4 * 4 = 16`
    * `nums[q] * nums[s] = nums[3] * nums[7] = 4 * 4 = 16`
  * `(p, q, r, s) = (0, 2, 5, 7)`: 
    * This corresponds to elements `(3, 3, 4, 4)`.
    * `nums[p] * nums[r] = nums[0] * nums[5] = 3 * 4 = 12`
    * `nums[q] * nums[s] = nums[2] * nums[7] = 3 * 4 = 12`



**Constraints:**

  * `7 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: [O(n^2)] DP for ratios — [`Solution3404_CountSpecialSubsequences_Approach1.java`](./Solution3404_CountSpecialSubsequences_Approach1.java)

#### 📝 Explanation

**Intuition**

Let's reorganize the constraint to `nums[q] / nums[p]==nums[r] / nums[s]`.

**Approach**

Iterating for index `q` in reverse. At each point we can count number of all the ratios for all the pairs `(r,s)` where `r > q + 2`.
We basically combine 2 DPs together with it. Our iteration is at the same time for index `q` and index `r`.
Then we can easily get the number of matching pairs using DP table.

**Complexity**

- Time complexity:
$$O(n ^ 2)$$

- Space complexity:
$$O(n ^ 2)$$

_Explanation source: [original post](https://leetcode.com/problems/count-special-subsequences/solutions/6199504/)_

```java
import java.util.*;

public class Solution3404_CountSpecialSubsequences_Approach1 {
    public long numberOfSubsequences(int[] nums) {
        long res = 0;
        Map<Double, Long> dp = new HashMap<>();
        for (int r = nums.length - 3; r >= 4; r--) {
            for (int s = r + 2; s < nums.length; s++) {
                double ratio = nums[r] / (double) nums[s];
                dp.put(ratio, dp.getOrDefault(ratio, 0L) + 1L);
            }
            int q = r - 2;
            for (int p = 0; p < q - 1; p++) {
                double ratio = nums[q] / (double) nums[p];
                res += dp.getOrDefault(ratio, 0L);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 🔥Beats 100 % 🔥 | Sliding Window | ✔️ Most Optimized Solution ✔️ | — [`Solution3404_CountSpecialSubsequences_Approach2.java`](./Solution3404_CountSpecialSubsequences_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem asks us to find special **subsequences** where the product of elements at indices `𝑝` and `𝑟` equals the product at indices `𝑞` and `𝑠`. A **naive approach** to iterate through all `quadruples` would be computationally expensive. Instead, we use an optimized **sliding window approach.**

**Approach**

`Step 1` **Initialization :**
- Create a 2D array `gcdMemo` for **memoizing GCD values** to speed up repeated **GCD calculations**.
- Define a helper function `normalize(x, y)` to reduce the pair `(𝑥 ,𝑦)`to its smallest ratio using their `GCD`.

`Step 2` **Outer Loop for 𝑟 :**
- Fix `𝑟`, the index separating the left `(𝑝,𝑞)` and right `(𝑟,𝑠)`subsequences.

`Step 3` **Sliding Window for 𝑞 :**
- As `𝑞` slides from the left to `𝑟 − 1 `:
    - Update the **frequency map** `pairCount` to count the **normalized pairs** `(𝑛𝑢𝑚𝑠[𝑝], 𝑛𝑢𝑚𝑠[𝑞])` for all valid `𝑝 < 𝑞`

`Step 4` **Count Matching Pairs :**
- For each ``𝑠 > 𝑟 + 1``, calculate the normalized pair `(𝑛𝑢𝑚𝑠[𝑟],𝑛𝑢𝑚𝑠[𝑠])`
- Check if this pair exists in the `frequency map`. If it does, `add` its `count` to the `result`.

`Step 5` **Repeat for All Valid 𝑟 :**
- Reset the `frequency map` for each new `𝑟` to only `count` valid pairs from the **current sliding window**.

`Step 6` **Return Result :**
- The `sum` of all **matching pairs** is the total number of **special subsequences**.

**Complexity**

- Time complexity : $$O(n^2 * log(max(nums)))$$
- Space complexity : $$O(10^6) + O(n^2)$$

_Explanation source: [original post](https://leetcode.com/problems/count-special-subsequences/solutions/6199570/)_

```java
import java.util.*;

public class Solution3404_CountSpecialSubsequences_Approach2
{
    // GCD memoization table
    private int[][] gcdMemo;

    public Solution3404_CountSpecialSubsequences_Approach2()
    {
        // Step 1: Initialize the GCD memoization table with -1
        gcdMemo = new int[1001][1001];
        for (int[] row : gcdMemo)
        {
            Arrays.fill(row, -1); // Fill with -1 to signify uncomputed values
        }
    }

    // Step 2: Define a memoized GCD function
    private int memoizedGCD(int a, int b)
    {
        if (a == 0)
        {
            return b; // Base case: GCD of (0, b) is b
        }
        if (b == 0)
        {
            return a; // Base case: GCD of (a, 0) is a
        }
        if (gcdMemo[a][b] != -1)
        {
            return gcdMemo[a][b];
        }

        return gcdMemo[a][b] = memoizedGCD(b, a % b); // Compute and store the result
    }

    // Step 3: Normalize a pair (x, y) to its smallest ratio using GCD
    private int[] normalize(int x, int y)
    {
        int gcd = memoizedGCD(x, y); // Compute the GCD of x and y
        return new int[]{x / gcd, y / gcd}; // Return the reduced pair
    }

    public long numberOfSubsequences(int[] nums)
    {
        int n = nums.length; // Step 4: Length of the input array
        if (n == 0)
        {
            return 0; // Handle edge case for an empty array
        }

        int maxVal = Arrays.stream(nums).max().orElse(0);
        Map<String, Integer> pairCount = new HashMap<>();
        long result = 0;
        int q = 0; 

        // Step 5: Outer loop to iterate over all possible values of r
        for (int r = 0; r < n; ++r)
        {
            // Step 6: Move q to r - 1 and count all valid pairs (nums[p], nums[q])
            while (q + 1 < r)
            {
                for (int p = 0; p < q - 1; ++p)
                {
                    int[] key = normalize(nums[p], nums[q]); // Normalize (nums[p], nums[q])
                    String keyString = key[0] + "," + key[1]; // Convert normalized pair to string
                    pairCount.put(keyString, pairCount.getOrDefault(keyString, 0) + 1); // Update frequency
                }
                ++q; // Move q forward
            }

            // Step 7: Count matching pairs for s > r + 1
            for (int s = r + 2; s < n; ++s)
            {
                int[] key = normalize(nums[s], nums[r]); 
                String keyString = key[0] + "," + key[1]; 
                result += pairCount.getOrDefault(keyString, 0);
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: O(n^2.logn) || Map + Binary Search || Wasted lot of time looking for dp|| use GCD for unique ratios — [`Solution3404_CountSpecialSubsequences_Approach3.java`](./Solution3404_CountSpecialSubsequences_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n^2.logn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$

_Explanation source: [original post](https://leetcode.com/problems/count-special-subsequences/solutions/6199759/)_

```java
import java.util.*;

public class Solution3404_CountSpecialSubsequences_Approach3 {
       static public long numberOfSubsequences(int[] nums) {
        HashMap<Long, ArrayList<Integer[]>> mh = new HashMap<>();
        HashMap<Long, Long> match = new HashMap<>();
        int n = nums.length;

        long factor = 100000;
        for (int i = 0; i < n; i++) {
            for (int j = i + 2; j < n; j++) {
                long x = gcd(nums[i], nums[j]);
                long a = nums[i] / x;
                long b = nums[j] / x;
                long pairKey = encodePair(a, b, factor);
                long revPairKey = encodePair(b, a, factor);

                match.put(pairKey, revPairKey);
                mh.computeIfAbsent(pairKey, k -> new ArrayList<>()).add(new Integer[] { i, j });
            }
        }

        long ans = 0;
        for (Long key : mh.keySet()) {
            long temp = 0;
            Long revKey = match.get(key);

            if (mh.containsKey(revKey)) {
                for (Integer[] pair : mh.get(key)) {
                    int xx = upperBound(mh.get(revKey), pair[1] + 1);
                    if (xx >= 0) {
                        ans += mh.get(revKey).size() - xx;
                        temp += mh.get(revKey).size() - xx;
                    }
                }
            }
        }

        return ans;
    }

    static long encodePair(long a, long b, long factor) {
        return a * factor + b;
    }

    static int upperBound(ArrayList<Integer[]> list, int key) {
        int start = 0, end = list.size() - 1, ans = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (list.get(mid)[0] > key) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3404_CountSpecialSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3404_count_special_subsequences/java/Solution3404_CountSpecialSubsequences_Approach1Test.java)
- [`Solution3404_CountSpecialSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3404_count_special_subsequences/java/Solution3404_CountSpecialSubsequences_Approach2Test.java)
- [`Solution3404_CountSpecialSubsequences_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3404_count_special_subsequences/java/Solution3404_CountSpecialSubsequences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
