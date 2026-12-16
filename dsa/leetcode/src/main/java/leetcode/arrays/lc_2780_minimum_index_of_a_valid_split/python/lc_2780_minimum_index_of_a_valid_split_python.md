[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2780 — Minimum Index of a Valid Split (Python)

## 📖 Problem Statement

An element `x` of an integer array `arr` of length `m` is **dominant** if **more than half** the elements of `arr` have a value of `x`.

You are given a **0-indexed** integer array `nums` of length `n` with one **dominant** element.

You can split `nums` at an index `i` into two arrays `nums[0, ..., i]` and `nums[i + 1, ..., n - 1]`, but the split is only **valid** if:

  * `0 <= i < n - 1`
  * `nums[0, ..., i]`, and `nums[i + 1, ..., n - 1]` have the same dominant element.



Here, `nums[i, ..., j]` denotes the subarray of `nums` starting at index `i` and ending at index `j`, both ends being inclusive. Particularly, if `j < i` then `nums[i, ..., j]` denotes an empty subarray.

Return _the**minimum** index of a **valid split**_. If no valid split exists, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,2]
    **Output:** 2
    **Explanation:** We can split the array at index 2 to obtain arrays [1,2,2] and [2]. 
    In array [1,2,2], element 2 is dominant since it occurs twice in the array and 2 * 2 > 3. 
    In array [2], element 2 is dominant since it occurs once in the array and 1 * 2 > 1.
    Both [1,2,2] and [2] have the same dominant element as nums, so this is a valid split. 
    It can be shown that index 2 is the minimum index of a valid split. 

**Example 2:**
    
    
    **Input:** nums = [2,1,3,1,1,1,7,1,2,1]
    **Output:** 4
    **Explanation:** We can split the array at index 4 to obtain arrays [2,1,3,1,1] and [1,7,1,2,1].
    In array [2,1,3,1,1], element 1 is dominant since it occurs thrice in the array and 3 * 2 > 5.
    In array [1,7,1,2,1], element 1 is dominant since it occurs thrice in the array and 3 * 2 > 5.
    Both [2,1,3,1,1] and [1,7,1,2,1] have the same dominant element as nums, so this is a valid split.
    It can be shown that index 4 is the minimum index of a valid split.

**Example 3:**
    
    
    **Input:** nums = [3,3,3,3,7,2,2]
    **Output:** -1
    **Explanation:** It can be shown that there is no valid split.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `nums` has exactly one dominant element.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2780_MinimumIndexOfAValidSplit_Approach1_test.py`](../../../../../../test/python/arrays/lc_2780_minimum_index_of_a_valid_split/Solution2780_MinimumIndexOfAValidSplit_Approach1_test.py) · [`Solution2780_MinimumIndexOfAValidSplit_Approach2_test.py`](../../../../../../test/python/arrays/lc_2780_minimum_index_of_a_valid_split/Solution2780_MinimumIndexOfAValidSplit_Approach2_test.py) · [`Solution2780_MinimumIndexOfAValidSplit_Approach3_test.py`](../../../../../../test/python/arrays/lc_2780_minimum_index_of_a_valid_split/Solution2780_MinimumIndexOfAValidSplit_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2780_MinimumIndexOfAValidSplit_Approach1.py`](./Solution2780_MinimumIndexOfAValidSplit_Approach1.py)

```python
class Solution2780_MinimumIndexOfAValidSplit_Approach1:
    def minimumIndex(self, nums: List[int]) -> int:
        first_map = defaultdict(int)
        second_map = defaultdict(int)
        n = len(nums)

        # Add all elements of nums to second_map
        for num in nums:
            second_map[num] += 1

        for index in range(n):
            # Create split at current index
            num = nums[index]
            second_map[num] -= 1
            first_map[num] += 1

            # Check if valid split
            if (
                first_map[num] * 2 > index + 1
                and second_map[num] * 2 > n - index - 1
            ):
                return index

        # No valid split exists
        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2780_MinimumIndexOfAValidSplit_Approach2.py`](./Solution2780_MinimumIndexOfAValidSplit_Approach2.py)

```python
class Solution2780_MinimumIndexOfAValidSplit_Approach2:
    def minimumIndex(self, nums: List[int]) -> int:
        # Find the majority element
        x = nums[0]
        count = 0
        x_count = 0
        n = len(nums)

        for num in nums:
            if num == x:
                count += 1
            else:
                count -= 1
            if count == 0:
                x = num
                count = 1

        # Count frequency of majority element
        for num in nums:
            if num == x:
                x_count += 1

        # Check if valid split is possible
        count = 0
        for index in range(n):
            if nums[index] == x:
                count += 1
            remaining_count = x_count - count
            if count * 2 > index + 1 and remaining_count * 2 > n - index - 1:
                return index

        return -1
```

### 🐍 Python 3: Boyer–Moore majority vote algo vs Las Vegas|beats 100% — [`Solution2780_MinimumIndexOfAValidSplit_Approach3.py`](./Solution2780_MinimumIndexOfAValidSplit_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use Boyer–Moore majority vote algo
For comparsion, a method using hashmap is also made.
Las Vegas algorithm using random number is also given.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `cnt=0, xM=0` where `xM` is the winner for voting
2. Apply Boyer–Moore majority vote algo to find `xM` like in solving [Leetcode 169. Majority Element](https://leetcode.com/problems/majority-element/solutions/4713145/hashtable-boyer-moore-majority-vote-algo-bit-manip-las-vegas-3ms-beats-99-85/)
3. Use `count` to find the votes for `xM` denoted by `maxF`
4. Initialize `cntxM=0`
5. Use a loop to proceed to count `cntxM` & `maxF-cntxM` to find the valid spilt

6. Instead of Boyer–Moore majority voting, a method using hashmap is also made which is slow.
7.  Add 2 passes version which is suggested by @Sergei; Python code is made.
8. probabilistic algorithm of Las Vegas is suggested by @bigmangohead
9. A probabilistic algorithm of Las Vegas without replacemnet is also done which reduces the worst case for TC from $O(\infty)$ to $O(n^2)$ wheras the average time complexity is  still $O(n)$
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
hashmap: $O(n)$
**Code|C++ 0ms| 2 passes ver using the suggestion by @Sergei**

**Using hashmap (std::unordered_map)|19ms**

**C++ using probabilistic algorithm of Las Vegas suggested by @bigmangohead||0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-index-of-a-valid-split/solutions/6583878/)_

```python
class Solution2780_MinimumIndexOfAValidSplit_Approach3:
    def minimumIndex(self, nums: List[int]) -> int:
        n=len(nums)
        cnt, xM=0, 0
        for x in nums:
            if cnt==0: xM=x
            cnt+=(x==xM)*2-1

        cntL, cntR, i=0, 0, 0
        while i<n and cntL*2<=i:
            cntL+=nums[i]==xM
            i+=1
        i-=1
        for j in range(i+1, n):
            cntR+=nums[j]==xM

        return i if cntR*2>(n-i-1) else -1
```
