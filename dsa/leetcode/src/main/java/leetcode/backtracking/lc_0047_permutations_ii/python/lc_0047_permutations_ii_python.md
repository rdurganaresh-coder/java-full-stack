[← Back to Backtracking](../../README.md)

# 🧩 #47 — Permutations II (Python)

## 📖 Problem Statement

Given a collection of numbers, `nums`, that might contain duplicates, return _all possible unique permutations**in any order**._

**Example 1:**
    
    
    **Input:** nums = [1,1,2]
    **Output:**
    [[1,1,2],
     [1,2,1],
     [2,1,1]]
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
    

**Constraints:**

  * `1 <= nums.length <= 8`
  * `-10 <= nums[i] <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0047_PermutationsIi_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0047_permutations_ii/Solution0047_PermutationsIi_Approach1_test.py) · [`Solution0047_PermutationsIi_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0047_permutations_ii/Solution0047_PermutationsIi_Approach2_test.py) · [`Solution0047_PermutationsIi_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0047_permutations_ii/Solution0047_PermutationsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0047_PermutationsIi_Approach1.py`](./Solution0047_PermutationsIi_Approach1.py)

```python
class Solution0047_PermutationsIi_Approach1:
    def permuteUnique(self, nums: List[int]) -> List[List[int]]:
        results = []

        def backtrack(comb, counter):
            if len(comb) == len(nums):
                # make a deep copy of the resulting permutation,
                # since the permutation would be backtracked later.
                results.append(list(comb))
                return

            for num in counter:
                if counter[num] > 0:
                    # add this number into the current combination
                    comb.append(num)
                    counter[num] -= 1
                    # continue the exploration
                    backtrack(comb, counter)
                    # revert the choice for the next exploration
                    comb.pop()
                    counter[num] += 1

        backtrack([], Counter(nums))

        return results
```

### 🐍 Python 2: Recursion || Easy Solution || C++ || Java || Python — [`Solution0047_PermutationsIi_Approach2.py`](./Solution0047_PermutationsIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The array may contain duplicates, so generating all permutations normally will lead to repeated results. To avoid duplicates, we must ensure that at each `recursion` level we do not choose the same value more than once for the current position.

**Approach**

<!-- Describe your approach to solving the problem. -->

We use **backtracking with an unordered_set at each index**:

1. At recursion level `i`, we try placing each candidate `nums[j]` (where `j ≥ i`) at position `i`.
2. To avoid duplicates, maintain a `seen` set:
   - If `nums[j]` has already been placed at index `i` during this recursion level, skip it.
3. Swap `nums[i]` and `nums[j]`, recurse for `i + 1`, then backtrack.
4. When `i == nums.size()`, we store the current permutation.

This ensures each unique permutation appears exactly once.

**Complexity**

- Time complexity:
  Worst case (all numbers distinct): `O(n * n!)`
  Duplicate handling reduces unnecessary branches but does not change worst-case.

- Space complexity:
  `O(n)` recursion depth (excluding output).

**Please UPVOTE if it Helped!**

_Explanation source: [original post](https://leetcode.com/problems/permutations-ii/solutions/7353142/)_

```python
class Solution0047_PermutationsIi_Approach2:
    def permuteUnique(self, nums):
        res = []

        def backtrack(i):
            if i == len(nums):
                res.append(nums[:])
                return

            seen = set()

            for j in range(i, len(nums)):
                if nums[j] in seen:
                    continue
                seen.add(nums[j])

                nums[i], nums[j] = nums[j], nums[i]
                backtrack(i + 1)
                nums[i], nums[j] = nums[j], nums[i]  # backtrack

        backtrack(0)
        return res
```

### 🐍 Python 3: Backtracking + Sorting | Avoid Duplicate Permutations | Java, C++, Python, Go — [`Solution0047_PermutationsIi_Approach3.py`](./Solution0047_PermutationsIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A permutation is an arrangement of all the elements in every possible order. Since the input array may contain duplicate values, generating all permutations directly will produce duplicate answers.

One way to solve this is to generate every permutation and store them in a Set, which automatically removes duplicates. However, this wastes both time and memory because duplicate permutations are still generated before being discarded.

A better approach is to avoid generating duplicate permutations in the first place.

We first sort the array so that duplicate elements become adjacent. During backtracking, if the current element is the same as the previous one and the previous duplicate has not been used in the current permutation, we skip the current element. This ensures that each unique permutation is generated exactly once.
**Approach**

<!-- Describe your approach to solving the problem. -->
Sort the input array so duplicate elements are adjacent.
Create a boolean array visited to track the elements already used.
Start the backtracking process.
If the current permutation contains all elements, add it to the answer.
For each element:
Skip it if it is already used.
Skip duplicate elements using:
if (i > 0 && nums[i] == nums[i - 1] && !visited[i - 1])
    continue;
Mark it as visited.
Add it to the current permutation.
Recursively generate the remaining permutation.
Backtrack by removing the last element and marking it as unvisited.
**Complexity**

- Time complexity: O(n × n!)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/permutations-ii/solutions/8592171/)_

```python
class Solution0047_PermutationsIi_Approach3:
    def permuteUnique(self, nums: List[int]) -> List[List[int]]:
        nums.sort()

        ans = []
        visited = [False] * len(nums)

        def backtrack(curr):
            if len(curr) == len(nums):
                ans.append(curr[:])
                return

            for i in range(len(nums)):
                if visited[i]:
                    continue

                if i > 0 and nums[i] == nums[i - 1] and not visited[i - 1]:
                    continue

                visited[i] = True
                curr.append(nums[i])

                backtrack(curr)

                curr.pop()
                visited[i] = False

        backtrack([])
        return ans
```
