[← Back to Binary Search](../../README.md)

# 🧩 #2358 — Maximum Number of Groups Entering a Competition (Python)

## 📖 Problem Statement

You are given a positive integer array `grades` which represents the grades of students in a university. You would like to enter **all** these students into a competition in **ordered** non-empty groups, such that the ordering meets the following conditions:

  * The sum of the grades of students in the `i^th` group is **less than** the sum of the grades of students in the `(i + 1)^th` group, for all groups (except the last).
  * The total number of students in the `i^th` group is **less than** the total number of students in the `(i + 1)^th` group, for all groups (except the last).



Return _the**maximum** number of groups that can be formed_.

**Example 1:**
    
    
    **Input:** grades = [10,6,12,7,3,5]
    **Output:** 3
    **Explanation:** The following is a possible way to form 3 groups of students:
    - 1^st group has the students with grades = [12]. Sum of grades: 12. Student count: 1
    - 2^nd group has the students with grades = [6,7]. Sum of grades: 6 + 7 = 13. Student count: 2
    - 3^rd group has the students with grades = [10,3,5]. Sum of grades: 10 + 3 + 5 = 18. Student count: 3
    It can be shown that it is not possible to form more than 3 groups.
    

**Example 2:**
    
    
    **Input:** grades = [8,8]
    **Output:** 1
    **Explanation:** We can only form 1 group, since forming 2 groups would lead to an equal number of students in both groups.
    

**Constraints:**

  * `1 <= grades.length <= 10^5`
  * `1 <= grades[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2358_maximum_number_of_groups_entering_a_competition/Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach1_test.py) · [`Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2358_maximum_number_of_groups_entering_a_competition/Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2_test.py)

### 🐍 Python 1:  GREEDY ||20 ms Beats 26.98% || with INDIAN tAdka || [cpp/java/py] --code — [`Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach1.py`](./Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are asked to divide students' grades into groups such that:

- Each new group must have more students than the previous group.

- The sum of grades in each new group must be greater than the previous group’s sum.

The main trick is:
If we try to maximize the number of groups, we should always start with smallest possible group sizes first.

- First group = 1 student

- Second group = 2 students

- Third group = 3 students
… and so on.

This ensures both conditions are satisfied (because group size is increasing, and since grades are sorted, the sum also naturally increases).

So the maximum number of groups possible is the largest k such that

i.e., the maximum k where triangular number ≤ n.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the grades (to make sure sums condition is easy to satisfy).

2. Start grouping with smallest size = 1.

3. Keep increasing group size until we cannot form a full group with remaining students.

4. Return the count of groups formed.

This works because:

- By increasing group size step by step, condition size[i] > size[i-1] is automatically satisfied.

- Since grades are sorted, sum[i] > sum[i-1] also holds.

**Complexity**

- Time complexity:$$O(nlog n + n)$$
<!-- Add your time complexity here, e.g.  -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g.-->

**Indian Tadka : )**

Socho tumhare paas bachche hain jinhe tum groups me baatna chahte ho. Pehle group me sirf 1 bacha daal diya. Dusre group me 2, teesre me 3… aur aise hi aage. Jaise-jaise group bada hota jaayega, naturally unka sum bhi zyada hota rahega kyunki tumne grades sorted kar diye hain. Matlab tumhe bas ye dekhna hai ki kitna aage tak 1 + 2 + 3 + … k students me baat sakte ho bina extra bachche bache hue. Jaha students khatam, wahi tumhara answer hai 🚀.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-groups-entering-a-competition/solutions/7121133/)_

```python
class Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach1:
    def maximumGroups(self, grades: List[int]) -> int:
        n = len(grades)
        grades.sort()

        groups, size, used = 0, 1, 0
        while used + size <= n:
            used += size
            groups += 1
            size += 1
        return groups
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2.py`](./Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2.py)

```python
class Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2:
    def maximumGroups(self, grades: list[int]) -> int:
        grades.sort()
        groups, prev, curr, cnt = 0, 0, 0, 0
        for grade in grades:
            curr += grade
            cnt += 1
            if cnt > groups and curr > prev:
                groups += 1
                prev = curr
                curr = 0
                cnt = 0
        return groups
```
