[← Back to Dynamic Programming](../../README.md)

# 🧩 #2616 — Minimize the Maximum Difference of Pairs (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `p`. Find `p` pairs of indices of `nums` such that the **maximum** difference amongst all the pairs is **minimized**. Also, ensure no index appears more than once amongst the `p` pairs.

Note that for a pair of elements at the index `i` and `j`, the difference of this pair is `|nums[i] - nums[j]|`, where `|x|` represents the **absolute** **value** of `x`.

Return _the**minimum** **maximum** difference among all _`p` _pairs._ We define the maximum of an empty set to be zero.

**Example 1:**
    
    
    **Input:** nums = [10,1,2,7,1,3], p = 2
    **Output:** 1
    **Explanation:** The first pair is formed from the indices 1 and 4, and the second pair is formed from the indices 2 and 5. 
    The maximum difference is max(|nums[1] - nums[4]|, |nums[2] - nums[5]|) = max(0, 1) = 1. Therefore, we return 1.
    

**Example 2:**
    
    
    **Input:** nums = [4,2,1,2], p = 1
    **Output:** 0
    **Explanation:** Let the indices 1 and 3 form a pair. The difference of that pair is |2 - 2| = 0, which is the minimum we can attain.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= p <= (nums.length)/2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1_test.py`](../../../../../../test/python/dp/lc_2616_minimize_the_maximum_difference_of_pairs/Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1_test.py) · [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2_test.py`](../../../../../../test/python/dp/lc_2616_minimize_the_maximum_difference_of_pairs/Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2_test.py) · [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3_test.py`](../../../../../../test/python/dp/lc_2616_minimize_the_maximum_difference_of_pairs/Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1.py`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1.py)

```python
class Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1:
    def minimizeMax(self, nums: List[int], p: int) -> int:
        nums.sort()
        n = len(nums)

        # Find the number of valid pairs by greedy approach
        def countValidPairs(threshold):
            index, count = 0, 0
            while index < n - 1:
                # If a valid pair is found, skip both numbers.
                if nums[index + 1] - nums[index] <= threshold:
                    count += 1
                    index += 1
                index += 1
            return count

        left, right = 0, nums[-1] - nums[0]
        while left < right:
            mid = left + (right - left) // 2

            # If there are enough pairs, look for a smaller threshold.
            # Otherwise, look for a larger threshold.
            if countValidPairs(mid) >= p:
                right = mid
            else:
                left = mid + 1
        return left
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beat 99.5% 🔥 | 🌟 O(N Log N) 🌟 | 🔥 Greedy + BS 🔥 — [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2.py`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

Imagine you're trying to form `p` `pairs` from a `list` of **numbers** such that the **largest absolute difference** among all these pairs is **as small as possible**. But there's a rule: **no number can be reused** in more than one `pair`. So how can we make these pairs smartly? ✅ We `sort` the numbers so that the **closest values are next to each other**. Then we use **binary search** to guess the minimum possible value for this maximum **difference**. For every guessed value `x`, we **greedily try to form `p` pairs** where the **difference between each pair** is ≤ `x`. If we can do that, maybe we can try even smaller `x`. If not, we have to increase `x`. This combo of **binary search** on the answer + **greedy checking** is the heart of the solution!

**📜🔢 Approach**

`Step 1` **Sort the Array**

-  This helps us find `pairs` with minimal `difference` easily.
-  Closest **numbers** will now be `adjacent`.

`Step 2` **Set Binary Search Boundaries**

- Minimum `low` = 0
- Maximum `high` = largest **difference** in the `array`
- `nums[n - 1] - nums[0]`

`Step 3` **Binary Search Loop**

- While `low < high`, do:
  - Set `mid = (low + high) // 2`
  - Try to **form `p` valid pairs** such that each pair's `diff ≤ mid`
  - If possible
    - try smaller `mid` → `high = mid`
  - Else
    - increase `mid` → `low = mid + 1`

`Step 4` **Greedy Pair Formation**

