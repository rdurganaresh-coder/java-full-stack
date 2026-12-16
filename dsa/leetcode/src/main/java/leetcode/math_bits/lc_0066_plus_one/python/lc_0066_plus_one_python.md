[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #66 — Plus One (Python)

## 📖 Problem Statement

You are given a **large integer** represented as an integer array `digits`, where each `digits[i]` is the `i^th` digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading `0`'s.

Increment the large integer by one and return _the resulting array of digits_.

**Example 1:**

**Input:** digits = [1,2,3]

**Output:** [1,2,4]

**Explanation:**

The array represents the integer 123. Incrementing by one gives 123 + 1 = 124. The last digit is less than 9, so only it changes.

**Example 2:**

**Input:** digits = [4,3,2,1]

**Output:** [4,3,2,2]

**Explanation:**

The array represents the integer 4321. Incrementing by one gives 4321 + 1 = 4322. The leading digits are untouched.

**Example 3:**

**Input:** digits = [9,9,9,9]

**Output:** [1,0,0,0,0]

**Explanation:**

The array represents the integer 9999. Incrementing by one gives 9999 + 1 = 10000. Every 9 becomes 0 and carries one to the left, and the final carry adds a new leading 1, so the result is one digit longer.

**Example 4:**

**Input:** digits = [9]

**Output:** [1,0]

**Explanation:**

**​​​​​​​** The array represents the integer 9. Incrementing by one gives 9 + 1 = 10. This is the smallest case where the result is longer than the input.

**Constraints:**

  * `1 <= digits.length <= 100`
  * `0 <= digits[i] <= 9`
  * `digits` does not contain any leading `0`'s.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0066_PlusOne_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0066_plus_one/Solution0066_PlusOne_Approach1_test.py) · [`Solution0066_PlusOne_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0066_plus_one/Solution0066_PlusOne_Approach2_test.py) · [`Solution0066_PlusOne_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0066_plus_one/Solution0066_PlusOne_Approach3_test.py)

### 🐍 Python 1: 【Video】Iterate through the array from the end — [`Solution0066_PlusOne_Approach1.py`](./Solution0066_PlusOne_Approach1.py)

#### 📝 Explanation

**Intuition**

Iterate through the array from the end

---

**Solution Video Link**

**[⭐️ 66. Plus One video is available from here](https://youtu.be/9Ea9RH7Dm-g)**

**I have +450 videos including System Design. Chekc it out!!**

Thank you for your support!

---

**Approach**

Let's think about this.

The description says "Increment the large integer by one and return the resulting array of digits", so we should add `1` to the last index then return the array.

But what if we have

If we add `1` to the last index, the number at the last index will be `0` then we have `carry`. Again if we add the carry to the index `0`, the number at index `0` will be `0`, then we will get `another carry`.

Finally, add `1` and `1` will be the first index and return the array.

---

⭐️ Points

When we add `1` then the number is not `10`, just add `1` to the last index and return the array.

If `10`, add `0` to the current index, add `0` to the current index then continue to loop until `we find a number except 10` or `reach index 0`.

If we reach index `0`, then add `1` to the first index and other all numbers should be `0`, **because we have `10` in each digit and have `carry` for the next digit.**

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**⭐️ Subscribe URL**

---

**[⭐️ 67. Add Binary video is available from here](https://youtu.be/OtZSR_Ab-tQ)**

_Explanation source: [original post](https://leetcode.com/problems/plus-one/solutions/5564037/)_

```python
class Solution0066_PlusOne_Approach1:
    def plusOne(self, digits: List[int]) -> List[int]:

        for i in range(len(digits) - 1, -1, -1):

            if digits[i] + 1 != 10:
                digits[i] += 1
                return digits

            digits[i] = 0

            if i == 0:
                return [1] + digits
```

### 🐍 Python 2:  💌 Carry Propagation [ Python + C++ ] | +1 for the New Year  — [`Solution0066_PlusOne_Approach2.py`](./Solution0066_PlusOne_Approach2.py)

#### 📝 Explanation

**A New Year Story for a Number**

Imagine a large number standing at the edge of a year.
Each digit is a memory.
Each position is a chapter, written from left to right, most significant to least.

The clock strikes midnight.

We are asked to do just one thing:

>**Move this number into the new year by adding one.**

That’s it.

**The Moment of Change**

When a year ends, most days pass quietly.

If the last digit is not a 9, the transition is smooth.

* 2025 becomes 2026
* `[2, 0, 2, 5]` becomes `[2, 0, 2, 6]`
![New Project 122 \[8E2C334\].png](https://assets.leetcode.com/users/images/21d9d9b5-2516-4844-be7b-438280f819e8_1767228004.228142.png)

But sometimes, the year ends on a 9.
That’s when change travels backward.

* `[2, 0, 1, 9]` becomes `[2, 0, 2, 0]`
* The last digit resets.
* A carry moves left, asking the previous digit to grow.

And sometimes… everything is a 9.

* `[1, 9, 9, 9]`

Every digit has given all it can.
So the number doesn’t just change.
It **becomes something bigger**.

`[2, 0, 0, 0]`

A new digit is born.
A new chapter begins.

**The Logic**

>Gut Intuition

We process the digits from the **rightmost position**, since addition starts at the least significant digit.

* Traverse the array from right to left.
* Add the carry (initially `1`) to the current digit.
* Update the digit using modulo `10`.
* Compute the new carry using integer division.
* After processing all digits, if a carry remains, prepend `1` to the array.

This directly simulates base-10 addition.

**Final Code**

**Python One Liner**

**Complexity Analysis**

* **Time Complexity:** O(n), where n is the number of digits.
* **Space Complexity:** O(1) extra space (ignoring the output array).

**Closing Note**

A New year doesn’t ask for perfection.
It simply gives us another day to try.

Some days move forward easily.
Some days need small resets.
Some days teach us patience more than progress.

This problem is a quiet reminder that even the smallest step counts.

As this year begins, may we keep learning steadily, stay curious and be kind to ourselves while improving a little each day.

> Wishing everyone a calm, healthy and thoughtful New Year.
***Happy New Year and happy LeetCoding! 🤍***

<a href="">

</a>

_Explanation source: [original post](https://leetcode.com/problems/plus-one/solutions/7454161/)_

```python
class Solution0066_PlusOne_Approach2:
    def plusOne(self, digits: List[int]) -> List[int]:
        carry = 1
        for i in range(len(digits) - 1, -1, -1):
            s = digits[i] + carry
            digits[i] = s % 10
            carry = s // 10
        if carry:
            digits = [1] + digits
        return digits
```

### 🐍 Python 3: NeetCode Python — [`Solution0066_PlusOne_Approach3.py`](./Solution0066_PlusOne_Approach3.py)

```python
class Solution0066_PlusOne_Approach3:
    def plusOne(self, digits: List[int]) -> List[int]:
        one = 1
        i = 0
        digits = digits[::-1]

        while one:
            if i < len(digits):
                if digits[i] == 9:
                    digits[i] = 0
                else:
                    digits[i] += 1
                    one = 0
            else:
                digits.append(one)
                one = 0
            i += 1
        return digits[::-1]
```
