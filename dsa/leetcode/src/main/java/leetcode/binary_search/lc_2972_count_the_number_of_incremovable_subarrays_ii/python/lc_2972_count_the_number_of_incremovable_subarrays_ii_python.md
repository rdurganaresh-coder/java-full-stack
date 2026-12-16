[← Back to Binary Search](../../README.md)

# 🧩 #2972 — Count the Number of Incremovable Subarrays II (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of **positive** integers `nums`.

A subarray of `nums` is called **incremovable** if `nums` becomes **strictly increasing** on removing the subarray. For example, the subarray `[3, 4]` is an incremovable subarray of `[5, 3, 4, 6, 7]` because removing this subarray changes the array `[5, 3, 4, 6, 7]` to `[5, 6, 7]` which is strictly increasing.

Return _the total number of**incremovable** subarrays of_ `nums`.

**Note** that an empty array is considered strictly increasing.

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 10
    **Explanation:** The 10 incremovable subarrays are: [1], [2], [3], [4], [1,2], [2,3], [3,4], [1,2,3], [2,3,4], and [1,2,3,4], because on removing any one of these subarrays nums becomes strictly increasing. Note that you cannot select an empty subarray.
    

**Example 2:**
    
    
    **Input:** nums = [6,5,7,8]
    **Output:** 7
    **Explanation:** The 7 incremovable subarrays are: [5], [6], [5,7], [6,5], [5,7,8], [6,5,7] and [6,5,7,8].
    It can be shown that there are only 7 incremovable subarrays in nums.
    

**Example 3:**
    
    
    **Input:** nums = [8,7,6,6]
    **Output:** 3
    **Explanation:** The 3 incremovable subarrays are: [8,7,6], [7,6,6], and [8,7,6,6]. Note that [8,7] is not an incremovable subarray because after removing [8,7] nums becomes [6,6], which is sorted in ascending order but not strictly increasing.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2972_CountTheNumberOfIncremovableSubarraysIi_test.py`](../../../../../../test/python/binary_search/lc_2972_count_the_number_of_incremovable_subarrays_ii/Solution2972_CountTheNumberOfIncremovableSubarraysIi_test.py)

### 🐍 Python 1: Using Two Pointers  — [`Solution2972_CountTheNumberOfIncremovableSubarraysIi.py`](./Solution2972_CountTheNumberOfIncremovableSubarraysIi.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-incremovable-subarrays-ii/solutions/8340110/)_

```python
# https://leetcode.com/problems/count-the-number-of-incremovable-subarrays-ii/
class Solution2972_CountTheNumberOfIncremovableSubarraysIi:
    def incremovableSubarrayCount(self, nums) -> int:
        #the subarray is called incremovable if nums is striclty increasing after removing that subarray 
        #my approach is this 
        #find the shortest subarray such that if it is removed whole array is increasing 
        #consider this whole removed subarray as one 
        n=len(nums)
        left=0 
        right=n-1
        while left+1<n and nums[left]<nums[left+1]:
            left+=1
        #where left points -> nums[0] to nums[left] is stricly inc 
        if left==n-1:
            return n*(n+1)//2
        while right-1>=0 and nums[right]>nums[right-1]:
            right-=1
        #nwo nums[right] to nums[n-1] is striclty increasing 
        #find minimum merge 
        best_left_end=None
        best_right_end=None
        if n-1-(left+1)+1>right:
            best_left_end=0
            best_right_end=right-1
        else:
            best_left_end=left+1
            best_right_end=n-1
        best_ans=min(n-left-1,right)
        # i  and  j  are the pivot points 
        i=0 
        j=right
        cnt=n-j+1
        #dont count the whole array removal again
        cnt+=left+1
        while i<=left and j<n:
            if nums[i]<nums[j]:
                #we should update here
                cnt+=(n-j) 
                i+=1
                #i to j-1 is removed
                curr_ans=j-i
                if best_ans>curr_ans:
                    best_ans=curr_ans
                    best_left_end=i
                    best_right_end=j-1
            else:
                j+=1
        return cnt
        # print(best_left_end)
        # print(best_right_end)
        # print()
        # # now we consider the every node in
        # # best_left_end to best_right_end as a single node 
        # # as small parts of that cant be considered 
        # # everthing should be removed
        # left_sub=(best_left_end*(best_left_end+1))//2
        # right_sub=(n-1-best_right_end)*(n-best_right_end)//2
        # # a b c 3 d e f 
        # # number of subs including 3 
        # # a 3 d 
        # # 4 
        # # a 3,a 3 d,3,3 d  
        # invalid_sub=(to_left+1)*(to_right+1)
        # print(left_sub,invalid_sub,right_sub)
        # # left 8 7 -> a 
        # # a 6 6 
        # # a , a 6 , a 6 6
        # # there is a problem with this approach 
        # # this is countign only minmum removeal subs 



        # #how will i do the brute force 
        # #brute force -> binary search - contribution elimination ig 
        # return invalid_sub
        # n=len(nums)
        # prefix=[False]*(n)
        # suffix=[False]*(n)
        # prefix[0]=True 
        # suffix[-1]=True 
        # # print(suffix[3])
        # for i in range(1,n):
        #     prefix[i]=prefix[i-1] and (nums[i]>nums[i-1])
        # for i in range(n-2,-1,-1):
        #     suffix[i]=suffix[i+1] and (nums[i+1]>nums[i])
        # # print(suffix[3])
        # # for every index find right Boundary 
        # def find_right(idx):
        #     low=idx+1
        #     high=n-1
        #     ans=n
        #     while low<=high:
        #         mid=(low+high)>>1 
        #         if suffix[mid] and (nums[mid]>nums[idx-1] if idx>0 else float('-inf')):
        #             ans=mid
        #             high=mid-1
        #         else:
        #             low=mid+1
        #     return ans
        # right=[None]*(n)
        # cnt=0
        # for i in range(n):
        #     if prefix[i-1] or i==0:
        #         idx=find_right(i)
        #         if idx!=None:
        #             #idx points to the front 
        #             if (nums[i-1] if i>0 else float('-inf')) < (nums[idx] if idx!=n else float('inf')):
        #                 cnt+=(n-idx+1)
        #                 right[i]=idx
        #             else:
        #                 right[i]=n
        #                 cnt+=1
        # print(right)
        # return cnt
```
