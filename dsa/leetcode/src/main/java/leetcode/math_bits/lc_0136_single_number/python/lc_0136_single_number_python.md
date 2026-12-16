[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #136 — Single Number (Python)

## 📖 Problem Statement

Given a **non-empty** array of integers `nums`, every element appears _twice_ except for one. Find that single one.

You must implement a solution with a linear runtime complexity and use only constant extra space.

**Example 1:**

**Input:** nums = [2,2,1]

**Output:** 1

**Example 2:**

**Input:** nums = [4,1,2,1,2]

**Output:** 4

**Example 3:**

**Input:** nums = [1]

**Output:** 1

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `-3 * 10^4 <= nums[i] <= 3 * 10^4`
  * Each element in the array appears twice except for one element which appears only once.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0136_SingleNumber_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0136_single_number/Solution0136_SingleNumber_Approach1_test.py) · [`Solution0136_SingleNumber_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0136_single_number/Solution0136_SingleNumber_Approach2_test.py)

### 🐍 Python 1: 【Video】XOR solution — [`Solution0136_SingleNumber_Approach1.py`](./Solution0136_SingleNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Solution Video**

**[⭐️ Single Number video is available from here](https://youtu.be/nMC78grcvGw)**

Thank you for your support!

---

**Approach**

This problem is simple, so there are many possible solutions. However, we must solve it in O(n) time and O(1) space. Given these constraints, we cannot use data structures such as arrays, hashmaps, or sets. Without these data structures, it's impossible to keep track of multiple numbers that appear twice. In fact, I believe this is a problem that can be solved if you know the trick, but is very difficult if you don’t. The key to the solution is using XOR. Below, I will explain the four properties of XOR one by one.

**What is XOR?**

XOR (eXclusive OR) is a binary operation that compares two bits and outputs a result based on the following rules:

- Same bits: `0 ^ 0 = 0`, `1 ^ 1 = 0`
- Different bits: `0 ^ 1 = 1`, `1 ^ 0 = 1`

---

**Four Essential XOR Properties**

**1. Same Numbers XOR to Zero**

**Property: `a ^ a = 0`**

When you XOR any number with itself, the result is always zero.

**Example:**

This happens because identical numbers have the same bits at every position, so XOR returns all zeros.

---

**2. XOR with Zero Returns the Original Number**

**Property: `a ^ 0 = a`**

XORing any number with zero returns the original number unchanged.

**Example:**

Since zero has all bits set to 0, XORing with 0 doesn't change any bits in the original number.

Zero acts as the "identity element" for XOR operations.

---

**3. Commutative Property (Order Doesn't Matter)**

**Property: `a ^ b = b ^ a`**

XOR is commutative, meaning the order of operands doesn't affect the result.

**Example:**

Both expressions equal 6.

---

**4. Associative Property (Grouping Doesn't Matter)**

**Property: `(a ^ b) ^ c = a ^ (b ^ c)`**

XOR is also associative, meaning how you group the operations doesn't change the result.

**Example:**

Both expressions equal 4.

**Chain of operations example:**

All groupings yield the same result.

---

**Practical Application: Single Number Problem**

Let's apply these properties to solve a real problem.

**Why Does XOR Work?**

The mathematical explanation using XOR properties:

**Key Points:**
- Numbers appearing twice cancel out (become 0) due to XOR properties
- The single number remains because `number ^ 0 = number`
- Commutative and associative properties allow flexible calculation order

---

**Summary**

The four essential XOR properties:

1. **Same numbers XOR to zero**: `a ^ a = 0`
2. **XOR with zero returns original**: `a ^ 0 = a`
3. **Commutative**: `a ^ b = b ^ a`
4. **Associative**: `(a ^ b) ^ c = a ^ (b ^ c)`

Understanding these properties enables the implementation of highly efficient algorithms. XOR is particularly powerful when you need to minimize memory usage or require high-speed bit-level operations.

The Single Number problem perfectly demonstrates how these properties can be leveraged to create elegant solutions. By comparing it with traditional HashMap approaches, we can truly appreciate the power of XOR.

In competitive programming and technical interviews, mastering XOR properties is key to finding more efficient and elegant solutions. These fundamental concepts will serve as building blocks for tackling more complex bit manipulation problems.

**Conclusion**

XOR is more than just a bitwise operator—it's a gateway to efficient algorithm design. The four properties discussed in this article form the foundation for understanding advanced bit manipulation techniques. Whether you're solving coding challenges, optimizing system performance, or implementing cryptographic algorithms, XOR properties will prove invaluable in your programming toolkit.

Start practicing with the Single Number problem, and gradually explore more complex applications. The elegance and efficiency of XOR-based solutions will become second nature with consistent practice.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**More 3 solutions**

The O(n) time and O(1) space constraint is specific to LeetCode. In real interviews, it's a good idea to be prepared with multiple solutions. **I quickly solved the problem using approaches based on math, sorting, and a hashmap. Check out the video above for a walkthrough!**

Thank you for reading my post.

---

⭐️ Other Bit Manipulation question video

**[⭐️ 67. Add Binary video is available from here](https://youtu.be/OtZSR_Ab-tQ)**

_Explanation source: [original post](https://leetcode.com/problems/single-number/solutions/6928847/)_

```python
class Solution0136_SingleNumber_Approach1:
    def singleNumber(self, nums: List[int]) -> int:
        res = 0

        for n in nums:
            res ^= n

        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0136_SingleNumber_Approach2.py`](./Solution0136_SingleNumber_Approach2.py)

```python
class Solution0136_SingleNumber_Approach2:
    def singleNumber(self, nums: List[int]) -> int:
        res = 0
        for n in nums:
            res = n ^ res
        return res
```
