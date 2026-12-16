[← Back to Backtracking](../../README.md)

# 🧩 #842 — Split Array into Fibonacci Sequence (Python)

## 📖 Problem Statement

You are given a string of digits `num`, such as `"123456579"`. We can split it into a Fibonacci-like sequence `[123, 456, 579]`.

Formally, a **Fibonacci-like** sequence is a list `f` of non-negative integers such that:

  * `0 <= f[i] < 2^31`, (that is, each integer fits in a **32-bit** signed integer type),
  * `f.length >= 3`, and
  * `f[i] + f[i + 1] == f[i + 2]` for all `0 <= i < f.length - 2`.



Note that when splitting the string into pieces, each piece must not have extra leading zeroes, except if the piece is the number `0` itself.

Return any Fibonacci-like sequence split from `num`, or return `[]` if it cannot be done.

**Example 1:**
    
    
    **Input:** num = "1101111"
    **Output:** [11,0,11,11]
    **Explanation:** The output [110, 1, 111] would also be accepted.
    

**Example 2:**
    
    
    **Input:** num = "112358130"
    **Output:** []
    **Explanation:** The task is impossible.
    

**Example 3:**
    
    
    **Input:** num = "0123"
    **Output:** []
    **Explanation:** Leading zeroes are not allowed, so "01", "2", "3" is not valid.
    

**Constraints:**

  * `1 <= num.length <= 200`
  * `num` contains only digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0842_SplitArrayIntoFibonacciSequence_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0842_split_array_into_fibonacci_sequence/Solution0842_SplitArrayIntoFibonacciSequence_Approach1_test.py) · [`Solution0842_SplitArrayIntoFibonacciSequence_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0842_split_array_into_fibonacci_sequence/Solution0842_SplitArrayIntoFibonacciSequence_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0842_SplitArrayIntoFibonacciSequence_Approach1.py`](./Solution0842_SplitArrayIntoFibonacciSequence_Approach1.py)

```python
class Solution0842_SplitArrayIntoFibonacciSequence_Approach1(object):
    def splitIntoFibonacci(self, S):
        for i in xrange(min(10, len(S))):
            x = S[:i+1]
            if x != '0' and x.startswith('0'): break
            a = int(x)
            for j in xrange(i+1, min(i+10, len(S))):
                y = S[i+1: j+1]
                if y != '0' and y.startswith('0'): break
                b = int(y)
                fib = [a, b]
                k = j + 1
                while k < len(S):
                    nxt = fib[-1] + fib[-2]
                    nxtS = str(nxt)
                    if nxt <= 2**31 - 1 and S[k:].startswith(nxtS):
                        k += len(nxtS)
                        fib.append(nxt)
                    else:
                        break
                else:
                    if len(fib) >= 3:
                        return fib
        return []
```

### 🐍 Python 2: Solution is similar to LeetCode 306. Additive Number — [`Solution0842_SplitArrayIntoFibonacciSequence_Approach2.py`](./Solution0842_SplitArrayIntoFibonacciSequence_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

[Link to 306. Additive Number solution](https://leetcode.com/problems/additive-number/solutions/6968299/quadratic-solution-with-constant-memory-h0x0t/)

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n^2)$$

- Space complexity: $$O(1)$$

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/split-array-into-fibonacci-sequence/solutions/6968493/)_

```python
class Solution0842_SplitArrayIntoFibonacciSequence_Approach2:
    def splitIntoFibonacci(self, num: str) -> List[int]:
        def invalid(x):#check if x has leading zeroes and is invalied or overflows (x > 2^31)
            return x[0] == '0' and len(x) > 1 or int(x) >= (1 << 31)


        def check(a0, a1, num):
            i = 0
            ret = [int(a0), int(a1)]

            while i < len(num):
                a0 = int(a0)
                a1 = int(a1)

                res = str(a0 + a1)
                j = 0

                while i < len(num) and j < len(res) and res[j] == num[i]:
                    j, i = j+1, i+1
                if j < len(res) or invalid(res):
                    return []

                a0, a1 = a1, res

                ret.append(int(res))

            return ret




        n = len(num)

        for j in range(1, n-1):
            for i in range(0, j):
                a0 = num[:i+1]
                a1 = num[i+1:j+1]

                if invalid(a0) or invalid(a1):
                    continue

                ret = check(a0,a1,num[j+1:])
                if ret:
                    return ret

        return []
```
