[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3447 — Assign Elements to Groups with Constraints (Python)

## 📖 Problem Statement

You are given an integer array `groups`, where `groups[i]` represents the size of the `i^th` group. You are also given an integer array `elements`.

Your task is to assign **one** element to each group based on the following rules:

  * An element at index `j` can be assigned to a group `i` if `groups[i]` is **divisible** by `elements[j]`.
  * If there are multiple elements that can be assigned, assign the element with the **smallest index** `j`.
  * If no element satisfies the condition for a group, assign -1 to that group.



Return an integer array `assigned`, where `assigned[i]` is the index of the element chosen for group `i`, or -1 if no suitable element exists.

**Note** : An element may be assigned to more than one group.

**Example 1:**

**Input:** groups = [8,4,3,2,4], elements = [4,2]

**Output:** [0,0,-1,1,0]

**Explanation:**

  * `elements[0] = 4` is assigned to groups 0, 1, and 4.
  * `elements[1] = 2` is assigned to group 3.
  * Group 2 cannot be assigned any element.



**Example 2:**

**Input:** groups = [2,3,5,7], elements = [5,3,3]

**Output:** [-1,1,0,-1]

**Explanation:**

  * `elements[1] = 3` is assigned to group 1.
  * `elements[0] = 5` is assigned to group 2.
  * Groups 0 and 3 cannot be assigned any element.



**Example 3:**

**Input:** groups = [10,21,30,41], elements = [2,1]

**Output:** [0,1,0,1]

**Explanation:**

`elements[0] = 2` is assigned to the groups with even values, and `elements[1] = 1` is assigned to the groups with odd values.

**Constraints:**

  * `1 <= groups.length <= 10^5`
  * `1 <= elements.length <= 10^5`
  * `1 <= groups[i] <= 10^5`
  * `1 <= elements[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3447_AssignElementsToGroupsWithConstraints_Approach1_test.py`](../../../../../../test/python/arrays/lc_3447_assign_elements_to_groups_with_constraints/Solution3447_AssignElementsToGroupsWithConstraints_Approach1_test.py) · [`Solution3447_AssignElementsToGroupsWithConstraints_Approach2_test.py`](../../../../../../test/python/arrays/lc_3447_assign_elements_to_groups_with_constraints/Solution3447_AssignElementsToGroupsWithConstraints_Approach2_test.py) · [`Solution3447_AssignElementsToGroupsWithConstraints_Approach3_test.py`](../../../../../../test/python/arrays/lc_3447_assign_elements_to_groups_with_constraints/Solution3447_AssignElementsToGroupsWithConstraints_Approach3_test.py)

### 🐍 Python 1: python, beat 100%, O(nlogn) — [`Solution3447_AssignElementsToGroupsWithConstraints_Approach1.py`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(nlogn)$$

<!-- - Space complexity:$$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/solutions/6396012/)_

```python
class Solution3447_AssignElementsToGroupsWithConstraints_Approach1:
    def assignElements(self, groups: List[int], elements: List[int]) -> List[int]:
        # each number => smallest index
        mp = {}
        max_num = max(groups)
        for i, e in enumerate(elements):
            num = e
            # 优化
            if e not in mp:
                while e <= max_num:
                    if e not in mp:
                        mp[e] = i
                    e += num

        res = []
        for e in groups:
            if e not in mp:
                res.append(-1)
            else:
                res.append(mp[e])

        return res
```

### 🐍 Python 2: Python3 || 7 lines,   map    || T/S: 88% / 34% — [`Solution3447_AssignElementsToGroupsWithConstraints_Approach2.py`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/assign-elements-to-groups-with-constraints/submissions/1537402687/](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/submissions/1537402687/)

I could be wrong, but I think that time complexity is *O*(*NM*) and space complexity is *O*(*M*), in which *N* ~ `len(elements)` and *M* ~ `mx`.

_Explanation source: [original post](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/solutions/6399738/)_

```python
class Solution3447_AssignElementsToGroupsWithConstraints_Approach2:
    def assignElements(self, groups: List[int], elements: List[int]) -> List[int]:

        d, mx = defaultdict(lambda: -1), max(groups)+1

        for i, element in enumerate(elements):
            if element in d: continue

            for num in range(element, mx, element):
                if num in d: continue
                d[num] = i

        return list(map(lambda x: d[x], groups))
```

### 🐍 Python 3: Simple and clear solution using Sieve — [`Solution3447_AssignElementsToGroupsWithConstraints_Approach3.py`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach3.py)

#### 📝 Explanation

**Intuition**

- If there is a 1 in the `elements` list, every group not divisible by any prior element will be assigned the index of that 1.
- Elements with a divisor that appears earlier in the `elements` list will not be used.

**Approach**

Since the problem involves eliminating multiples, I considered a sieve-like approach.  I use a dictionary (acting as a sieve) to store the index of each element that divides a number.

First, we iterate through all the elements and populate the sieve. For each element, we store its index for all multiples of that element that are less than or equal to the maximum group size.

We need to optimize a couple of edge cases:

- If an element's value is 1, we can stop populating the sieve and use its index as the default value for all groups instead of -1.
- If a value is already present in the sieve (i.e., it has already been "marked" by a prior element), we skip it because that element doesn't need to do anything further.

After populating the sieve, we simply iterate through the `groups` list and assign the corresponding value from the sieve (which is an index) to the `result` list.  If a group size is not found in the sieve, we use the `defaultIdx`.

**Complexity**

- Time complexity: $$O(m)$$, where n is the number of elements and m is the maximum group size.  While it looks like nested loops, the inner loop's iterations are bounded by `maxSize / e` for each element `e`. In the worst case, where all groups are distinct primes, the complexity would approach $$O(n*m)$$.
- Space complexity: $$O(m)$$, where m is the maximum group size, as this is the maximum size the `sieve` dictionary can reach.

_Explanation source: [original post](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/solutions/6396074/)_

```python
class Solution3447_AssignElementsToGroupsWithConstraints_Approach3:
    def assignElements(self, groups: List[int], elements: List[int]) -> List[int]:
        n = len(groups)
        maxSize = max(groups)

        sieve = {}
        defaultIdx = -1

        for i, e in enumerate(elements):
            if e == 1:
                defaultIdx = i
                break

            if e in sieve:
                continue

            for val in range(e, maxSize + 1, e):
                if val not in sieve:
                    sieve[val] = i

        result = []        
        for i in range(n):
            chosenIdx = sieve.get(groups[i], defaultIdx)
            result.append(chosenIdx)

        return result
```
