[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #923 — 3Sum With Multiplicity (Python)

## 📖 Problem Statement

Given an integer array `arr`, and an integer `target`, return the number of tuples `i, j, k` such that `i < j < k` and `arr[i] + arr[j] + arr[k] == target`.

As the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** arr = [1,1,2,2,3,3,4,4,5,5], target = 8
    **Output:** 20
    **Explanation:**
    Enumerating by the values (arr[i], arr[j], arr[k]):
    (1, 2, 5) occurs 8 times;
    (1, 3, 4) occurs 8 times;
    (2, 2, 4) occurs 2 times;
    (2, 3, 3) occurs 2 times.
    

**Example 2:**
    
    
    **Input:** arr = [1,1,2,2,2,2], target = 5
    **Output:** 12
    **Explanation:**
    arr[i] = 1, arr[j] = arr[k] = 2 occurs 12 times:
    We choose one 1 from [1,1] in 2 ways,
    and two 2s from [2,2,2,2] in 6 ways.
    

**Example 3:**
    
    
    **Input:** arr = [2,1,3], target = 6
    **Output:** 1
    **Explanation:** (1, 2, 3) occured one time in the array so we return 1.
    

**Constraints:**

  * `3 <= arr.length <= 3000`
  * `0 <= arr[i] <= 100`
  * `0 <= target <= 300`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0923_Problem3sumWithMultiplicity_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0923_3sum_with_multiplicity/Solution0923_Problem3sumWithMultiplicity_Approach1_test.py) · [`Solution0923_Problem3sumWithMultiplicity_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0923_3sum_with_multiplicity/Solution0923_Problem3sumWithMultiplicity_Approach2_test.py) · [`Solution0923_Problem3sumWithMultiplicity_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0923_3sum_with_multiplicity/Solution0923_Problem3sumWithMultiplicity_Approach3_test.py)

### 🐍 Python 1: [Python] 3Sum Approach with Explanation — [`Solution0923_Problem3sumWithMultiplicity_Approach1.py`](./Solution0923_Problem3sumWithMultiplicity_Approach1.py)

#### 📝 Explanation

**Introduction**

Given an array of integers `arr`, determine how many tuples $(i, j, k)$ exist such that $0 \leq i < j < k < \text{len}(arr)$ and `arr[i]`$+$`arr[j]`$+$`arr[k]`$= target$.

This problem is similar to [15. 3Sum](https://leetcode.com/problems/3sum/), except it differs in one major way: where the similar problem requires all unique tuples, this problem requires the number of all tuples (which need not be unique).

---

**Base Approach**

To begin, let's understand how the 3-sum algorithm works. First, ensure that the array is sorted in ascending order (descending order works too, but we'll stick to ascending).

Next, we want a for-loop that will iterate through the array.

Notice that we leave the last two indexes of the array untouched. This is because this for-loop will **serve as a pointer to the lowest value in the resulting tuple**; i.e., this pointer tries to find $i$ in $(i, j, k)$. This also means that the resulting right end of the array (i.e., `arr[i+1:]`) will contain our remaining two pointers $j$ and $k$.

