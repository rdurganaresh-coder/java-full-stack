[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2769 — Find the Maximum Achievable Number (Python)

## 📖 Problem Statement

Given two integers, `num` and `t`. A **number**`x`**** is**achievable** if it can become equal to `num` after applying the following operation **at most** `t` times:

  * Increase or decrease `x` by `1`, and _simultaneously_ increase or decrease `num` by `1`.



Return the **maximum** possible value of `x`.

**Example 1:**

**Input:** num = 4, t = 1

**Output:** 6

**Explanation:**

Apply the following operation once to make the maximum achievable number equal to `num`:

  * Decrease the maximum achievable number by 1, and increase `num` by 1.



**Example 2:**

**Input:** num = 3, t = 2

**Output:** 7

**Explanation:**

Apply the following operation twice to make the maximum achievable number equal to `num`:

  * Decrease the maximum achievable number by 1, and increase `num` by 1.



**Constraints:**

  * `1 <= num, t <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2769_FindTheMaximumAchievableNumber_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2769_find_the_maximum_achievable_number/Solution2769_FindTheMaximumAchievableNumber_Approach1_test.py) · [`Solution2769_FindTheMaximumAchievableNumber_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2769_find_the_maximum_achievable_number/Solution2769_FindTheMaximumAchievableNumber_Approach2_test.py)

### 🐍 Python 1: Clean & Efficient ✨ | 100% Beats 💯 | Easy to Understand 🧠 | Beginner-Friendly 👶 — [`Solution2769_FindTheMaximumAchievableNumber_Approach1.py`](./Solution2769_FindTheMaximumAchievableNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the maximum value we can achieve for x through a series of operations. We can perform t operations where each operation allows us to either increment x by 1 or decrement num by 1. To maximize x, we should increment x as much as possible while also decrementing num to make future increments more effective.

**Approach**

We'll use an optimal bidirectional strategy:
1. **Operation analysis**: Each of the t operations can either increase x or decrease num
2. **Maximization strategy**: To maximize final x, we should:
   - Use all t operations to increment x directly (gaining t)
   - Use all t operations to decrement num (effectively gaining another t when we add num to x)
3. **Mathematical insight**: The optimal result is num + 2t
4. **Direct calculation**: Since we can split operations optimally, the maximum achievable x is num + 2t

This approach recognizes that we can effectively "double" our operations by using them strategically on both x and num.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only a single arithmetic calculation regardless of input values.

- Space complexity: $$O(1)$$
  We use only constant space for the calculation.

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-achievable-number/solutions/7204370/)_

```python
class Solution2769_FindTheMaximumAchievableNumber_Approach1:
    def theMaximumAchievableX(self, num, t):
        return num + 2 * t
```

### 🐍 Python 2: Simple Solution for Beginners from a Beginner | Easy — [`Solution2769_FindTheMaximumAchievableNumber_Approach2.py`](./Solution2769_FindTheMaximumAchievableNumber_Approach2.py)

#### 📝 Explanation

**Intuition**

At first glance, it may look little confusing but its not.
Let me break down the question and what we have to do:
We have two integer and one variable: **num** , **t** and **x** respectively.
Then, we have 2 operations **increment(+)** and **decrement(-)**.
Now, what we have to do is that:
-Take <code>num</code>
-Perform any operation **(+ or -)** on <code>num</code> to get the highest value of <code>num</code>, and we all know, to get the highest value of <code>num</code> we have to perform **incremention(+)**.
i.e., we only have to **+** value to <code>num</code>.
-Now, the value by which we are going to **increment(+)** <code>num</code> is <code>t</code>; thus, we'll get <code>num</code>'s highest possible value.
-Then, the variable <code>x</code>, question also states that, we also have to perform the operations on <code>x</code> to get highest possible value using the same operations **(+ or -)** and <code>t</code>.
-But before doing that, we have to assign the value of <code>num</code> to <code>x</code>, then, we'll add <code>t</code> to get the <code>x</code>'s maximum achievable value.
If you got this, the rest is easy!
**Note:- We can perform either + or - operations but, only one time.**

**Approach**

* Step 1: Add <code>t</code> to num <code>num</code>
i.e. <code>num + t</code>
* Step 2: Assign <code>num</code> to <code>x</code>
i.e. <code>x = (num + t)</code>
* Now, add <code>t</code> to <code>x</code>
i.e.

Then, we'll return the <code>x</code>.

**Complexity**

- Time complexity:
$$O(1)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-achievable-number/solutions/6954785/)_

```python
class Solution2769_FindTheMaximumAchievableNumber_Approach2:
    def theMaximumAchievableX(self, num: int, t: int) -> int:
        x = num + t * 2
        return x
```
