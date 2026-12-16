[← Back to Dynamic Programming](../../README.md)

# 🧩 #3388 — Count Beautiful Splits in an Array (Python)

## 📖 Problem Statement

You are given an array `nums`.

A split of an array `nums` is **beautiful** if:

  1. The array `nums` is split into three subarrays: `nums1`, `nums2`, and `nums3`, such that `nums` can be formed by concatenating `nums1`, `nums2`, and `nums3` in that order.
  2. The subarray `nums1` is a prefix of `nums2` **OR** `nums2` is a prefix of `nums3`.



Return the **number of ways** you can make this split.

**Example 1:**

**Input:** nums = [1,1,2,1]

**Output:** 2

**Explanation:**

The beautiful splits are:

  1. A split with `nums1 = [1]`, `nums2 = [1,2]`, `nums3 = [1]`.
  2. A split with `nums1 = [1]`, `nums2 = [1]`, `nums3 = [2,1]`.



**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 0

**Explanation:**

There are 0 beautiful splits.

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `0 <= nums[i] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3388_CountBeautifulSplitsInAnArray_Approach1_test.py`](../../../../../../test/python/dp/lc_3388_count_beautiful_splits_in_an_array/Solution3388_CountBeautifulSplitsInAnArray_Approach1_test.py) · [`Solution3388_CountBeautifulSplitsInAnArray_Approach2_test.py`](../../../../../../test/python/dp/lc_3388_count_beautiful_splits_in_an_array/Solution3388_CountBeautifulSplitsInAnArray_Approach2_test.py)

### 🐍 Python 1: ✅ Simple O(n^2) with prefix hashes explained — [`Solution3388_CountBeautifulSplitsInAnArray_Approach1.py`](./Solution3388_CountBeautifulSplitsInAnArray_Approach1.py)

#### 📝 Explanation

We have to check if nums1 is a prefix of nums2 or nums2 is a prefix of nums3.

**Approach 1: Brute Force O(n^3), TLE**

Let's start from brute force approach to get an intuition.

Let's just run double for loops to split nums into nums1 + nums2 + nums3

Now we can check if nums1 is a prefix of nums2.
For that two conditions should be met:

If they both met then nums1 is a prefix of nums2.

Then we do the same check for nums2 is a prefix of nums3.

- Time complexity:  $$O(n^3)$$
- Space complexity:  $$O(1)$$

But this approach will fail by TLE.

**Approach 2: Prefix Hash O(n^2), AC**

We can improve prefix values checks by precalculating hash values of each prefix in array and compare hashs values instead of prefixes that will improve prefix check O(n) -> O(1).

For that let's calculate array hashes that will store for every index i and length l hash of subarray [i...l). It can be done in O(n^2) increasing l and reusing hashes for l - 1 so each hash calculation will take O(1).

And using hashes array prefix check become O(1) resulting in total O(n^2).
Example for nums1 is a prefix of nums2 and similar nums2 is a prefix of nums3.

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-splits-in-an-array/solutions/7461271/)_

```python
class Solution3388_CountBeautifulSplitsInAnArray_Approach1:
    def beautifulSplits(self, nums: List[int]) -> int:
        n = len(nums)

        result = 0
        for i in range(1, n):
            for j in range(i + 1, n):
                # nums1 = [0, i) => len(nums1) = i
                # nums2 = [i, j) => len(nums2) = j - i
                # nums3 = [j, n) => len(nums3) = n - j

                p1 = (j >= 2 * i and all(nums[k] == nums[i + k] for k in range(i)))
                if p1:
                    result += 1
                    continue

                p2 = (j - i <= n - j and all(nums[i + k] == nums[j + k] for k in range(j - i)))
                if p2:
                    result += 1
                    continue

        return result
```

### 🐍 Python 2: Handling double counting in z-function — [`Solution3388_CountBeautifulSplitsInAnArray_Approach2.py`](./Solution3388_CountBeautifulSplitsInAnArray_Approach2.py)

#### 📝 Explanation

**Intuition**

As we need to check for the prefixes we can think of using `z-array`computed using `z-function`. But we need to tweak a little to perfrom for all indices by using `offset`.

**Approach**

1. First count all the subarrays where `nums1` is a prefix of `nums2`.
2. Then count all the subarrays where `nums2` is a prefix of `nums1` by not double counting.
3. **Double counting** happens in the 2nd step when the assumed `nums1` is a prefix of `nums2`. We can perform an addtional check like `!(z[len(nums1)]>=len(nums1))` but sometimes from the values in the `z-array` we might get a case where '`nums1` is a prefix of `nums2`' but `len(nums1)>len(nums2)` due to z-function. To handle this we can add another condition and finally the cumulative condition is :
`!(z[len(nums1)]>=len(nums1)) && len(nums1)>len(nums2)`.

**For example,**

1. double counting might occur for `[2,2,2,2,2,2]`
`[2,2] [2,2] [2,2]` -> `nums1` is a prefix of `nums2` -> +1
and `nums2` is a prefix of `nums3` -> +1 but only one shoud be counted.
2. in a case where
`nums`= `[2,2,2,2,2,2,2,2,7]`
`z-arr`=`[0,7,6,5,4,3,2,1,0]`
`[2,2,2,2] [2,2] [2,2,7]` -> for this split by using z-function values, we might get`z[4]>=4` but does not imply that `nums1` is a prefix of `nums2`.

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-splits-in-an-array/solutions/6280479/)_

```python
class Solution3388_CountBeautifulSplitsInAnArray_Approach2:
    def beautifulSplits(self, nums: List[int]) -> int:
        cnt=0
        def z_func(s,offset):
            n=len(s)-offset
            z=[0]*n
            l,r=0,0
            for i in range(1,n):
                if i<r:z[i]=min(r-i,z[i-l])
                while i+z[i]<n and s[i+z[i]+offset]==s[z[i]+offset]:z[i]+=1
                if i+z[i]>r:l,r=i,i+z[i]
            return z

        n=len(nums)
        z=z_func(nums,0)
        for i in range(1,n):cnt+=(z[i]>=i)*(n-i-i)
        for offset in range(1,n-1):
            z2=z_func(nums,offset)
            for i in range(1,len(z2)):
                cnt+=(z2[i]>=i) and (not z[offset]>=offset or i<offset)
        return cnt
```
