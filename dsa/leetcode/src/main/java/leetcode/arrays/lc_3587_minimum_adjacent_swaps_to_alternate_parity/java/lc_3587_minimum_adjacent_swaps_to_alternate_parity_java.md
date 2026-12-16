<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3587 — Minimum Adjacent Swaps to Alternate Parity

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3587** | 🟡 Medium | Array, Greedy | [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.java`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.java) · [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2.java`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2.java) · [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3.java`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of **distinct** integers.

In one operation, you can swap any two **adjacent** elements in the array.

An arrangement of the array is considered **valid** if the parity of adjacent elements **alternates** , meaning every pair of neighboring elements consists of one even and one odd number.

Return the **minimum** number of adjacent swaps required to transform `nums` into any valid arrangement.

If it is impossible to rearrange `nums` such that no two adjacent elements have the same parity, return `-1`.

**Example 1:**

**Input:** nums = [2,4,6,5,7]

**Output:** 3

**Explanation:**

Swapping 5 and 6, the array becomes `[2,4,5,6,7]`

Swapping 5 and 4, the array becomes `[2,5,4,6,7]`

Swapping 6 and 7, the array becomes `[2,5,4,7,6]`. The array is now a valid arrangement. Thus, the answer is 3.

**Example 2:**

**Input:** nums = [2,4,5,7]

**Output:** 1

**Explanation:**

By swapping 4 and 5, the array becomes `[2,5,4,7]`, which is a valid arrangement. Thus, the answer is 1.

**Example 3:**

**Input:** nums = [1,2,3]

**Output:** 0

**Explanation:**

The array is already a valid arrangement. Thus, no operations are needed.

**Example 4:**

**Input:** nums = [4,5,6,8]

**Output:** -1

**Explanation:**

No valid arrangement is possible. Thus, the answer is -1.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * All elements in `nums` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Code with Example Walkthrough — [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.java`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.java)

#### 📝 Explanation

**Intuition**

**The code collects the indices of even and odd numbers and ensures their counts differ by at most one; otherwise, it returns -1. Then, it tries placing evens at even indices or at odd indices, whichever is valid. The helper function calculates the number of swaps needed to move elements to those target positions. The minimum number of swaps from the valid options is returned.**

**Approach**

**1. Goal**

**Rearrange the array so that adjacent elements have alternating parity (even-odd-even or odd-even-odd). The only allowed operation is swapping adjacent elements, and we want to find the minimum number of such swaps.**

**2. Collect Indices**

**Traverse the array and collect the indices of all even elements in one vector and all odd elements in another.**

**3. Check Feasibility**

**If the absolute difference in count between even and odd elements is greater than 1 (abs(even.size() - odd.size()) > 1), it is impossible to alternate them, so return -1.**

**4. Try Valid Arrangements**

- **There are only two valid alternating patterns:**

- **Even index → even number, Odd index → odd number (i.e., start with even)**

- **Even index → odd number, Odd index → even number (i.e., start with odd)**
- **We try both only if the number of even and odd elements allow them.**

**5. Helper Function (Swaps Calculation)**

**We use the helper function to calculate how many adjacent swaps are needed to move all even or all odd numbers to their target alternating positions:**

- **If we choose to start with an even number:**
**Then the even numbers must go to indices 0, 2, 4, ... (even indices), and odd numbers will go to 1, 3, 5, ...**
**So, for each even number, we compute abs(current_index - expected_even_index), and sum it up for all.**

- **If we choose to start with an odd number:**
**Then the odd numbers must go to indices 0, 2, 4, ... and even numbers to 1, 3, 5, ...**
**So, now we apply the same helper function to the odd indices vector, calculating the total distance to their new expected positions.**

**In both cases, the sum of these distances gives the total number of adjacent swaps needed (since one swap moves the element by one position). The code then returns the minimum of these two values.**

**Example  Walkthrough**

**Input: nums = [2, 4, 6, 5, 7]**

**Step 1: Separate even and odd indices**
- We traverse the array and collect the indices of even and odd numbers:
- Even numbers: 2, 4, 6 → indices = [0, 1, 2]
- Odd numbers: 5, 7 → indices = [3, 4]
- So we have:

                even = [0, 1, 2]
                odd = [3, 4]

**Step 2: Check if a valid alternating pattern is possible**
- We check the count of evens and odds:

                even.size() = 3
                odd.size() = 2
                abs(3 - 2) = 1 → valid (difference is ≤ 1)

**Step 3: Try both valid patterns and calculate swaps**
**We can try**

- **Case A: Start with even → even numbers go to positions 0, 2, 4**

- **Case B: Start with odd → odd numbers go to positions 0, 2, 4**

**We use the helper function**

**helper(vector<int> v) → returns sum(abs(v[i] - 2*i))**
**(v = list of original indices, i = target index for that parity)**

**Case A: Even numbers at positions 0, 2, 4**

**Now, target positions for evens = [0, 2, 4]**
**We compute:**

            abs(0 - 0) = 0
            abs(1 - 2) = 1
            abs(2 - 4) = 2
            Total = 0 + 1 + 2 = 3 swaps

**Case B: Odd numbers at positions 0, 2, 4**

