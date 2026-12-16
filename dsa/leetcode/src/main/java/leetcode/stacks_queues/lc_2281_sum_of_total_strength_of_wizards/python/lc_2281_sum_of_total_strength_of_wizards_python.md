[← Back to Stacks & Queues](../../README.md)

# 🧩 #2281 — Sum of Total Strength of Wizards (Python)

## 📖 Problem Statement

As the ruler of a kingdom, you have an army of wizards at your command.

You are given a **0-indexed** integer array `strength`, where `strength[i]` denotes the strength of the `i^th` wizard. For a **contiguous** group of wizards (i.e. the wizards' strengths form a **subarray** of `strength`), the **total strength** is defined as the **product** of the following two values:

  * The strength of the **weakest** wizard in the group.
  * The **total** of all the individual strengths of the wizards in the group.



Return _the**sum** of the total strengths of **all** contiguous groups of wizards_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** strength = [1,3,1,2]
    **Output:** 44
    **Explanation:** The following are all the contiguous groups of wizards:
    - [1] from [_**1**_ ,3,1,2] has a total strength of min([1]) * sum([1]) = 1 * 1 = 1
    - [3] from [1,_**3**_ ,1,2] has a total strength of min([3]) * sum([3]) = 3 * 3 = 9
    - [1] from [1,3,_**1**_ ,2] has a total strength of min([1]) * sum([1]) = 1 * 1 = 1
    - [2] from [1,3,1,_**2**_] has a total strength of min([2]) * sum([2]) = 2 * 2 = 4
    - [1,3] from [_**1,3**_ ,1,2] has a total strength of min([1,3]) * sum([1,3]) = 1 * 4 = 4
    - [3,1] from [1,_**3,1**_ ,2] has a total strength of min([3,1]) * sum([3,1]) = 1 * 4 = 4
    - [1,2] from [1,3,_**1,2**_] has a total strength of min([1,2]) * sum([1,2]) = 1 * 3 = 3
    - [1,3,1] from [_**1,3,1**_ ,2] has a total strength of min([1,3,1]) * sum([1,3,1]) = 1 * 5 = 5
    - [3,1,2] from [1,_**3,1,2**_] has a total strength of min([3,1,2]) * sum([3,1,2]) = 1 * 6 = 6
    - [1,3,1,2] from [_**1,3,1,2**_] has a total strength of min([1,3,1,2]) * sum([1,3,1,2]) = 1 * 7 = 7
    The sum of all the total strengths is 1 + 9 + 1 + 4 + 4 + 4 + 3 + 5 + 6 + 7 = 44.
    

**Example 2:**
    
    
    **Input:** strength = [5,4,6]
    **Output:** 213
    **Explanation:** The following are all the contiguous groups of wizards: 
    - [5] from [_**5**_ ,4,6] has a total strength of min([5]) * sum([5]) = 5 * 5 = 25
    - [4] from [5,_**4**_ ,6] has a total strength of min([4]) * sum([4]) = 4 * 4 = 16
    - [6] from [5,4,_**6**_] has a total strength of min([6]) * sum([6]) = 6 * 6 = 36
    - [5,4] from [_**5,4**_ ,6] has a total strength of min([5,4]) * sum([5,4]) = 4 * 9 = 36
    - [4,6] from [5,_**4,6**_] has a total strength of min([4,6]) * sum([4,6]) = 4 * 10 = 40
    - [5,4,6] from [_**5,4,6**_] has a total strength of min([5,4,6]) * sum([5,4,6]) = 4 * 15 = 60
    The sum of all the total strengths is 25 + 16 + 36 + 36 + 40 + 60 = 213.
    

**Constraints:**

  * `1 <= strength.length <= 10^5`
  * `1 <= strength[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2281_SumOfTotalStrengthOfWizards_test.py`](../../../../../../test/python/stacks_queues/lc_2281_sum_of_total_strength_of_wizards/Solution2281_SumOfTotalStrengthOfWizards_test.py)

### 🐍 Python 1: 🚀 [C++/Python] Optimal O(N) Monotonic Stack + Prefix² | Contribution per Minimum | — [`Solution2281_SumOfTotalStrengthOfWizards.py`](./Solution2281_SumOfTotalStrengthOfWizards.py)

#### 📝 Explanation

**💡 Intuition**

For each subarray: strength = min × sum. Total = sum over ALL subarrays. For each wizard i as the MINIMUM: multiply arr[i] by the sum of ALL subarray sums where i is the min! 🧠🔥

Need: for each i, sum of `sum(arr[l..r])` over all valid [l, r] where arr[i] is min. Use **prefix sum of prefix sums** (double prefix) for O(1) range sum-of-sums! ⚡✨

**🛠️ Approach**

1. 📊 Compute prefix sums P and prefix-of-prefix sums PP
2. 📏 Monotonic stack: find left/right boundaries per element
3. 🧮 For element i with boundaries [L, R]:
   - `partA = leftCount × (PP[R+1] - PP[i+1])`
   - `partB = rightCount × (PP[i+1] - PP[L+1])`
   - Contribution = `arr[i] × (partA - partB)`

**⏱️ Complexity**

- Time: $$O(N)$$ ⚡
- Space: $$O(N)$$ 💾

**📊 Why Prefix of Prefix Sums?**

| Data Structure | Computes | Purpose |
|---------------|----------|---------|
| P[i] = sum of arr[0..i-1] | Subarray sum | One subarray sum |
| PP[i] = sum of P[0..i-1] | **Sum of subarray sums** | All subarrays at once! |

**💻 Code**

**⚡ C++**

**🐍 Python**

**🛡️ Edge Cases**

- 1️⃣ **Single element** → strength = arr[0]²
- 📏 **Sorted ascending** → each element is min from its left boundary
- 🔁 **All equal** → strict/non-strict boundaries handle duplicates

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-total-strength-of-wizards/solutions/8539664/)_

```python
class Solution2281_SumOfTotalStrengthOfWizards:
    def totalStrength(self, strength):
        MOD = 10**9+7; n = len(strength)
        P = [0]*(n+1); PP = [0]*(n+2)
        for i in range(n): P[i+1] = (P[i]+strength[i])%MOD
        for i in range(n+1): PP[i+1] = (PP[i]+P[i])%MOD
        left, right = [-1]*n, [n]*n; st = []
        for i in range(n):
            while st and strength[st[-1]]>=strength[i]: st.pop()
            if st: left[i]=st[-1]; st.append(i)
        st = []
        for i in range(n-1,-1,-1):
            while st and strength[st[-1]]>strength[i]: st.pop()
            if st: right[i]=st[-1]; st.append(i)
        ans = 0
        for i in range(n):
            L,R = left[i],right[i]; lc,rc = i-L,R-i
            a = lc*(PP[R+1]-PP[i+1])%MOD
            b = rc*(PP[i+1]-PP[L+1])%MOD
            ans = (ans+strength[i]*(a-b))%MOD
        return ans%MOD
```
