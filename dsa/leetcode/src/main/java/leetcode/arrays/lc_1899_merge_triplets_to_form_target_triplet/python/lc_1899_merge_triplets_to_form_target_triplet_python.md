[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1899 — Merge Triplets to Form Target Triplet (Python)

## 📖 Problem Statement

A **triplet** is an array of three integers. You are given a 2D integer array `triplets`, where `triplets[i] = [a_i, b_i, c_i]` describes the `i^th` **triplet**. You are also given an integer array `target = [x, y, z]` that describes the **triplet** you want to obtain.

To obtain `target`, you may apply the following operation on `triplets` **any number** of times (possibly **zero**):

  * Choose two indices (**0-indexed**) `i` and `j` (`i != j`) and **update** `triplets[j]` to become `[max(a_i, a_j), max(b_i, b_j), max(c_i, c_j)]`. 
    * For example, if `triplets[i] = [2, 5, 3]` and `triplets[j] = [1, 7, 5]`, `triplets[j]` will be updated to `[max(2, 1), max(5, 7), max(3, 5)] = [2, 7, 5]`.



Return `true` _if it is possible to obtain the_`target` _**triplet** _`[x, y, z]`_as an**element** of _`triplets` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** triplets = [[2,5,3],[1,8,4],[1,7,5]], target = [2,7,5]
    **Output:** true
    **Explanation:** Perform the following operations:
    - Choose the first and last triplets [_[2,5,3]_ ,[1,8,4],_[1,7,5]_]. Update the last triplet to be [max(2,1), max(5,7), max(3,5)] = [2,7,5]. triplets = [[2,5,3],[1,8,4],_[2,7,5]_]
    The target triplet [2,7,5] is now an element of triplets.
    

**Example 2:**
    
    
    **Input:** triplets = [[3,4,5],[4,5,6]], target = [3,2,5]
    **Output:** false
    **Explanation:** It is impossible to have [3,2,5] as an element because there is no 2 in any of the triplets.
    

**Example 3:**
    
    
    **Input:** triplets = [[2,5,3],[2,3,4],[1,2,5],[5,2,3]], target = [5,5,5]
    **Output:** true
    **Explanation:** Perform the following operations:
    - Choose the first and third triplets [_[2,5,3]_ ,[2,3,4],_[1,2,5]_ ,[5,2,3]]. Update the third triplet to be [max(2,1), max(5,2), max(3,5)] = [2,5,5]. triplets = [[2,5,3],[2,3,4],_[2,5,5]_ ,[5,2,3]].
    - Choose the third and fourth triplets [[2,5,3],[2,3,4],_[2,5,5]_ ,_[5,2,3]_]. Update the fourth triplet to be [max(2,5), max(5,2), max(5,3)] = [5,5,5]. triplets = [[2,5,3],[2,3,4],[2,5,5],_[5,5,5]_].
    The target triplet [5,5,5] is now an element of triplets.
    

**Constraints:**

  * `1 <= triplets.length <= 10^5`
  * `triplets[i].length == target.length == 3`
  * `1 <= a_i, b_i, c_i, x, y, z <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1899_MergeTripletsToFormTargetTriplet_Approach1_test.py`](../../../../../../test/python/arrays/lc_1899_merge_triplets_to_form_target_triplet/Solution1899_MergeTripletsToFormTargetTriplet_Approach1_test.py) · [`Solution1899_MergeTripletsToFormTargetTriplet_Approach2_test.py`](../../../../../../test/python/arrays/lc_1899_merge_triplets_to_form_target_triplet/Solution1899_MergeTripletsToFormTargetTriplet_Approach2_test.py)

### 🐍 Python 1: Easy to understand. — [`Solution1899_MergeTripletsToFormTargetTriplet_Approach1.py`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/solutions/7831588/)_

```python
class Solution1899_MergeTripletsToFormTargetTriplet_Approach1:
    def mergeTriplets(self, triplets: List[List[int]], target: List[int]) -> bool:
        if target in triplets:
            return True
        curr = [0, 0, 0]
        for i in range(len(triplets)):
            flag = False
            if target[0] == triplets[i][0] and curr[0] != target[0]:
                flag = True
            if target[1] == triplets[i][1] and curr[1] != target[1]:
                flag = True
            if target[2] == triplets[i][2] and curr[2] != target[2]:
                flag = True
            if flag:
                temp = curr
                curr = [max(curr[0], triplets[i][0]), max(curr[1], triplets[i][1]), max(curr[2], triplets[i][2])]
                if curr[0] > target[0] or curr[1] > target[1] or curr[2] > target[2]:
                    curr = temp
        if curr == target:
            return True
        return False
```

### 🐍 Python 2: NeetCode Python — [`Solution1899_MergeTripletsToFormTargetTriplet_Approach2.py`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach2.py)

```python
class Solution1899_MergeTripletsToFormTargetTriplet_Approach2:
    def mergeTriplets(self, triplets: List[List[int]], target: List[int]) -> bool:
        good = set()

        for t in triplets:
            if t[0] > target[0] or t[1] > target[1] or t[2] > target[2]:
                continue
            for i, v in enumerate(t):
                if v == target[i]:
                    good.add(i)
        return len(good) == 3
```