**Target positions for odds = [0, 2]**
**We compute:**

            abs(3 - 0) = 3
            abs(4 - 2) = 2
            Total = 3 + 2 = 5 swaps

**Output: min(3,5) = 3**

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/solutions/6869432/)_

```java
import java.util.*;

public class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1 {
    public static int helper(List<Integer> indices) {
            int swaps = 0;
            for (int i = 0; i < indices.size(); i++) {
                swaps += Math.abs(indices.get(i) - 2 * i);
            }
            return swaps;
        }
    
        public static int minSwaps(int[] nums) {
            List<Integer> evenIndices = new ArrayList<>();
            List<Integer> oddIndices = new ArrayList<>();
    
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] % 2 == 0) {
                    evenIndices.add(i);
                } else {
                    oddIndices.add(i);
                }
            }
    
            int evenCount = evenIndices.size();
            int oddCount = oddIndices.size();
    
            if (Math.abs(evenCount - oddCount) > 1) {
                return -1;
            }
    
            int ans = Integer.MAX_VALUE;
    
            if (evenCount >= oddCount) {
                ans = Math.min(ans, helper(evenIndices));
            }
    
            if (oddCount >= evenCount) {
                ans = Math.min(ans, helper(oddIndices));
            }
    
            return ans;
        }
}
```

### 💡 Approach 2: Python3 ||   Four cases     ||| T/S: 99% / 58% — [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2.java`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2.java)

#### 📝 Explanation

Here's the plan:

We address four cases based on the counts of *evens* and *odds*. We use the function `minSwaps` to compute the number of moves required from a list of indices of the *odds*.
1. The counts of *odds* and *evens* in list `nums` are equal. In this case, the initial odd could be assigned to either `nums[0]` or to `nums[1]`.

1. The count of *odds* is one greater than the count of *evens* . In this case, the initial odd is assigned to `nums[0]`.

1. The count of *odds* is one less than the count of *evens*. In this case, the initial odd is assigned to `nums[1]`.

1. The counts of *odds* and *evens* differ by greater than one. In this case, we return -1.

[https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/submissions/1671976090/](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/submissions/1671976090/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/solutions/6870157/)_

```java
import java.util.*;

public class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2 {
    public int minSwaps(int[] nums) {
        List<Integer> ones = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n; ++i) {
            if (nums[i] % 2 == 1) {
                ones.add(i);}}

        int m = 2 * ones.size();

        if (m == n) {
            return Math.min(countSwaps(ones, 0, n), countSwaps(ones, 1, n));}
        if (m == n + 1) {
            return countSwaps(ones, 0, n);}
        if (m == n - 1) {
            return countSwaps(ones, 1, n); }
        return -1; }

    private int countSwaps(List<Integer> ones, int start, int n) {
        int swaps = 0;
        
        for (int i = 0; i < ones.size(); ++i) {
            swaps += Math.abs(ones.get(i) - (start + 2 * i));}
        return swaps;}
}
```

### 💡 Approach 3: Beats 95% | O(n) time and space complexity | Java | Intuitive — [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3.java`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. **Valid alternating array must have:**

Either equal number of even and odd numbers, OR
The difference between their counts is at most 1.

2. **Once you know how many even and odd numbers there are, you only need to check:**

Can you start with even? Then valid positions for evens are: 0, 2, 4, ...

Can you start with odd? Then valid positions for odds are: 0, 2, 4, ...

3. **Your goal is to move the evens (or odds) to those target positions**
using the minimum number of adjacent swaps, which is equivalent to computing:
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Traverse the array and store indices of even and odd numbers in two lists.

2. If difference in count of even and odd > 1 → not possible, return -1.

3. Try both options:

Start with even at index 0 → even numbers go to 0, 2, 4,...

Start with odd at index 0 → odd numbers go to 0, 2, 4,...

4. For each case, compute total swaps as sum of distances.

5. Return the minimum swap count among valid options.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/solutions/6869582/)_

```java
import java.util.*;

public class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3 {
   public int minSwaps(int[] nums) {
        List<Integer> evenIdx = new ArrayList<>();
        List<Integer> oddIdx = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) evenIdx.add(i);
            else oddIdx.add(i);
        }

        int evenCount = evenIdx.size();
        int oddCount = oddIdx.size();

        if (Math.abs(evenCount - oddCount) > 1) return -1;

        int ans = Integer.MAX_VALUE;

        if (evenCount >= oddCount) {
            int swaps = 0;
            for (int i = 0; i < evenIdx.size(); i++) {
                swaps += Math.abs(evenIdx.get(i) - 2 * i);
            }
            ans = Math.min(ans, swaps);
        }

        if (oddCount >= evenCount) {
            int swaps = 0;
            for (int i = 0; i < oddIdx.size(); i++) {
                swaps += Math.abs(oddIdx.get(i) - 2 * i);
            }
            ans = Math.min(ans, swaps);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3587_minimum_adjacent_swaps_to_alternate_parity/java/Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1Test.java)
- [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3587_minimum_adjacent_swaps_to_alternate_parity/java/Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2Test.java)
- [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3587_minimum_adjacent_swaps_to_alternate_parity/java/Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
