[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2948 — Make Lexicographically Smallest Array by Swapping Elements (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of **positive** integers `nums` and a **positive** integer `limit`.

In one operation, you can choose any two indices `i` and `j` and swap `nums[i]` and `nums[j]` **if** `|nums[i] - nums[j]| <= limit`.

Return _the**lexicographically smallest array** that can be obtained by performing the operation any number of times_.

An array `a` is lexicographically smaller than an array `b` if in the first position where `a` and `b` differ, array `a` has an element that is less than the corresponding element in `b`. For example, the array `[2,10,3]` is lexicographically smaller than the array `[10,2,3]` because they differ at index `0` and `2 < 10`.

**Example 1:**
    
    
    **Input:** nums = [1,5,3,9,8], limit = 2
    **Output:** [1,3,5,8,9]
    **Explanation:** Apply the operation 2 times:
    - Swap nums[1] with nums[2]. The array becomes [1,3,5,9,8]
    - Swap nums[3] with nums[4]. The array becomes [1,3,5,8,9]
    We cannot obtain a lexicographically smaller array by applying any more operations.
    Note that it may be possible to get the same result by doing different operations.
    

**Example 2:**
    
    
    **Input:** nums = [1,7,6,18,2,1], limit = 3
    **Output:** [1,6,7,18,1,2]
    **Explanation:** Apply the operation 3 times:
    - Swap nums[1] with nums[2]. The array becomes [1,6,7,18,2,1]
    - Swap nums[0] with nums[4]. The array becomes [2,6,7,18,1,1]
    - Swap nums[0] with nums[5]. The array becomes [1,6,7,18,1,2]
    We cannot obtain a lexicographically smaller array by applying any more operations.
    

**Example 3:**
    
    
    **Input:** nums = [1,7,28,19,10], limit = 3
    **Output:** [1,7,28,19,10]
    **Explanation:** [1,7,28,19,10] is the lexicographically smallest array we can obtain because we cannot apply the operation on any two indices.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= limit <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach1_test.py`](../../../../../../test/python/arrays/lc_2948_make_lexicographically_smallest_array_by_swapping_elements/Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach1_test.py) · [`Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach2_test.py`](../../../../../../test/python/arrays/lc_2948_make_lexicographically_smallest_array_by_swapping_elements/Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach2_test.py) · [`Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3_test.py`](../../../../../../test/python/arrays/lc_2948_make_lexicographically_smallest_array_by_swapping_elements/Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach1.py`](./Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach1.py)

```python
class Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach1:
    def lexicographicallySmallestArray(self, nums, limit):
        nums_sorted = sorted(nums)

        curr_group = 0
        num_to_group = {}
        num_to_group[nums_sorted[0]] = curr_group

        group_to_list = {}
        group_to_list[curr_group] = deque([nums_sorted[0]])

        for i in range(1, len(nums)):
            if abs(nums_sorted[i] - nums_sorted[i - 1]) > limit:
                # new group
                curr_group += 1

            # assign current element to group
            num_to_group[nums_sorted[i]] = curr_group

            # add element to sorted group deque
            if curr_group not in group_to_list:
                group_to_list[curr_group] = deque()
            group_to_list[curr_group].append(nums_sorted[i])

        # iterate through input and overwrite each element with the next element in its corresponding group
        for i in range(len(nums)):
            num = nums[i]
            group = num_to_group[num]
            nums[i] = group_to_list[group].popleft()

        return nums
```

### 🐍 Python 2: Transitive Grouping + Sorting | Hash Table | Greedy — [`Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach2.py`](./Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach2.py)

#### 📝 Explanation

**Intuition**

Since we can perform the operation $any~number~of~times$, the swap condition becomes $transitive$.

- We do not need two elements to be directly $swappable$.
- As long as we can connect them through a chain of valid swaps, we can rearrange them among the same positions.

{:align=center}

Essentially, the elements can belong to the same $connected~group$ through a chain of valid swaps.

---
**Grouping**

First, we sort the input $array$ so we can group values based on the $difference$ between $consecutive$ elements.

- Whenever the $difference \le limit$, they belong to the same group by $transitivity$.

- Otherwise, the gap breaks the chain, so no sequence of valid swaps can connect the two groups.

{:align=center}

After forming each group, we store the group ID of every value in a $hash~table$, so we can directly find which $group$ each original element belongs to during reassembly.

---

**Reassembly**

We traverse the original $array$, and look up in the $hash~table$ to find each value's group.

- Since all values within a group can be rearranged freely, we take the $smallest~available~value$ from that group and place it at the current position.

{:align=center}

When  the traversal is completed, the final result is the $lexicographically~smallest$ arrangement of the original $array$.

---
**Alternatively**

- We can sort the $elements$ together with their $original~indices$, then identify each transitive group directly from the sorted order.
- Then, we $sort~each~group$ with its original indices and assign the group's sorted values to those indices in order.

**Time Complexity:** $O(n\log n)$
**Space Complexity:** $O(n)$

---

_Explanation source: [original post](https://leetcode.com/problems/make-lexicographically-smallest-array-by-swapping-elements/solutions/8488175/)_

```python
class Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach2:

    def lexicographicallySmallestArray(self, A: list[int], limit: int) -> list[int]:

        groups = []

        gmap = {}


        for val in sorted(A):

            if not groups or val - groups[-1][-1] > limit:

                groups.append([])

            groups[-1].append(val)

            gmap[val] = len(groups) - 1


        itr = [iter(g) for g in groups]


        for i in range(len(A)):

            A[i] = next(itr[gmap[A[i]]])


        return A
```

### 🐍 Python 3: [C++, Java, Python] Step by Step Thinking with Images | Subsequence Sort — [`Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3.py`](./Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3.py)

#### 📝 Explanation

**Intuition**

Consider a special case where we don't need to bother about $limit$.
What if $limit = \infty$? Or to be more precise, $limit \ge max(nums)-min(nums)$.
Then we can swap any two elements without worrying about $limit$ and lexicographically smallest array will be just the **sorted** $nums$.

Hence, our aim would be to make the array *as sorted as possible* to achieve lexicographically smallest one.

Now, take an example

According to the question, it is clear that we can swap $(1, 2)$ and $(2, 3)$. But, can we also swap $(1, 3)$, even if their difference is greater than $limit = 1$?

(Grey ones are swapping)

There is a way to swap $(1, 3)$ without disturbing $2$ as shown.

Another example,

How to swap $(1, 4)$ given that we can swap $(1, 2)$, $(2, 3)$, $(3, 4)$? Try it on your own.

$(1, 4)$ are swapped without disturbing order of others.

Another example,

Swap $(1,5)$

Why are we able to swap two numbers, even if their difference exceeds $limit$?
Because, there exists one or more numbers between them such that **their adjacent differences stays within $limit$**.

These numbers acts as middle-men. They can help in swapping two numbers with difference outside $limit$, without changing their own order.

If we are able to achieve swapping of farthest numbers, we can easily achieve for closer ones using same method. Therefore, we can completely sort some numbers, even if their maximum and minimum's difference is outside $limit$, given that their adjacent differences stays within $limit$.

What if their is no middle-man between two numbers?

Then we can't swap $5th$ and $6th$ number in above image. We can achieve sorting of first $5$ numbers separately and last $2$ numbers separately. They act like $2$ disjoint sets of numbers. Each set is being sorted in isolation to other sets.

**Approach**

- Make an array of pairs storing index along with value in $nums$.
  $nums_2[i] = (nums[i], i)$

- Sort this new array based on $nums[i]$.

- Starting with first element, try to take as many numbers as possible, which maintains the condition where adjacent differences stays within $limit$.
  $nums_2[i+1]-nums_2[i] \le limit$.

- Suppose these numbers had indices $[i_1, i_2, ..., i_k]$ in original array $nums$ (these indices are stored along with numbers in $nums_2$).

- Among this set $s$ of $k$ numbers, lexicographically smallest can be achieved by sorting them. Any other number cannot be a part of this set because they are either less than $min(s) - limit$ or greater than $max(s) + limit$ (we took as many numbers as possible in one set).
- This set of $k$ numbers should be sorted in isolation to other sets/numbers.

- Since, any other number outside this set can't be swapped with any number inside the set, we remain in the indices $[i_1, i_2, ..., i_k]$ only. Meaning these $k$ numbers will be rearranged in sorted order but they will acquire the indices $[i_1, i_2, ..., i_k]$ only.

**Complexity**

- Time complexity: $O(n \log n)$
- Space complexity: $O(n)$

_Explanation source: [original post](https://leetcode.com/problems/make-lexicographically-smallest-array-by-swapping-elements/solutions/4330422/)_

```python
class Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3:
    def lexicographicallySmallestArray(self, nums: List[int], limit: int) -> List[int]:
        n = len(nums)
        nums2, indices, result = sorted([(nums[i], i) for i in range(n)]), [], [0] * n
        for i in range(n):
            if i == 0 or nums2[i][0] - nums2[i - 1][0] > limit:
                indices.append([])
            indices[-1].append(nums2[i][1])
        for index in indices: # index is one set of sortable numbers
            sortedIndex = sorted(index)
            for j in range(len(index)):
                result[sortedIndex[j]] = nums[index[j]]
        return result
```
