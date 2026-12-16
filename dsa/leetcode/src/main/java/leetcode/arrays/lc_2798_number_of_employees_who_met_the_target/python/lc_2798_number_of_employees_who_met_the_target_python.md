[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2798 — Number of Employees Who Met the Target (Python)

## 📖 Problem Statement

There are `n` employees in a company, numbered from `0` to `n - 1`. Each employee `i` has worked for `hours[i]` hours in the company.

The company requires each employee to work for **at least** `target` hours.

You are given a **0-indexed** array of non-negative integers `hours` of length `n` and a non-negative integer `target`.

Return _the integer denoting the number of employees who worked at least_ `target` _hours_.

**Example 1:**
    
    
    **Input:** hours = [0,1,2,3,4], target = 2
    **Output:** 3
    **Explanation:** The company wants each employee to work for at least 2 hours.
    - Employee 0 worked for 0 hours and didn't meet the target.
    - Employee 1 worked for 1 hours and didn't meet the target.
    - Employee 2 worked for 2 hours and met the target.
    - Employee 3 worked for 3 hours and met the target.
    - Employee 4 worked for 4 hours and met the target.
    There are 3 employees who met the target.
    

**Example 2:**
    
    
    **Input:** hours = [5,1,4,2,2], target = 6
    **Output:** 0
    **Explanation:** The company wants each employee to work for at least 6 hours.
    There are 0 employees who met the target.
    

**Constraints:**

  * `1 <= n == hours.length <= 50`
  * `0 <= hours[i], target <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2798_NumberOfEmployeesWhoMetTheTarget_test.py`](../../../../../../test/python/arrays/lc_2798_number_of_employees_who_met_the_target/Solution2798_NumberOfEmployeesWhoMetTheTarget_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2798_NumberOfEmployeesWhoMetTheTarget.py`](./Solution2798_NumberOfEmployeesWhoMetTheTarget.py)

#### 📝 Explanation

**Intuition**

My first thought was that this is a simple counting problem. I need to go through each employee's hours and count how many of them have worked at least the target number of hours.

**Approach**

The solution is straightforward:
1. Initialize a counter `count` to 0 to track employees who met the target
2. Iterate through each value in the `hours` list
3. For each employee's hours `i`, check if they worked at least `target` hours
   - If `target <= i` (equivalently, `i >= target`), they met the requirement
   - Increment the counter
4. After checking all employees, return the total count

**Complexity**

- Time complexity: $$O(n)$$ We iterate through the entire `hours` list once, where `n` is the number of employees. Each comparison operation is constant time.

- Space complexity: $$O(1)$$ We only use a single variable `count` to store the result. No additional data structures are needed regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/number-of-employees-who-met-the-target/solutions/7277686/)_

```python
class Solution2798_NumberOfEmployeesWhoMetTheTarget(object):
    def numberOfEmployeesWhoMetTarget(self, hours, target):
        count = 0
        for i in hours:
            if target <= i:
                count  += 1
        return count
```
