[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2171 — Removing Minimum Number of Magic Beans (Python)

## 📖 Problem Statement

You are given an array of **positive** integers `beans`, where each integer represents the number of magic beans found in a particular magic bag.

**Remove** any number of beans (**possibly none**) from each bag such that the number of beans in each remaining **non-empty** bag (still containing **at least one** bean) is **equal**. Once a bean has been removed from a bag, you are **not** allowed to return it to any of the bags.

Return _the**minimum** number of magic beans that you have to remove_.

**Example 1:**
    
    
    **Input:** beans = [4,1,6,5]
    **Output:** 4
    **Explanation:** 
    - We remove 1 bean from the bag with only 1 bean.
      This results in the remaining bags: [4,**_0_** ,6,5]
    - Then we remove 2 beans from the bag with 6 beans.
      This results in the remaining bags: [4,0,**_4_** ,5]
    - Then we remove 1 bean from the bag with 5 beans.
      This results in the remaining bags: [4,0,4,**_4_**]
    We removed a total of 1 + 2 + 1 = 4 beans to make the remaining non-empty bags have an equal number of beans.
    There are no other solutions that remove 4 beans or fewer.
    

**Example 2:**
    
    
    **Input:** beans = [2,10,3,2]
    **Output:** 7
    **Explanation:**
    - We remove 2 beans from one of the bags with 2 beans.
      This results in the remaining bags: [_**0**_ ,10,3,2]
    - Then we remove 2 beans from the other bag with 2 beans.
      This results in the remaining bags: [0,10,3,_**0**_]
    - Then we remove 3 beans from the bag with 3 beans. 
      This results in the remaining bags: [0,10,_**0**_ ,0]
    We removed a total of 2 + 2 + 3 = 7 beans to make the remaining non-empty bags have an equal number of beans.
    There are no other solutions that removes 7 beans or fewer.
    

**Constraints:**

  * `1 <= beans.length <= 10^5`
  * `1 <= beans[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2171_RemovingMinimumNumberOfMagicBeans_test.py`](../../../../../../test/python/arrays/lc_2171_removing_minimum_number_of_magic_beans/Solution2171_RemovingMinimumNumberOfMagicBeans_test.py)

### 🐍 Python 1: SIMPLE SRUJAN DIMPLE — [`Solution2171_RemovingMinimumNumberOfMagicBeans.py`](./Solution2171_RemovingMinimumNumberOfMagicBeans.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
the final equal val will be surely in array
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/removing-minimum-number-of-magic-beans/solutions/8397017/)_

```python
#SHIZUKA 
class Solution2171_RemovingMinimumNumberOfMagicBeans:
    def minimumRemoval(self, nums: List[int]) -> int:
        """
        remove minimum Number of Magic Beans 

        if we remove the bag make rem all equal 
        """
        n=len(nums)
        nums.sort()
        pref=[0]*(n)
        for i in range(n):
            pref[i]=(pref[i-1] if i>0 else 0)+nums[i]
        cnt=float('inf')
        for val in nums:
            #if less than val remove comp 
            ans=0
            idx=bisect.bisect_left(nums,val)
            ans=(pref[idx-1] if idx>0 else 0)
            ans+=pref[-1]-(pref[idx-1] if idx>0 else 0)-(n-idx)*(val)
            cnt=min(cnt,ans)
        return cnt
```
