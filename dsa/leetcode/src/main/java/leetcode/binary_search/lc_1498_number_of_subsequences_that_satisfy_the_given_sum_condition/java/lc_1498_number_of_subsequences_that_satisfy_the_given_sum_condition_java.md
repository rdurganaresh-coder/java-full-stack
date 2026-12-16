<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1498 — Number of Subsequences That Satisfy the Given Sum Condition

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1498** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting | [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1.java`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1.java) · [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2.java`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2.java) · [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3.java`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `target`.

Return _the number of**non-empty** subsequences of _`nums` _such that the sum of the minimum and maximum element on it is less or equal to_`target`. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [3,5,6,7], target = 9
    **Output:** 4
    **Explanation:** There are 4 subsequences that satisfy the condition.
    [3] -> Min value + max value <= target (3 + 3 <= 9)
    [3,5] -> (3 + 5 <= 9)
    [3,5,6] -> (3 + 6 <= 9)
    [3,6] -> (3 + 6 <= 9)
    

**Example 2:**
    
    
    **Input:** nums = [3,3,6,8], target = 10
    **Output:** 6
    **Explanation:** There are 6 subsequences that satisfy the condition. (nums can have repeated numbers).
    [3] , [3] , [3,3], [3,6] , [3,6] , [3,3,6]
    

**Example 3:**
    
    
    **Input:** nums = [2,3,3,4,6,7], target = 12
    **Output:** 61
    **Explanation:** There are 63 non-empty subsequences, two of them do not satisfy the condition ([6,7], [7]).
    Number of valid subsequences (63 - 2 = 61).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= target <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 99.52% 🔥 | 🌟 O(N * Log N) 🌟 | 🔥 Greedy 🔥 — [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1.java`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1.java)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

You're given a `list` of **numbers and need to count how many non-empty subsequences have the** `sum` of their **smallest** and **largest** elements `<= target` value. To solve this efficiently, **first sort the array so it's easy to identify the smallest and largest elements using two pointers** — one starting from the beginning **smallest** and one from the end **largest**. If the `sum` of the two is within the `target`, then all **combinations of elements between them form valid subsequences**, and the total `count` of these is $$2^{(right - left)}$$. We add this to our `result` and move the `left` pointer **forward**. If the `sum` is too large, we move the `right` pointer `backward`. To speed up the calculation of $$2^k$$, we precompute powers of `2`, and since the **count can be very large, we return the** `result` modulo `1_000_000_007`.

**📜🔢 Approach**

`Step 1` **Sort the Array**
- **Sorting helps because once sorted**, the **smallest element** in a **subsequence** will be at the `left` and the **largest at the** `right`.
- **Sorting ensures we can evaluate** `min` and `max` in a valid **window**.

`Step 2` **Precompute Powers of 2**
- Since we’re dealing with **combinations** like **subsets**
- For `k` elements, there are $$2^k$$ ways to **form subsets**.
- To quickly **calculate** $$2^{(right - left)}$$
- we precompute `powers of 2` up to length `n` using **modular arithmetic**.

`Step 3` **Initialize Two Pointers**

- `left` starts at `0` **smallest number**
- `right` starts at `n - 1` **largest number**

`Step 4` **Traverse Using Two Pointers**

- While `left <= right`:
	- If `nums[left] + nums[right] <= target`:
		- All **combinations of elements between** `left` and `right` are **valid**.
		- Add $$2^{(right - left)}$$ to $$result$$.
		- Move `left` pointer one step `right`.
	- Else:
		- **Sum** too big
		- Move `right` one step `left` **try a smaller max**.

`Step 5` **Return Result with Modulo**

- Return final `result` modulo $$10^9 + 7$$

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

