[← Back to Binary Search](../../README.md)

# 🧩 #1498 — Number of Subsequences That Satisfy the Given Sum Condition (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition/Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1_test.py) · [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition/Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2_test.py) · [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition/Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3_test.py)

### 🐍 Python 1: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 99.52% 🔥 | 🌟 O(N * Log N) 🌟 | 🔥 Greedy 🔥 — [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1.py`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1.py)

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

```python
class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1:
    def numSubseq(self, nums: List[int], target: int) -> int:
        MOD = 10**9 + 7
        nums.sort()
        n = len(nums)

        # Step 2: Precompute powers of 2
        powers = [1] * n
        for i in range(1, n):
            powers[i] = (powers[i - 1] * 2) % MOD

        # Step 3: Two pointers
        left, right = 0, n - 1
        result = 0

        # Step 4: Use two-pointer approach
        while left <= right:
            if nums[left] + nums[right] <= target:
                result = (result + powers[right - left]) % MOD
                left += 1
            else:
                right -= 1

        # Step 5: Return result
        return result
```

### 🐍 Python 2: Sort+2-pointer vs Counting sort+binary search||C++11ms beats 99.40% — [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2.py`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Provide more options:
Sorting method: Use std::sort or custum counting sort
Moving r: just in normal 2-pointer r-- or use binary search with bigger jump for r

Python code is also made in the similar way
**Approach**

<!-- Describe your approach to solving the problem. -->
1. On the sorting part, more options: `std::is_sort` + `std::sort` for the 1st code (since is_sorted has TC $O(n)$). Counting sort is suitable for this question $\max(nums)/|nums|$ may be not be very larger than $\log_2(|nums|)$
2. Use a vector `pow2mod` to store the computations for $2^{exp}\pmod{mod:=10^9+7}$ ($exp=0,1,...n$)
3. Use 2 pointers `l=0, r=n-1` to find the `ans` as in following pseudo code

4. as other option, moving r can be changed by using `std::upper_bound` as a bigger moving as follows;
but it does not shorten the elapsed time.

5.  return `ans`
6. The Python code is using `sort + bisect.bisect_right`; the part for computation for `pow2mod` is dropped off; insteadly powers of 2 are directly computed in the main loop
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
std::sort:$O(n\log n)$
counting sort $O(n+\max(nums))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code|C++ 25ms**

**C++ Counting sort|11ms**

**Counting sort is used for [LC 2294. Partition Array Such That Maximum Difference Is K](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6859518/greedy-counting-sort-vs-sort-binary-search-c-beats-100-py3/)**

[Please turn on the english subitles if necessary]

**Python code**

_Explanation source: [original post](https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/solutions/6897272/)_

```python
class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2:
    def numSubseq(self, nums: List[int], target: int) -> int:
        n, mod=len(nums), 10**9+7
        nums.sort()
        l, r=0, n-1
        ans=0
        while l<=r:
            if nums[l]+nums[r]<=target:
                ans+=(1<<(r-l))
                if ans>=mod: ans%=mod
                l+=1
            else:
                #r-=1
                r=bisect.bisect_right(nums, target-nums[l], lo=l, hi=r)-1
        return ans
```

### 🐍 Python 3: 🔥🔥🔥 Easy Python Solution with Video 🔥🔥🔥 — [`Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3.py`](./Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3.py)

#### 📝 Explanation

**Approach**

**Complexity**

- Time complexity:
O(nlogn)

_Explanation source: [original post](https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/solutions/6891743/)_

```python
MOD: int = 10**9 + 7
class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3:
    def numSubseq(self, nums: List[int], target: int) -> int:
        ans: int = 0

        nums.sort()
        for start_idx in range(len(nums)):
            # We are counting the number of valid subsequences THAT HAVE nums[start_idx] and THAT DO NOT HAVE 
            # any elements from nums[0:start_idx]

            # Binary Search to find end_idx the "furthest-to-the-right" element such that min + max <= target
            left: int = start_idx - 1
            right: int = len(nums) - 1
            while left < right:
                mid: int = (left + right + 1) // 2
                if nums[start_idx] + nums[mid] <= target:
                    left = mid
                else:
                    right = mid - 1

            # at this point left = right and I can take any elements from start_idx + 1 to left to form a valid
            # subsequence (start_idx is to be taken anyway)
            if left == start_idx - 1:
                # that means nothing is valid
                break

            # arr = [5, 6, 11] target 11
            #        ^
            #           ^
            # left - start_idx
            ans += pow(2, left - start_idx, MOD)
            ans %= MOD

        return ans
```
