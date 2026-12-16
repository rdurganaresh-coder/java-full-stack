<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2654 — Minimum Number of Operations to Make All Array Elements Equal to 1

### *Bit Manipulation & Math · Array, Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2654** | 🟡 Medium | Array, Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1.java`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1.java) · [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2.java`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2.java) · [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3.java`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of **positive** integers. You can do the following operation on the array **any** number of times:

  * Select an index `i` such that `0 <= i < n - 1` and replace either of `nums[i]` or `nums[i+1]` with their gcd value.



Return _the**minimum** number of operations to make all elements of _`nums` _equal to_`1`. If it is impossible, return `-1`.

The gcd of two integers is the greatest common divisor of the two integers.

**Example 1:**
    
    
    **Input:** nums = [2,6,3,4]
    **Output:** 4
    **Explanation:** We can do the following operations:
    - Choose index i = 2 and replace nums[2] with gcd(3,4) = 1. Now we have nums = [2,6,1,4].
    - Choose index i = 1 and replace nums[1] with gcd(6,1) = 1. Now we have nums = [2,1,1,4].
    - Choose index i = 0 and replace nums[0] with gcd(2,1) = 1. Now we have nums = [1,1,1,4].
    - Choose index i = 2 and replace nums[3] with gcd(1,4) = 1. Now we have nums = [1,1,1,1].
    

**Example 2:**
    
    
    **Input:** nums = [2,10,6,14]
    **Output:** -1
    **Explanation:** It can be shown that it is impossible to make all the elements equal to 1.
    

**Constraints:**

  * `2 <= nums.length <= 50`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1.java`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1.java)

```java
import java.util.*;

public class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1 {

    public int minOperations(int[] nums) {
        int n = nums.length;
        int num1 = 0;
        int g = 0;
        for (int x : nums) {
            if (x == 1) {
                num1++;
            }
            g = gcd(g, x);
        }
        if (num1 > 0) {
            return n - num1;
        }
        if (g > 1) {
            return -1;
        }

        int minLen = n;
        for (int i = 0; i < n; i++) {
            int currentGcd = 0;
            for (int j = i; j < n; j++) {
                currentGcd = gcd(currentGcd, nums[j]);
                if (currentGcd == 1) {
                    minLen = Math.min(minLen, j - i + 1);
                    break;
                }
            }
        }
        return minLen + n - 2;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
```

### 💡 Approach 2: Minimum Number of Operations to Make All Array Elements Equal to 1 | Java — [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2.java`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2.java)

#### 📝 Explanation

**Intuition**

- We need to make all elements in the array equal to 1 using the minimum number of operations.
If there’s already at least one `1` in the array, we can easily convert all other elements to `1` because taking the GCD with 1 always gives 1.
Hence, the minimum operations in that case is simply the count of non-one elements.

- If there are no 1s, we must find the smallest subarray whose GCD becomes 1.
Once we obtain a single 1, we can propagate it to the rest of the array in `(n - 1)` additional operations.

---

**Approach**

1. Count the number of elements equal to 1.
   - If at least one exists, return `n - ones` as the answer.
2. Otherwise, for each index `i`, compute the GCD of subarrays starting from `i` until it becomes 1.
   - Keep track of the minimum length of such a subarray.
3. If no subarray GCD becomes 1, return `-1`.
4. Otherwise, the result is the minimum subarray length (to create one `1`) plus `(n - 1)` (to make all elements `1`).

**Complexity**

- Time complexity: $$O(N^(2^)Logm)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/solutions/7342627/)_

```java
import java.util.*;

public class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2 {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int ones = 0;
        for (int x : nums) {
            if (x == 1) ones++;
        }
        if (ones > 0) return n - ones;

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int g = nums[i];
            for (int j = i + 1; j < n; j++) {
                g = gcd(g, nums[j]);
                if (g == 1) {
                    ans = Math.min(ans, j - i);
                    break;
                }
            }
        }
        if (ans == Integer.MAX_VALUE) return -1;
        return ans + n - 1;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
```

### 💡 Approach 3: Easy Intuitive Approach || GCD || C++ || Java || Python — [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3.java`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks for the minimum number of operations to make all elements in the array equal to 1.
The key observation is that if any element in the array is already `1`, we can easily turn all other elements into `1` using that as a base — since `gcd(1, x) = 1` for any `x`.
Otherwise, we need to find the shortest subarray whose GCD becomes `1`, because that subarray can be used to create one `1`, and then use it to convert the rest of the elements.

**Approach**

1. Check if the array already contains any `1`.
   - If yes, the number of operations required is the count of non-`1` elements (since we can convert them using the existing `1`s).
2. Otherwise, compute the overall GCD of the array.
   - If the GCD of the entire array is not `1`, it is impossible to make all elements `1`, so return `-1`.
3. If the overall GCD is `1`, find the shortest subarray whose GCD becomes `1`.
   - This represents the minimum number of steps needed to generate the first `1`.
   - Once we have one `1`, the rest of the elements can be turned into `1` in `(n - 1)` operations.
4. Return the total operations as the length of that shortest subarray minus one (to get one `1`) plus `(n - 1)`.

**Complexity**

- **Time Complexity:** O(n²) — we may need to check all subarrays until we find the one with GCD = 1.
- **Space Complexity:** O(1) — only a few integer variables are used.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/solutions/7342769/)_

```java
import java.util.*;

public class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3 {
    public int minOperations(int[] nums) {
        int gcd = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                int ans = 0;
                for (int x : nums) {
                    if (x != 1) ans++;
                }
                return ans;
            }
            if (i < nums.length - 1)
                gcd = gcd(gcd, nums[i + 1]);
        }

        if (gcd != 1) return -1;

        int ans = (int) 1e9;
        for (int i = 0; i < nums.length; i++) {
            int g = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                g = gcd(g, nums[j]);
                if (g == 1) {
                    ans = Math.min(ans, j - i - 1 + nums.length);
                    break;
                }
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal/java/Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1Test.java)
- [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal/java/Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2Test.java)
- [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal/java/Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