Notice now that we have simplified the problem from a 3-sum to a 2-sum; i.e., instead of finding $(i, j, k)$ in `arr` where `arr[i]`$+$`arr[j]`$+$`arr[k]`$= target$, we now only need to find $(j, k)$ in `arr[i+1:]` where `arr[j]`$+$`arr[k]`$= target \,-$`arr[i]`. The implementation that follows should then be similar to [1. Two Sum](https://leetcode.com/problems/two-sum/).

In case you are not familiar with the 2-sum algorithm: in a sorted ascending array, we have 2 pointers $j$ and $k$ pointing to the two ends of the array. Then, in binary-search fashion, if `arr[j]`$+$`arr[k]`$< target$, we **increment $j$ to increase the value of `arr[j]`**; if `arr[j]`$+$`arr[k]`$> target$, we **decrement `k` to decrease the value of `arr[k]`**; we continue doing this until we have found a suitable $(j, k)$ or $j \geq k$.

Putting it all together, we have:

---

**Tweaking the Algorithm**

If you tried running the code above, it would give you the wrong answer. Let's use the testcase as an example:

The problem comes when there are multiple instances of the same number. In the above example, after finding that $(j, k) = (2, 9)$ satisfies the equation, we simply shift the pointers and continue, **without realising that $(j, k) = (3, 9)$ and $(j, k) = (2, 8)$ are both valid tuples as well**. Hence, we end up missing some possible tuples if we shift the pointers. But how do we know when to shift the pointers and when not to?

The trick in this case is to **reconsider the way that we are counting the number of valid tuples**. In the above code, we simply increment the counter by 1 (`res += 1`), but we can do this more efficiently if we had the number of instances of `arr[j]` and `arr[k]` respectively. Of course, we will need to take into account different cases whereby `arr[i]`, `arr[j]`, and/or `arr[k]` may not be fully unqiue. Since `arr[i]`$\leq$`arr[j]`$\leq$`arr[k]`, we have the following cases:

To incorporate this into our code, we then have to make sure that we do not check the same number twice. To do so, we can simply **shift our pointers by the number of instances of the number**, instead of incrementing or decrementing by 1 each time.

**TC: $O(n^2)$**, where $n$ is the length of `arr`, due to the nested while loop.
**SC: $O(n)$**, due to the Counter object.

---

_Explanation source: [original post](https://leetcode.com/problems/3sum-with-multiplicity/solutions/1918718/)_

```python
class Solution0923_Problem3sumWithMultiplicity_Approach1:
    def threeSumMulti(self, arr: List[int], target: int) -> int:
        arr.sort()
        cnt = Counter(arr)  # obtain the number of instances of each number
        res, i, l = 0, 0, len(arr)

        while i < l:  # in replacement of the for-loop, so that we can increment i by more than 1
            j, k = i, l - 1  # j should be the leftmost index, hence j=i instead of j=i+1

            while j < k:  # i <= j < k; arr[i] <= arr[j] <= arr[k]
                if arr[i] + arr[j] + arr[k] < target:
                    j += cnt[arr[j]]
                elif arr[i] + arr[j] + arr[k] > target:
                    k -= cnt[arr[k]]

                else:  # arr[i] + arr[j] + arr[k] == target
                    if arr[i] != arr[j] != arr[k]:  # Case 1: All the numbers are different
                        res += cnt[arr[i]] * cnt[arr[j]] * cnt[arr[k]]
                    elif arr[i] == arr[j] != arr[k]:  # Case 2: The smaller two numbers are the same
                        res += cnt[arr[i]] * (cnt[arr[i]] - 1) * cnt[arr[k]] // 2  # math.comb(cnt[arr[i]], 2) * cnt[arr[k]]
                    elif arr[i] != arr[j] == arr[k]:  # Case 3: The larger two numbers are the same
                        res += cnt[arr[i]] * cnt[arr[j]] * (cnt[arr[j]] - 1) // 2  # math.comb(cnt[arr[j]], 2) * cnt[arr[i]]
                    else:  # Case 4: All the numbers are the same
                        res += cnt[arr[i]] * (cnt[arr[i]] - 1) * (cnt[arr[i]] - 2) // 6  # math.comb(cnt[arr[i]], 3)
					# Shift pointers by the number of instances of the number
                    j += cnt[arr[j]]
                    k -= cnt[arr[k]]

            i += cnt[arr[i]]  # Shift pointer by the number of instances of the number

        return res % int(1e9 + 7)
```

### 🐍 Python 2: ✅ Six Simple Lines of Code — [`Solution0923_Problem3sumWithMultiplicity_Approach2.py`](./Solution0923_Problem3sumWithMultiplicity_Approach2.py)

```python
class Solution0923_Problem3sumWithMultiplicity_Approach2:
    def threeSumMulti(self, a: List[int], t3: int) -> int:
        z,res = Counter(a),0
        for vi,vj in combinations(sorted(z),2):
            vk = t3-vi-vj
            res += vi<vj<vk and z[vi]*z[vj]*z[vk] or \
                vk==vi and comb(z[vi],2)*z[vj] or vk==vj and comb(z[vj],2)*z[vi]

        return (comb(z[t3/3],3)+res)%(10**9+7)
```

### 🐍 Python 3: Easy to understand soln | O(n^2) || JAVA || PYTHON3 || C++ || JAVASCRIPT — [`Solution0923_Problem3sumWithMultiplicity_Approach3.py`](./Solution0923_Problem3sumWithMultiplicity_Approach3.py)

#### 📝 Explanation

**Intuition**

Hey friend! So, when you first see a problem like "3Sum With Multiplicity," your mind probably jumps straight to the classic `3Sum` problem. You need to find three numbers `nums[i]`, `nums[j]`, `nums[k]` that add up to a `target`, with `i < j < k`.

The "multiplicity" part is the tricky bit. It means we have to count all *unique combinations of indices* that satisfy the sum, even if the numbers themselves are identical. If you have `[1,1,1]` and `target = 3`, there's only one way to pick three `1`s, but if you had `[1_0, 1_1, 1_2]`, that's one triplet `(0,1,2)`. If you had `[1,1,2,2,3,3]` and `target = 6`, `(1,2,3)` can be formed in many ways depending on which `1`, `2`, and `3` you pick!

My first thought is usually to try `O(n^3)` with three nested loops, but with `n` up to `3000`, that's way too slow! `3000^3` is huge. We need something faster.

**Approach**

Okay, so `O(n^3)` is out. How about `O(n^2)`? That's the go-to for `3Sum` problems.

Here's the plan:
1.  **Sort the array**: This is super helpful because it lets us use the two-pointer technique for the remaining two numbers. Sorting `nums = [1,1,2,2,3,3]` makes it easy to find duplicates.
2.  **Fix one number**: We'll iterate through the sorted array with a pointer `i` from `0` to `n-3`. For each `nums[i]`, we need to find two other numbers `nums[j]` and `nums[k]` that sum up to `target - nums[i]`. Let's call this `requiredSum`.
3.  **Two Pointers for the remaining sum**: We'll use two more pointers, `j` starting at `i+1` and `k` starting at `n-1`. These two pointers will try to find `nums[j] + nums[k] == requiredSum`.

Now, the tricky part is handling the duplicates and counting correctly:

Input: `nums = [1,1,2,2,3,3]`, `target = 6`

Let's walk through the logic with this example:
*   First, we sort `nums`: it's already `[1,1,2,2,3,3]`.
*   We start with `i = 0`, so `nums[i] = 1`.
    *   The `requiredSum` for `nums[j]` and `nums[k]` is `target - nums[i] = 6 - 1 = 5`.
    *   Initialize `j = i + 1 = 1` and `k = n - 1 = 5`.
    *   While `j < k`:
        *   `nums[j] + nums[k]` is `nums[1] + nums[5] = 1 + 3 = 4`.
        *   Since `4 < 5` (`currentSum < requiredSum`), we need a larger sum, so increment `j` to `2`.
        *   Now `nums[j] + nums[k]` is `nums[2] + nums[5] = 2 + 3 = 5`.
        *   This is a `MATCH`! (`currentSum == requiredSum`).
            *   **Here's the key part for multiplicity:** `nums[j]` (`2`) is **not equal** to `nums[k]` (`3`).
            *   We count how many consecutive `2`s there are starting from `j`. `nums[2]=2`, `nums[3]=2`. So there are `2` occurrences of `2`. Let `jCount = 2`. After counting, `j` moves to `4`.
            *   We count how many consecutive `3`s there are starting from `k`. `nums[5]=3`, `nums[4]=3`. So there are `2` occurrences of `3`. Let `kCount = 2`. After counting, `k` moves to `3`.
            *   The number of ways to pick one `2` and one `3` is `jCount * kCount = 2 * 2 = 4`. We add this `4` to our total `count`.
            *   Then, we move `j` and `k` one step further (`j++`, `k--`) to look for new pairs.
        *   Now `j` is `5` and `k` is `2`. Since `j >= k`, the inner loop stops.
*   `i` increments. The process repeats.

**What if `nums[j]` and `nums[k]` *were* equal?**
Say `nums = [2,2,2]`, `target = 6`.
*   `i = 0`, `nums[i] = 2`. `requiredSum = 6 - 2 = 4`.
*   `j = 1`, `k = 2`.
*   `nums[j] + nums[k]` is `nums[1] + nums[2] = 2 + 2 = 4`. This is a `MATCH`!
    *   Since `nums[j]` (`2`) **is equal** to `nums[k]` (`2`), all numbers between `j` and `k` (inclusive) are identical.
    *   We have `k - j + 1` identical numbers. In this case, `2 - 1 + 1 = 2` numbers.
    *   We need to choose `2` elements from these `length` identical numbers. The number of ways to do this is given by the combination formula `(length * (length - 1)) / 2`.
    *   So, `(2 * (2 - 1)) / 2 = 1`. We add `1` to `count`.
    *   Once this case happens, we've found all valid pairs for this `i` and these `j, k` values, so we can `break` the inner `j,k` loop.

Remember to take the result modulo `10^9 + 7` because the answer can be very large!

⭐ **Key Insight**: Sort the array and use a two-pointer approach. When `nums[j] + nums[k]` matches the `requiredSum`, carefully count combinations based on whether `nums[j] == nums[k]` (using the combination formula `n*(n-1)/2`) or `nums[j] != nums[k]` (using the product of their individual counts).

**Complexity**

- Time complexity: `O(n²)`
  Sorting takes `O(n log n)`. The main part involves a loop for `i` (from `0` to `n-3`) and then a two-pointer scan for `j` and `k` which takes `O(n)` time. So, `O(n log n + n * n) = O(n²)`.

- Space complexity: `O(1)`
  We only use a few extra variables for pointers and counts. If we consider the space used by sorting, it might be `O(log n)` or `O(n)` depending on the sorting algorithm implementation, but generally, auxiliary space is `O(1)`.

_Explanation source: [original post](https://leetcode.com/problems/3sum-with-multiplicity/solutions/7643247/)_

```python
class Solution0923_Problem3sumWithMultiplicity_Approach3:
    def threeSumMulti(self, nums: list[int], target: int) -> int:
        nums.sort()
        n = len(nums)
        count = 0
        MOD = 1_000_000_007

        for i in range(n - 2):
            j = i + 1
            k = n - 1
            req_sum = target - nums[i]

            while j < k:
                current_sum = nums[j] + nums[k]
                if current_sum == req_sum:
                    # Case 1: nums[j] and nums[k] are different
                    if nums[j] != nums[k]:
                        j_count = 1
                        k_count = 1
                        # Count occurrences of nums[j]
                        while j + 1 < k and nums[j] == nums[j+1]:
                            j_count += 1
                            j += 1
                        # Count occurrences of nums[k]
                        while k - 1 > j and nums[k] == nums[k-1]:
                            k_count += 1
                            k -= 1

                        count += (j_count * k_count)
                        j += 1 # Move j to find new distinct number
                        k -= 1 # Move k to find new distinct number
                    # Case 2: nums[j] and nums[k] are the same
                    else: # nums[j] == nums[k]
                        # All elements from j to k are identical
                        length = k - j + 1
                        # Choose 2 elements from 'length' identical elements
                        count += (length * (length - 1)) // 2
                        break # All valid pairs for current i are found
                elif current_sum < req_sum:
                    j += 1
                else: # current_sum > req_sum
                    k -= 1

        return int(count % MOD)
```