You're given a `list` of **numbers and need to count how many non-empty subsequences have the** `sum` of their **smallest** and **largest** elements `<= target` value. Isko efficiently solve karne ke liye, **pehle array ko sort karte hain taaki smallest aur largest elements ko two pointers se identify karna easy ho** — ek pointer start mein hota hai **smallest** ke liye aur ek end mein **largest** ke liye. Agar `sum` dono ka `target` ke andar aata hai, toh us range ke beech ke saare elements ke **combinations valid subsequences banate hain**, aur unka total `count` hota hai $$2^{(right - left)}$$. Hum is count ko `result` mein add kar dete hain aur `left` pointer ko **aage badhate hain**. Agar `sum` zyada ho jata hai, toh `right` pointer ko `peeche le jate hain`. $$2^k$$ ko fast compute karne ke liye, hum powers of `2` ko pehle se hi precompute kar lete hain, aur kyunki final **count kaafi bada ho sakta hai, hum** `result` ko `1_000_000_007` se modulo karke return karte hain.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Sort the Array**
- **Sorting isliye karte hain kyunki once sorted**, har **subsequence ka smallest element** hamesha `left` pe hoga aur **largest** hoga `right` pe.
- **Sorting se yeh ensure hota hai ki hum easily** `min` aur `max` ko ek valid **window** mein evaluate kar sakein.

`Step 2` **Precompute Powers of 2**
- Kyunki hum **combinations** ke saath deal kar rahe hain jaise ki **subsets**
- Agar `k` elements hain, toh unke $$2^k$$ subsets ban sakte hain.
- $$2^{(right - left)}$$ ko **fast calculate** karne ke liye
- Hum `powers of 2` ko pehle se hi compute kar lete hain up to length `n` using **modular arithmetic**.

`Step 3` **Initialize Two Pointers**
- `left` ko `0` se start karte hain, jo hoga **smallest number**
- `right` ko `n - 1` pe rakhte hain, jo hoga **largest number**

`Step 4` **Traverse Using Two Pointers**
- Jab tak `left <= right`:
    - Agar `nums[left] + nums[right] <= target`:
        - Toh `left` aur `right` ke beech ke saare elements ke **combinations valid hote hain**
        - $$2^{(right - left)}$$ ko $$result$$ mein add karte hain
        - `left` pointer ko ek step `right` le jaate hain
    - Nahi toh:
        - **Sum** zyada ho gaya hai
        - `right` pointer ko ek step `left` le jaate hain taaki **chhota max try kar sakein**

`Step 5` **Return Result with Modulo**
- Final `result` ko $$10^9 + 7$$ se modulo karke return karte hain

**⏳📊 Complexity**

- **Time Complexity** : $$O(N * Log N)$$
- **Space Complexity** : $$O(N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/solutions/6897467/)_

```java
import java.util.*;

public class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1 
{
    public int numSubseq(int[] nums, int target) 
    {
        final int MOD = 1_000_000_007;
        int n = nums.length;

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: Precompute powers of 2 up to n
        int[] powers = new int[n];
        powers[0] = 1;
        for (int i = 1; i < n; i++) 
        {
            powers[i] = (powers[i - 1] * 2) % MOD;
        }

        // Step 3: Initialize two pointers
        int left = 0;
        int right = n - 1;
        int result = 0;

        // Step 4: Two-pointer approach to count valid subsequences
        while (left <= right) 
        {
            if (nums[left] + nums[right] <= target) 
            {
                // Step 4.1: All subsets between left and right are valid
                result = (result + powers[right - left]) % MOD;
                left++;
            } 
            else 
            {
                // Step 4.2: Try smaller max if condition fails
                right--;
            }
        }

        // Step 5: Return the result modulo 10^9 + 7
        return result;
    }
}
```

### 💡 Approach 2: Number of Subsequences That Satisfy the Given Sum Condition || 🔍 Binary Search || Beats 100% — [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2.java`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2.java)

#### 📝 Explanation

Given:
- An integer array `nums`
- An integer `target`

Return the number of **non-empty subsequences** where:

$$
\begin{aligned}
\text{min(subseq)} + \text{max(subseq)} \leq \text{target}
\end{aligned}
$$

Modulo:

$$
\begin{aligned}
10^9 + 7
\end{aligned}
$$

---

**Intuition**

We need to count the number of **non-empty subsequences** where the **sum of the smallest and largest element** in the subsequence is less than or equal to the given `target`.

Key Observations:
- Sorting helps in efficiently bounding min and max.
- Fix the smallest element at index `i`, then find the farthest index `j` such that `nums[i] + nums[j] <= target`.
- The number of valid subsequences from index `i` to `j` is:

$$
\begin{aligned}
\text{Total} = 2^{j - i}
\end{aligned}
$$

Each element between `i` and `j` can either be included or excluded (except `nums[i]`, which is fixed), leading to:
$$
\begin{aligned}
\text{Count} = 2^{j - i} \mod (10^9 + 7)
\end{aligned}
$$

---

**Algorithm**

1. Sort `nums`.
2. Precompute powers of 2 up to `n` modulo $10^9 + 7$.
3. Iterate `i` from `0` to `n - 1`, fix `nums[i]` as the minimum.
4. Use binary search to find the maximum index `j` such that
$$nums[i] + nums[j] <= target$$.
5. If `j >= i`, then add $2^{j - i}$ to the result.

---

**Math Formula**

If `nums[i]` is the smallest value in the subsequence and we find `j` as the largest index such that:

$$
\begin{aligned}
\text{nums}[i] + \text{nums}[j] \leq \text{target}
\end{aligned}
$$

Then the number of valid subsequences is:

$$
\begin{aligned}
\text{Count}_{i \to j} &= \sum_{k=0}^{j - i} \binom{j - i}{k} = 2^{j - i} \\
\text{Total Result} &= \sum_{i=0}^{n-1} \mathbf{1}_{j \geq i} \cdot 2^{j - i} \mod (10^9 + 7)
\end{aligned}
$$

Where $\mathbf{1}_{j \geq i}$ is an indicator function ensuring valid bounds.

---

$\textbf{Time Complexity}:\mathcal{O}(n \log n)$
$\textbf{Space Complexity}:\mathcal{O}(n )$

_Explanation source: [original post](https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/solutions/6897165/)_

```java
import java.util.*;

public class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2 {
    public int numSubseq(int[] nums, int target) {
        final int MOD = 1_000_000_007;
        Arrays.sort(nums);
        int n = nums.length;
        int[] pow2 = new int[n];
        pow2[0] = 1;
        for (int i = 1; i < n; i++) {
            pow2[i] = (pow2[i - 1] * 2) % MOD;
        }

        int res = 0;
        for (int i = 0; i < n; i++) {
            int want = target - nums[i];
            int idx = upperBound(nums, want);
            if (idx >= i) {
                res = (res + pow2[idx - i]) % MOD;
            }
        }

        return res;
    }

    private int upperBound(int[] A, int val) {
        int L = 0, H = A.length - 1, ans = -1;
        while (L <= H) {
            int M = L + (H - L) / 2;
            if (A[M] <= val) {
                ans = M;
                L = M + 1;
            } else {
                H = M - 1;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3.java`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3.java)

```java
import java.util.*;

public class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3 {
    public int numSubseq(int[] nums, int target) {
        int mod = 1000000007;
        int n = nums.length;
        Arrays.sort(nums);

        int[] pow2 = new int[n];
        pow2[0] = 1;
        for (int i = 1; i < n; i++) {
            pow2[i] = (pow2[i - 1] * 2) % mod;
        }

        int left = 0, right = n - 1;
        int count = 0;

        while (left <= right) {
            if (nums[left] + nums[right] <= target) {
                count = (count + pow2[right - left]) % mod;
                left++;
            } else {
                right--;
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition/java/Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1Test.java)
- [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition/java/Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2Test.java)
- [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition/java/Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
