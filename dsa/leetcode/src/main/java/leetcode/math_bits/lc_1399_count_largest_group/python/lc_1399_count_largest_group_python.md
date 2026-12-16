[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1399 — Count Largest Group (Python)

## 📖 Problem Statement

You are given an integer `n`.

We need to group the numbers from `1` to `n` according to the sum of its digits. For example, the numbers 14 and 5 belong to the **same** group, whereas 13 and 3 belong to **different** groups.

Return the number of groups that have the largest size, i.e. the **maximum** number of elements.

**Example 1:**
    
    
    **Input:** n = 13
    **Output:** 4
    **Explanation:** There are 9 groups in total, they are grouped according sum of its digits of numbers from 1 to 13:
    [1,10], [2,11], [3,12], [4,13], [5], [6], [7], [8], [9].
    There are 4 groups with largest size.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 2
    **Explanation:** There are 2 groups [1], [2] of size 1.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1399_CountLargestGroup_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1399_count_largest_group/Solution1399_CountLargestGroup_Approach1_test.py) · [`Solution1399_CountLargestGroup_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1399_count_largest_group/Solution1399_CountLargestGroup_Approach2_test.py) · [`Solution1399_CountLargestGroup_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1399_count_largest_group/Solution1399_CountLargestGroup_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1399_CountLargestGroup_Approach1.py`](./Solution1399_CountLargestGroup_Approach1.py)

```python
class Solution1399_CountLargestGroup_Approach1:
    def countLargestGroup(self, n: int) -> int:
        hashMap = collections.Counter()
        for i in range(1, n + 1):
            key = sum([int(x) for x in str(i)])
            hashMap[key] += 1
        maxValue = max(hashMap.values())
        count = sum(1 for v in hashMap.values() if v == maxValue)
        return count
```

### 🐍 Python 2: digit sum at most 36||beats 100% — [`Solution1399_CountLargestGroup_Approach2.py`](./Solution1399_CountLargestGroup_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A simple observation: due to the constraints
> 1 <= n <= 10^4

the digit sums for n can be at most 9x4=36. Use an array to count.
C++ & Python are done in the same way.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `int freq[37]={0}, maxF=1, sz=1`
2. proceed a loop from i=1 to n do the following

3.`sz` is the answer
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)$ , TC for computation for digit sum of x = $O(\log x)\leq 4$
Hence TC =$\sum_{x\leq n}\log(x)=O(n\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(37)$
**Code|C++ 0ms**

**LC 1945 is also a similar question to digit sum**

[1945. Sum of Digits of String After Convert](https://leetcode.com/problems/sum-of-digits-of-string-after-convert/solutions/5728524/convert-letters-to-number-then-sum-digits-beats-100/)
[LC 1945. Please turn on the English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/count-largest-group/solutions/6678623/)_

```python
class Solution1399_CountLargestGroup_Approach2:
    def countLargestGroup(self, n: int) -> int:
        freq=[0]*37
        maxF, sz=1, 1
        freq[1]=1
        for x in range(2, n+1):
            digit_sum, y=0, x
            while y>0:
                q, r=divmod(y, 10)
                digit_sum+=r
                y=q
            freq[digit_sum]+=1
            f=freq[digit_sum]
            if f==maxF: 
                sz+=1
            elif f>maxF:
                maxF=f
                sz=1
        return sz
```

### 🐍 Python 3: ✅🚀⚡BEATS 💯|| 📌2 APPROACHES🏁 ||1️⃣ USING DP 🚀 (SUPER EFFICIENT) ||2️⃣ USING MAP/ARRAY🧩💌 — [`Solution1399_CountLargestGroup_Approach3.py`](./Solution1399_CountLargestGroup_Approach3.py)

#### 📝 Explanation

🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁
**1st METHOD (USING DP)**

**🧠 Intuition**

We are given numbers `1` through `n` and are told to **group them by the sum of their digits**. The task is to **count how many groups have the largest size**.

Rather than brute-force computing digit sums for each number (which is perfectly acceptable for `n ≤ 10^4`),we can use a  **digit DP (dynamic programming on digits)** strategy. It's an elegant generalization of counting how many numbers have a specific digit sum.

---

**🧹 Approach**

**🔁 Step 1: Define the Subproblem**

We want to compute the **frequency of each possible digit sum** from numbers `1` - `n`

**Let:**

- `dp[s]` = Number of integers from `1` to `n` whose digit sum is `s`.

We use a **digit dynamic programming** technique where we build digit-by-digit and **track partial sums of digits**.

**🧠 Digit DP Principle**

When you process a number as a string of digits (like `'13'`), you can:
- Keep building numbers from left to right.
- For each partial digit position, record the **running digit sum** so far.
- Maintain a DP state that tells how many ways you can construct a number with that partial sum.

---

**🗱 State Representation**

Let’s walk through the states:

- We convert `n+1` to a string: e.g., if `n = 13`, we get `"14"`. Why `n+1`? To **construct numbers strictly less than `n+1`** using a standard digit DP strategy (non-inclusive upper bound).
- Let `s = to_string(n + 1)` and `L = s.length()`.

Let `dp[s]` = number of ways to make a number < `n+1` with digit sum `s`.

To build it:
- Start with `dp[0] = 1` (1 way to have sum 0 before choosing digits).
- For each digit position:
  - Transition to next digit position by adding 0–9 (depending on constraints).
  - Use `dp2[new_sum] += dp[old_sum]` logic.

---

**🔂 Step-by-step Execution**

**Initialization**

- `sm` is the **maximum possible digit sum** (`L . 9`).

---

**Iterate over digits**

- This builds up all possible sums assuming current digit can be 0–9.

- The second loop ensures **tight constraint propagation** — we build **only valid prefixes** that are less than the actual number.

---

**Final Step: Count the Frequencies**

---

**⏱️ Complexity**

**Time Complexity**

- `O(L . 9 . 10)` where `L = number of digits in n` (~5 when `n = 10000`).  So roughly `O(450)`.
**Space Complexity**

- `O(L . 9)` = space for `dp` vectors.

*This is extremely efficient.*

---

**🥽 Code**

---
🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁🏁
**2ND METHOD  (use unordered list or simply a fixed size array)**

**🧠 Intuition**

Instead of using digit DP, we can directly count how many numbers from `1` to `n` fall into each digit sum group. We observe that the maximum possible digit sum for `n ≤ 10^4` is `9 + 9 + 9 + 9 = 36`, so we can use a simple array `freq[0..36]` to keep track.

This approach is straightforward and efficient for this problem size.

---

**🧩 Approach**

**🔍 Step 1: Group by Digit Sum**

For each number from `1` to `n`, compute the **digit sum** and store the count in an array:

- Use an array `freq[40]` where `freq[s]` stores how many numbers have digit sum `s`.
- For each `i` from `1` to `n`, compute its digit sum using modulo and division.
- Track the `maxCount` as the largest frequency seen.

**✅ Step 2: Count Groups with Max Frequency**

After filling the `freq[]` array, count how many digit sums have frequency equal to `maxCount`.

---

**⏱️ Complexity**

**Time Complexity**

- `O(n log n)` — since we compute digit sum for each number up to `n`, each in `O(log n)` time (due to digit extraction).
**Space Complexity**

- `O(1)` — fixed size array `freq[40]` is used.

*Very efficient for `n ≤ 10^4`.*

---

**💻 Code**

---

```

_Explanation source: [original post](https://leetcode.com/problems/count-largest-group/solutions/6680493/)_

```python
class Solution1399_CountLargestGroup_Approach3:
    def countLargestGroup(self, n: int) -> int:
        s = str(n + 1)
        sm = len(s) * 9 + 1
        dp = [0] * sm
        x = 0

        for ch in s:
            digit = int(ch)
            dp2 = [0] * sm

            for j in range(sm):
                for k in range(10):
                    if j + k < sm:
                        dp2[j + k] += dp[j]

            dp = dp2
            for j in range(digit):
                if x + j < sm:
                    dp[x + j] += 1
            x += digit

        dp[0] = 0
        max_freq = max(dp)
        return dp.count(max_freq)
```
