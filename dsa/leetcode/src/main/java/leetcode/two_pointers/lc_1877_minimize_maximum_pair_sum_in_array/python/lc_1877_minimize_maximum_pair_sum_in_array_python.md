[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1877 — Minimize Maximum Pair Sum in Array (Python)

## 📖 Problem Statement

The **pair sum** of a pair `(a,b)` is equal to `a + b`. The **maximum pair sum** is the largest **pair sum** in a list of pairs.

  * For example, if we have pairs `(1,5)`, `(2,3)`, and `(4,4)`, the **maximum pair sum** would be `max(1+5, 2+3, 4+4) = max(6, 5, 8) = 8`.



Given an array `nums` of **even** length `n`, pair up the elements of `nums` into `n / 2` pairs such that:

  * Each element of `nums` is in **exactly one** pair, and
  * The **maximum pair sum** is **minimized**.



Return _the minimized**maximum pair sum** after optimally pairing up the elements_.

**Example 1:**
    
    
    **Input:** nums = [3,5,2,3]
    **Output:** 7
    **Explanation:** The elements can be paired up into pairs (3,3) and (5,2).
    The maximum pair sum is max(3+3, 5+2) = max(6, 7) = 7.
    

**Example 2:**
    
    
    **Input:** nums = [3,5,4,2,4,6]
    **Output:** 8
    **Explanation:** The elements can be paired up into pairs (3,5), (4,4), and (6,2).
    The maximum pair sum is max(3+5, 4+4, 6+2) = max(8, 8, 8) = 8.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 10^5`
  * `n` is **even**.
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1877_MinimizeMaximumPairSumInArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1877_minimize_maximum_pair_sum_in_array/Solution1877_MinimizeMaximumPairSumInArray_Approach1_test.py) · [`Solution1877_MinimizeMaximumPairSumInArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1877_minimize_maximum_pair_sum_in_array/Solution1877_MinimizeMaximumPairSumInArray_Approach2_test.py)

### 🐍 Python 1: B K's Solution (100% Beats✨|| O(n) & O(n log n) Solutions😎|| Two Approaches❤️) — [`Solution1877_MinimizeMaximumPairSumInArray_Approach1.py`](./Solution1877_MinimizeMaximumPairSumInArray_Approach1.py)

#### 📝 Explanation

**O(n) Using Hash Table**

**Beats**

**Intuition**

1. Take the **frequency** of the array **using Hash Table**.
2. Start to access from **left** starting from **array's min**.
3. At the same time Start to access from **right** starting from **array's max**.

**Approach**

1. **Take** the **frequency** of the array.
2. **Find** the **min and max** of the array.
3. **Assign** your **left as min** and **right as max**.
4. **Find** the **sum** of **1st min and 1st max**.
5. Continue it until it is possible.
6. **Find the maximum_sum among it**.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(10^5)**
**O(n log n) Using Sorting**

**Beats**

**Intuition**

1. **Sort the array**.
2. Start to access from **left** starting from array's as **0**.
3. At the same time Start to access from **right** starting from array's as **nums.length - 1**.

**Approach**

1. **Sort the array**.
2. **Add** the **value of nums** in **1st and last index**, Which is the 1st min and 1st max.
3. **Continue** it **until pairs is available**.
4. **Find the maximum_sum among it**.

**Complexity**

- Time complexity:
**O(n log n)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/solutions/7518835/)_

```python
class Solution1877_MinimizeMaximumPairSumInArray_Approach1:
    def minPairSum(self, nums: List[int]) -> int:
        min_val, max_val = float('inf'), float('-inf')
        freq = [0] * 100001
        for i in range (len(nums)):
            if nums[i] < min_val: min_val = nums[i]
            if nums[i] > max_val: max_val = nums[i]
            freq[nums[i]] += 1
        max_sum, l, r = 0, min_val, max_val
        while l <= r:
            if freq[l] == 0: l += 1
            elif freq[r] == 0: r -= 1
            else:
                max_sum = max(max_sum, l + r)
                freq[l] -= 1
                freq[r] -= 1
        return max_sum
```

### 🐍 Python 2: (Counting/radix) sort +Greedy 2-pointer with Math proof|beats 100% — [`Solution1877_MinimizeMaximumPairSumInArray_Approach2.py`](./Solution1877_MinimizeMaximumPairSumInArray_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very old  codes  revised & resubmt.

Here are 3 different approaches.
One is using sort & greedy; using python 1 line & C++ to implement.
Other is using frequency & 2 pointers, C & C++ solutions which are really fast & beat 100%.

Add a radix sort version in C++ which is the fastest one among different implementations.
**Approach**

<!-- Describe your approach to solving the problem. -->
Suppose `nums` is sorted, either by `sort` or by frequency counting & 2 pointers, say a variant of counting sort
Choose the pairs `(nums[0], nums[n-1])`,$\cdots$,`(nums[i], nums[n-1-i])`,$\cdots$,`(nums[n/2-1], nums[n/2])`. Take the maximun among them which is the answer.

Radix sort version is implemented which is faster than counting sort.

**Why Gready works in this way?**

One can prove it by induction on $n=2k$ which is formal. Here is a brief sketch of proof for $k=2, n=4$.
Let $x_o\leq x_1\leq x_2\leq x_3$. There are 3 different ways to arrange the pairs:
$$
L_0:(x_0, x_1), (x_2, x_3) \to l_0=x_2+x_3 \\
L_1:(x_0, x_2), (x_1, x_3) \to l_1=\max(x_0+x_2,x_1+x_3)\\
L_2:(x_0, x_3), (x_1, x_2) \to l_2=\max(x_0+x_3,x_1+x_2)
$$
One obtains $l_2\leq l_1 \leq l_0.$
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n\log n)$$ vs $O(n+10^5)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$ vs $O(10^5) $
**1st approach Python 1 line|C++ 93ms Beats 98.20%**

**C++ code using freq & 2 pointers 66 ms Beats 98.20%|C 118ms Beats 100%**

**Radix sort|51ms**

_Explanation source: [original post](https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/solutions/7518829/)_

```python
class Solution1877_MinimizeMaximumPairSumInArray_Approach2:
    def minPairSum(self, nums: List[int]) -> int:
        return nums.sort() or max(nums[i]+nums[-1-i] for i in range((len(nums)>>1)+1))
```
