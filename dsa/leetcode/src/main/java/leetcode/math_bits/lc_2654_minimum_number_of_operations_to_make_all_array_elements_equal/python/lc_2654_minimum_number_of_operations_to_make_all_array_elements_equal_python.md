[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2654 — Minimum Number of Operations to Make All Array Elements Equal to 1 (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal/Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1_test.py) · [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal/Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2_test.py) · [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal/Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1.py`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1.py)

```python
class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach1:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        num1 = 0
        g = 0

        for x in nums:
            if x == 1:
                num1 += 1
            g = gcd(g, x)

        if num1 > 0:
            return n - num1
        if g > 1:
            return -1

        min_len = n
        for i in range(n):
            g = 0
            for j in range(i, n):
                g = gcd(g, nums[j])
                if g == 1:
                    min_len = min(min_len, j - i + 1)
                    break

        return min_len + n - 2
```

### 🐍 Python 2: ⚡️Solution of the Day || 🎯99.97% Beats ||✅ GCD ||💤All in One Solution — [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2.py`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2.py)

#### 📝 Explanation

**Problem Context**

The function `minOperations` takes an array `nums` of integers and returns the minimum number of operations needed to make all elements equal to 1.
Each operation can replace a subarray of consecutive elements with their **GCD (Greatest Common Divisor)**.

**Intuition**

**1. Goal:**
- We want all elements to become 1. The operation lets us take the GCD of a subarray and replace the whole subarray with that GCD value.

**2. Key Observation:**

- If the array already contains some 1s, we can use them to "spread" 1s across the array using minimal operations.

- Otherwise, we must find a subarray whose GCD equals 1 — because only then can we generate a 1 that can be used to make others 1.

**3. Idea:**

- If there are already cnt1 ones, we can make all elements 1 in `(n - cnt1)` operations (each non-1 can be merged with a nearby 1).

- Otherwise, find the shortest subarray whose GCD is 1.
- Once you find such a subarray of length L, you can make one 1 in `L - 1` operations, and then make all others 1 `in (n - 1)` more operations.
Hence total = `(L - 1) + (n - 1) = L + n - 2`.

**Approach (C++)**

1️⃣ **Count number of ones**

- If there are already `cnt1` elements equal to 1, the result is simply `n - cnt1` (turn the rest into 1s).

2️⃣ **Otherwise, find the shortest subarray with GCD = 1**

- For each starting index `i`, compute the GCD as you expand the subarray `[i, j]`.

- Stop early if GCD becomes `1`.

- Track the minimal number of operations needed.

3️⃣** Return the result**

- If no subarray gives` GCD = 1`, it’s impossible to make all elements 1 → return `-1`.

**✅ Example Walkthrough**

- No 1s → need to find shortest subarray with GCD = 1.

Subarrays:

- [2,4] → gcd = 2

- [2,4,6] → gcd = 2

- [2,4,6,3] → gcd = 1 ✅ → length = 4

→ operations = 4 + 4 - 2 = 6

So result = 6.

**Complexity**

- Time complexity:
O(N^2∗Log(M))

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/solutions/7342559/)_

```python
class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        # check if there is 1 in `nums`
        ones = nums.count(1)
        # if so, we can make all the other elements equal to 1 with one operation each
        # e.g. [2,6,1,4] -> [2,1,1,4] -> [1,1,1,4] -> [1,1,1,1]
        # the number of operation to make all equal to 1 is simply n - number of 1s
        if ones: return n - ones
        res = inf
        # try finding the shortest subarray with a gcd equal to 1.
        for i in range(n):
            # subarray starting from i
            g = nums[i]
            # try each element after i
            for j in range(i + 1, n):
                # to calculate gcd
                g = gcd(g, nums[j])
                # if the gcd is 1
                if g == 1:
                    # then we calculate the min ops
                    res = min(res, j - i)
        # no result -> return -1
        if res == inf: return -1
        # otherwise, return res + n - 1
        # i.e. the min ops to turn the shortest subarray to 1 + 
        #      use that 1 to convert n - 1 elements to 1
        return res + n - 1
```