- Loop through **sorted** `array`:
  - If there are adjacent pairs `diff <= mid`
    - `count` it and skip **2 indices**
  - Else
    -  move one **step** **forward**

`Step 5` **Return the Answer**

- When `**binary search finishes**`
    - `low` | `high` is our answer

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Hume `p` `pairs` banane hain `array` ke elements se — aur aisa karna hai ki **unmein jo bhi sabse bada difference hoga, woh chhote se chhota ho**. ⚠️ Ek condition bhi hai: **koi number ek se zyada baar pair mein nahi aa sakta!** Toh kya karein? ➡️ Pehle array ko **sort** karte hain — taaki chhoti **difference wali values ek saath aa jaayein**. Phir hum **binary search** se guess karte hain ki kya koi `x` aisa hai jisme hum `p` `pairs` ban sakte hain jinka **difference** `<= x` ho. Agar ban gaye: toh aur **chhota** `x` try karenge. Agar nahi bane: toh **bada** `x` try karenge. Yehi approach hai — **Greedy + Binary Search** ka combo!

**🚀🛠️ Takneeki Rasta**

`Step 1` **Array ko Sort karo**

- Taaki chhoti **difference** wale `elements` **side by side** aa jayein

`Step 2` **Binary Search ka Range banao**

- `low = 0`
- `high = nums[n - 1] - nums[0]`

`Step 3` **Binary Search Loop**

-  Jab tak `low < high`:
  - `mid` nikalo
  - Check karo kya `p` pairs bana sakte ho jinka `diff <= mid`
    - Agar haan
        -  toh `high = mid`
    - Nahi
        -  toh `low = mid + 1`

`Step 4` **Greedy Pair Banate Jao**

- **Array** ke through `loop` chalao :
  - Agar `nums[i + 1] - nums[i] <= mid` ho:
    - **Count** badhao aur `i += 2`
  - Nahi toh
    -  `i += 1`

`Step 5` **Answer Return karo**

- Jab **binary search** khatam ho jaaye
    - `low` hi answer hai

**⏳📊 Complexity**

- Time Complexity  : $$O(N * Log N + N * Log M)$$
- Space Complexity : $$O(1)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/solutions/6838246/)_

```python
class Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2:
    def minimizeMax(self, nums: list[int], p: int) -> int:
        # Step 1: Sort the array
        nums.sort()
        n = len(nums)

        low, high = 0, nums[-1] - nums[0]

        # Step 3: Binary search
        while low < high:
            mid = (low + high) // 2

            # Step 4: Try to form pairs
            count = 0
            i = 1
            while i < n and count < p:
                if nums[i] - nums[i - 1] <= mid:
                    count += 1
                    i += 2
                else:
                    i += 1

            # Binary search update
            if count >= p:
                high = mid
            else:
                low = mid + 1

        # Step 5: Return result
        return low
```

### 🐍 Python 3: Python 3   ||   13 lines,  bisect_left, w/example   ||   T/S: 93% / 97% — [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3.py`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/submissions/1662661191/](https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/submissions/1662661191/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/solutions/3402006/)_

```python
class Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3:
    def minimizeMax(self, nums: list[int], p: int) -> int:

        def pairCtr(mx: int) -> int:                        # Example: nums = [10,1,2,7,1,3]  p = 2
            cnt, idx = 0,1
            while idx < n:                                  #     nums.sort(): [1,1,2,3,7,10]
                if nums[idx] - nums[idx - 1] <= mx:
                    cnt+= 1                                 #            arr = sorted({1-1,2-1,3-2,7-3,10-7})
                    idx+= 1                                 #                = sorted({0,1,4,3})
                idx+= 1                                     #                = [0, 1, 3,4]
            return cnt                                      #                      |
                                                            #      arr[bisect_left(arr, p, key = pairCtr)]

        if p == 0: return 0

        n = len(nums)
        nums.sort()
        arr = sorted(b - a for a, b in pairwise(nums))

        return arr[bisect_left(arr, p, key = pairCtr)]
```
