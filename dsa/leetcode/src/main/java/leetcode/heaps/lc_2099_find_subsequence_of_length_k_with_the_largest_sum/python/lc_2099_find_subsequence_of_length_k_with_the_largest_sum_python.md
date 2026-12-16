[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2099 — Find Subsequence of Length K With the Largest Sum (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You want to find a **subsequence** of `nums` of length `k` that has the **largest** sum.

Return ___**any** such subsequence as an integer array of length _`k`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [2,1,3,3], k = 2
    **Output:** [3,3]
    **Explanation:**
    The subsequence has the largest sum of 3 + 3 = 6.

**Example 2:**
    
    
    **Input:** nums = [-1,-2,3,4], k = 3
    **Output:** [-1,3,4]
    **Explanation:** 
    The subsequence has the largest sum of -1 + 3 + 4 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [3,4,3,3], k = 2
    **Output:** [3,4]
    **Explanation:**
    The subsequence has the largest sum of 3 + 4 = 7. 
    Another possible subsequence is [4, 3].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-10^5 <= nums[i] <= 10^5`
  * `1 <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1_test.py`](../../../../../../test/python/heaps/lc_2099_find_subsequence_of_length_k_with_the_largest_sum/Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1_test.py) · [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2_test.py`](../../../../../../test/python/heaps/lc_2099_find_subsequence_of_length_k_with_the_largest_sum/Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2_test.py) · [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3_test.py`](../../../../../../test/python/heaps/lc_2099_find_subsequence_of_length_k_with_the_largest_sum/Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1.py`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1.py)

```python
class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1:
    def maxSubsequence(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        vals = [[i, nums[i]] for i in range(n)]  # auxiliary array
        # sort by numerical value in descending order
        vals.sort(key=lambda x: -x[1])
        # select the first k elements and sort them in ascending order by index
        vals = sorted(vals[:k])
        res = [val for idx, val in vals]  # target subsequence
        return res
```

### 🐍 Python 2: nth_element & (counting)sort||C++100% Py3 1-line — [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2.py`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use nth_element to take the k largest numbers
Use sort to arrange  returning vector `ans`
Python is so made in a 1-line code by using sort.
2nd C++ uses nth_element+counting sort; the part for counting set is using bitset.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on English subtitles if necessary]
1. Let `n=|nums|`
2. Construct the vector `nidx` for the info pair `(x, index of x)` for x in nums
3. Use `nth_element` w.r.t. `greater<>()` to find the first k largest elements in `nidx`; after the appying `nth_element`, the elements before/after `nidx[k]` are `>= nidx[k]` (and `<=nidix[k]` respectively) that's what we need.
4. For the returning `ans`, we need to sort  these k elements according their indices
5. Extract the first items of the sorted `nidx` as `ans`
6. return `ans`
7. Python code is also made.
8. The 1st one uses `sort`
9. The 2nd one is the 1-line version of the 1st one.
10. 2nd C++ change the 2nd part of sorting with substitition of counting sort which reduces the TC with the elapsed time 0ms
**Real RUN of C++ code for testcase**

Add some ouputs for the submitted C++ code.
Consider the custom testcase

the status for nidx

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
C++: $O(n+k\log k)$ it's to note `nth_element` has TC $O(n)$ better than `sort`
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code||C++ 0ms|Py3 3ms**

**Python code 1-liner|3ms**

**2nd C++ nth_element + counting sort|0ms**

**LeetCode [2706. Buy Two Chocolates](https://leetcode.com/problems/buy-two-chocolates/solutions/4427254/1-line-python-vs-c-1-loop-4-approaches-3-ms-beats-98-75/) can be solved by using nth_element**

_Explanation source: [original post](https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/solutions/6893606/)_

```python
class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach2:
    def maxSubsequence(self, nums: List[int], k: int) -> List[int]:
        n=len(nums)
        nidx=[]
        for i, x in enumerate(nums):
            nidx.append((x, i))
        nidx.sort(reverse=True)
        return [info[0] for info in sorted(nidx[:k], key=lambda info: info[1])]
```

### 🐍 Python 3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 100% 🔥 | 🌟 O(N * Log N) 🌟 | 🔥 Greedy 🔥 — [`Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3.py`](./Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

To get the **largest possible sum from a subsequence of length** `k`, we **need to pick the** `k` **largest elements from** the `list`. However, since the **result must be a subsequence, we can't rearrange elements** — their original order must be **preserved**. So, we use a clever trick: **first, track both the value and its original index**. Then, **sort by value to find the largest** `k` elements. After **choosing them, we sort those selected elements by their original index to restore their relative order in the original** `list`. Finally, we **extract just the values to return the correct subsequence**.

**📜🔢 Approach**

`Step 1` **Pair Elements With Their Indices**
- Create a `list` of **pairs** where each pair contain some values
- `value` & `original_index`.

`Step 2` **Sort by Value in Descending Order**
- **Sort** the `list` so the **largest elements come first**.

`Step 3` **Select Top K Elements**
- Take the first `k` **elements from the sorted list**
- these **are the largest values**.

`Step 4` **Restore Original Order**
- Sort these `k` **elements by their original indices so they appear in the same order as in the input**.

`Step 5` **Extract the Final Subsequence**
- From the ordered `list`, take just the `values` and **return them**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

To get the **largest possible sum from a subsequence of length** `k`, humein **list ke** `k` **sabse bade elements ko choose karna hoga**. Lekin kyunki **result ek subsequence hona chahiye, hum elements ko rearrange nahi kar sakte** — unka **original order preserve karna zaroori hai**. Isliye hum ek smart trick use karte hain: **pehle, har value ke saath uska original index bhi track karte hain**. Uske baad, **values ko descending order mein sort karte hain taaki hum sabse bade** `k` elements dhoondh saken. Jab hum **ye `k` elements choose kar lete hain, to unko unke original index ke basis par dobara sort karte hain taaki woh original list ke order mein aa jaayein**. Aakhir mein, hum **sirf values extract karke correct subsequence return karte hain**.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Pair Elements With Their Indices**

- Ek `list` banao jisme **pairs** honge jahan har pair mein honge:
- `value` & `original_index`.

`Step 2` **Sort by Value in Descending Order**

- `list` ko **sort karo descending order mein** taaki **sabse bade elements sabse pehle aayein**.

`Step 3` **Select Top K Elements**

- Sorted list ke first `k` **elements lo**
- ye hi **sabse bade values hoti hain**.

`Step 4` **Restore Original Order**

- In `k` **elements ko unke original indices ke hisaab se sort karo**
- taaki ye **original input order mein aayein**.

`Step 5` **Extract the Final Subsequence**

- Is ordered `list` se sirf `values` lo aur **return karo**.

**⏳📊 Complexity**

- **Time Complexity** : $$O(N * Log N)$$
- **Space Complexity** : $$O(N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/solutions/6893802/)_

```python
class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach3:
    def maxSubsequence(self, nums: List[int], k: int) -> List[int]:
        # Step 1: Pair each value with its original index
        indexed = [(val, idx) for idx, val in enumerate(nums)]

        # Step 2: Sort by value descending
        indexed.sort(key=lambda x: -x[0])

        # Step 3: Take top k values
        top_k = indexed[:k]

        # Step 4: Sort by original index to preserve order
        top_k.sort(key=lambda x: x[1])

        # Step 5: Extract the values
        return [val for val, _ in top_k]
```