### 🐍 Python 3: GCD Reduction + Subarray Search | [Python / C++]  — [`Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3.py`](./Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3.py)

#### 📝 Explanation

**Problem Recap**

You’re given a **0-indexed integer array** `nums` consisting of positive integers.

You can perform the following operation **any number of times**:

> Choose an index `i` such that `0 ≤ i < n - 1` and replace **either** `nums[i]` or `nums[i+1]` with `gcd(nums[i], nums[i+1])`.

Your task:
Return the **minimum number of operations** required to make **all elements equal to 1**.
If it’s **impossible**, return `-1`.

**Example**

**Input:**
`nums = [2,6,3,4]`

**Output:**
`4`

**Explanation:**

* GCD of entire array = 1 → possible.
* Smallest subarray with GCD = 1 is `[6,3]` (length 2).
* Creating the first `1` takes `1` operation.
* Then converting the rest to `1` takes `n - 1 = 3` operations.
* **Total = 4 operations.**

**Intuition**

Each operation can only reduce numbers (never increase them) because the GCD of two numbers is always ≤ both.

So we can reason through three main cases:

1. **If the overall GCD of the array > 1**
   → We can never reach 1. Return `-1`.

2. **If there’s already at least one `1`**
   → Each non-1 can be turned into 1 in one operation.
   → Total = `n - (count of 1s)`.

3. **Otherwise**
   → We must first *create* a 1.
   → Find the shortest subarray whose GCD = 1.
   → If that subarray has length `L`:

   * Creating the first 1 costs `L - 1` operations.
   * Spreading it to the rest costs `n - 1`.
   * **Total = L + n - 2.**

**Naive Plan**

1. **Start each subarray from its element**
   Initialize `g = nums[i]` instead of `0`, this saves one GCD computation each time.

2. **Break early when GCD hits 1**
   Once a subarray’s GCD becomes 1, extending it further is useless. Stop and record its length.

3. **Shortcut if a single 1 exists**
   If `nums[i] == 1`, that’s the shortest possible subarray. Break immediately.

4. **Combine creation and spreading costs**

   * `(min_len - 1)` → to create the first 1
   * `(n - 1)` → to spread it
     → **Final = min_len + n - 2**

---

**Example Trace**

`nums = [2,6,3,4]`

| i | j | Subarray | gcd | Action             |
| - | - | -------- | --- | ------------------ |
| 0 | 1 | [2,6]    | 2   | continue           |
| 0 | 2 | [2,6,3]  | 1   | found! min_len = 3 |
| 1 | 2 | [6,3]    | 3   | not 1              |
| 1 | 3 | [6,3,4]  | 1   | found shorter (3)  |
| 2 | 3 | [3,4]    | 1   | found shorter (2)  |

`min_len = 2`, so total = `2 + 4 - 2 = 4`.

**Complexity**

* Outer loop `O(n)`
* Inner loop worst `O(n)`
* Each GCD operation `O(log A)` (small constant factor)

**Overall:**
 > ### O(n² log A)

Works fine for `n ≤ 2000`.

**Key Insights**

* If **any 1** exists, you can flood the array quickly.
* If **no 1s** and **gcd(all) > 1**, impossible forever.
* Else, find the **shortest window** that can produce a 1  that’s the bottleneck.

**Takeaways**

* This problem beautifully connects **number theory (GCD)** with **array search**.
* The insight: every operation reduces the GCD but never increases it.
* Finding that first 1 unlocks the rest. Everything after is linear cleanup.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/solutions/7342556/)_

```python
class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3:
    def minOperations(self, nums: List[int]) -> int:
        n,num1,g = len(nums),0,0

        for x in nums:
            if x == 1:
                num1 += 1
            g = gcd(g, x)

        if num1 > 0:
            return n - num1
        if g > 1:
            return -1

        min_len = n
        for i in range(n):
            g = 0
            for j in range(i, n):
                g = gcd(g, nums[j])
                if g == 1:
                    min_len = min(min_len, j - i + 1)
                    break

        return min_len + n - 2
```
