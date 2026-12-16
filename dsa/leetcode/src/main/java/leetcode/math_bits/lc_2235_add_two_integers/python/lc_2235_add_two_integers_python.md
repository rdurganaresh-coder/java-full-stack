[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2235 — Add Two Integers (Python)

## 📖 Problem Statement

Given two integers `num1` and `num2`, return _the**sum** of the two integers_. 

**Example 1:**
    
    
    **Input:** num1 = 12, num2 = 5
    **Output:** 17
    **Explanation:** num1 is 12, num2 is 5, and their sum is 12 + 5 = 17, so 17 is returned.
    

**Example 2:**
    
    
    **Input:** num1 = -10, num2 = 4
    **Output:** -6
    **Explanation:** num1 + num2 = -6, so -6 is returned.
    

**Constraints:**

  * `-100 <= num1, num2 <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2235_AddTwoIntegers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2235_add_two_integers/Solution2235_AddTwoIntegers_Approach1_test.py) · [`Solution2235_AddTwoIntegers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2235_add_two_integers/Solution2235_AddTwoIntegers_Approach2_test.py)

### 🐍 Python 1: 6 Python Ways to Add Two Numbers!! — [`Solution2235_AddTwoIntegers_Approach1.py`](./Solution2235_AddTwoIntegers_Approach1.py)

#### 📝 Explanation

Here’s a collection of Python solutions to add two integers — from the classic + to creative ways like sum(), operator.add, and even bitwise addition without using + at all.
Fun to learn, interview-ready, and shows Python’s flexibility!

**Intuition**

When asked to return the sum of two integers, the obvious answer is:

But did you know Python offers several fun and interesting alternatives?
Let’s look at them! 👇

**1. The classic way (best in practice)**

Clean, fast, and exactly what’s needed.
Use this in production code.

**2. Using the built-in sum()**

This adds all numbers in an iterable — here, our list of two numbers.

**3. Using operator.add**

The same as num1 + num2, but as a function — sometimes useful in higher-order functions or functional programming.

**4. Lambda function**

Mostly just for fun, but shows you can define your own inline function.
**5. Using functools.reduce**

Not practical here, but if you had a longer list, reduce can fold it into a single value.

**6. Bitwise addition (without +)**

For interview fun or if you’re challenged not to use + at all:

This simulates addition by summing without carry (^) and then adding the carry (& shifted left).

**Complexity**

- Time complexity:
O(1) — adding two integers takes constant time.

- Space complexity:
O(1) — only basic variables used.

**Summary**

✅ Best in practice: num1 + num2

⚡ Fun to know: sum(), operator.add, lambda, reduce

🤯 Advanced: bitwise addition without + (for interview puzzles)

Hope this helps!
**If you enjoyed, an upvote would be awesome! 🚀**

_Explanation source: [original post](https://leetcode.com/problems/add-two-integers/solutions/7040318/)_

```python
class Solution2235_AddTwoIntegers_Approach1:
    def sum(self, num1: int, num2: int) -> int:
        return num1 + num2
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | One-Liner 📝| Easy to Understand 💡  — [`Solution2235_AddTwoIntegers_Approach2.py`](./Solution2235_AddTwoIntegers_Approach2.py)

#### 📝 Explanation

**Intuition**

This is a straightforward problem - we just need to add two numbers together. Python's built-in addition operator handles this perfectly.

**Approach**

The approach is as simple as it gets:
1. Take the two input integers `num1` and `num2`
2. Use the `+` operator to add them together
3. Return the result

There's really no trick here - it's a direct implementation of basic arithmetic addition.

**Complexity**

- Time complexity: $$O(1)$$ Addition of two integers is a constant time operation, regardless of the values of the numbers.

- Space complexity: $$O(1)$$ We don't use any extra space beyond storing the result, which is constant space.

_Explanation source: [original post](https://leetcode.com/problems/add-two-integers/solutions/7262129/)_

```python
class Solution2235_AddTwoIntegers_Approach2:
    def sum(self, num1, num2):
        return num1+num2
```
