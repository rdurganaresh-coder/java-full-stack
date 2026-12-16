[← Back to Binary Search](../../README.md)

# 🧩 #69 — Sqrt(x) (Python)

## 📖 Problem Statement

Given a non-negative integer `x`, return _the square root of_`x` _rounded down to the nearest integer_. The returned integer should be **non-negative** as well.

You **must not use** any built-in exponent function or operator.

  * For example, do not use `pow(x, 0.5)` in c++ or `x ** 0.5` in python.



**Example 1:**
    
    
    **Input:** x = 4
    **Output:** 2
    **Explanation:** The square root of 4 is 2, so we return 2.
    

**Example 2:**
    
    
    **Input:** x = 8
    **Output:** 2
    **Explanation:** The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.
    

**Constraints:**

  * `0 <= x <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0069_SqrtX_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0069_sqrt_x/Solution0069_SqrtX_Approach1_test.py) · [`Solution0069_SqrtX_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0069_sqrt_x/Solution0069_SqrtX_Approach2_test.py) · [`Solution0069_SqrtX_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0069_sqrt_x/Solution0069_SqrtX_Approach3_test.py)

### 🐍 Python 1: 【Video】binary search & bit manipulation solution — [`Solution0069_SqrtX_Approach1.py`](./Solution0069_SqrtX_Approach1.py)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 69. Sqrt(X) video is available from here](https://youtu.be/NNRbTYhgBjA)**

**You can understand my solution with visualization and I have more +450 including System Design videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

Brute force solution

---

**Solution1: Understanding the Core of the Problem**

The original problem can be stated as:

“Compute the square root of a non-negative integer x, and return only the integer part (rounded down).”

Examples:

We can reframe this problem as:

This new formulation is crucial—it sets the stage for a **binary search** solution.

---

**Why Not Just Use a Linear Search?**

**The Search Space is Finite**

We know the square root of x must lie between 0 and x.
In fact, for x >= 2, we can safely limit our search to the range 1 to x // 2, because (x // 2)^2 will already exceed x.

So we have a finite, well-bounded range to search.

**The Key Insight: Monotonicity**

Here’s the most important observation:

---

⭐️ Points

As m increases, m^2 also increases(monotonicity).
If m^2 < x, we need to try a larger m.
If m^2 > x, we try a smaller m.

---

This behavior is monotonic, meaning we can eliminate half of the search space at each step—perfect for binary search.

**Complexity**

- Time complexity: $$O(log x)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Solution2**

Look at this.

When I looked at the binary representation, I thought maybe I could solve it by checking only the right half of the bits, so I tried it out just out of curiosity.

Let's think about `8`.

Since this is a square root problem, we want to find the bit position corresponding to half the number of bits — because we’ll be squaring values. The method is simple: count the number of bits from the right up to the leftmost 1 bit.

Next, since the total number of bits might be odd, we start from the (bit length + 1) // 2 position just to be safe. From there, we gradually set each bit to 1, starting from the higher bits down to the lower ones. Each time we set a bit, we square the result — if the square exceeds x, we reset that bit back to 0 and move to the next lower bit. We repeat this process until all relevant bits have been tested.

Since this algorithm checks from the higher bits down, the moment the squared result becomes less than or equal to x, we know we've found the correct answer. This is similar to what we did in Solution 1 — remember how we returned the value when the square was less than or equal to x.

**How it works**

We create `res` with `0`.

Change to 1

We reset 1 to 0

But how can we reset 1 to 0? We use one of **xor properties**.

When both bits are 1 at the same position, the result becomes 0 — this means the XOR operator (^) acts as a toggle. It flips the bit: 1 becomes 0, and 0 becomes 1.

Next

We keep 1 at index 1. Next

We reset 1 at index 0 to 0.

We found the target number.

---

Thank you for reading my post.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

_Explanation source: [original post](https://leetcode.com/problems/sqrtx/solutions/7059130/)_

```python
class Solution0069_SqrtX_Approach1(object):
    def mySqrt(self, x):
        if x < 2:
            return x

        i = 2
        while i * i <= x:
            i += 1

        return i - 1
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0069_SqrtX_Approach2.py`](./Solution0069_SqrtX_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the integer square root of a number (rounded down). Instead of using the built-in sqrt function, we can use binary search on the range [0, x] to find the largest integer whose square is less than or equal to x. This treats the problem as searching for the answer in a sorted answer space.

**Approach**

We'll use a binary search on potential answers strategy:
1. **Search space**: Consider all integers from 0 to x as potential square roots
2. **Middle calculation**: Compute mid and check if mid² equals, exceeds, or is less than x
3. **Exact match**: If mid² == x, we found the exact square root
4. **Too large**: If mid² > x, search smaller values (right = mid - 1)
5. **Candidate found**: If mid² < x, save mid as potential answer and search larger values
6. **Long long**: Use long long to prevent overflow when computing mid²

This approach finds the floor of the square root through binary search.

**Complexity**

- Time complexity: $$O(\log x)$$
  Binary search over the range [0, x] takes logarithmic time.

- Space complexity: $$O(1)$$
  We use only constant extra space for variables.

_Explanation source: [original post](https://leetcode.com/problems/sqrtx/solutions/7540970/)_

```python
class Solution0069_SqrtX_Approach2:
    def mySqrt(self, x: int) -> int:
        low = 0
        high = x
        ans = -1

        while low <= high:
            mid = (low + high) // 2
            midsq = mid * mid

            if midsq == x:
                return mid
            elif midsq > x:
                high = mid - 1
            else:
                ans = mid
                low = mid + 1

        return ans
```

### 🐍 Python 3: NeetCode Python — [`Solution0069_SqrtX_Approach3.py`](./Solution0069_SqrtX_Approach3.py)

```python
class Solution0069_SqrtX_Approach3:
    def mySqrt(self, x: int) -> int:
        l, r = 0, x
        while l <= r:
            mid = (l + r) // 2
            if mid * mid == x:
                return mid
            if mid * mid < x:
                l = mid + 1
            else:
                r = mid - 1
        return r
```
