[← Back to Strings](../../README.md)

# 🧩 #2468 — Split Message Based on Limit (Python)

## 📖 Problem Statement

You are given a string, `message`, and a positive integer, `limit`.

You must **split** `message` into one or more **parts** based on `limit`. Each resulting part should have the suffix `"<a/b>"`, where `"b"` is to be **replaced** with the total number of parts and `"a"` is to be **replaced** with the index of the part, starting from `1` and going up to `b`. Additionally, the length of each resulting part (including its suffix) should be **equal** to `limit`, except for the last part whose length can be **at most** `limit`.

The resulting parts should be formed such that when their suffixes are removed and they are all concatenated **in order** , they should be equal to `message`. Also, the result should contain as few parts as possible.

Return _the parts_`message` _would be split into as an array of strings_. If it is impossible to split `message` as required, return _an empty array_.

**Example 1:**
    
    
    **Input:** message = "this is really a very awesome message", limit = 9
    **Output:** ["thi<1/14>","s i<2/14>","s r<3/14>","eal<4/14>","ly <5/14>","a v<6/14>","ery<7/14>"," aw<8/14>","eso<9/14>","me<10/14>"," m<11/14>","es<12/14>","sa<13/14>","ge<14/14>"]
    **Explanation:**
    The first 9 parts take 3 characters each from the beginning of message.
    The next 5 parts take 2 characters each to finish splitting message. 
    In this example, each part, including the last, has length 9. 
    It can be shown it is not possible to split message into less than 14 parts.
    

**Example 2:**
    
    
    **Input:** message = "short message", limit = 15
    **Output:** ["short mess<1/2>","age<2/2>"]
    **Explanation:**
    Under the given constraints, the string can be split into two parts: 
    - The first part comprises of the first 10 characters, and has a length 15.
    - The next part comprises of the last 3 characters, and has a length 8.
    

**Constraints:**

  * `1 <= message.length <= 10^4`
  * `message` consists only of lowercase English letters and `' '`.
  * `1 <= limit <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2468_SplitMessageBasedOnLimit_Approach1_test.py`](../../../../../../test/python/strings/lc_2468_split_message_based_on_limit/Solution2468_SplitMessageBasedOnLimit_Approach1_test.py) · [`Solution2468_SplitMessageBasedOnLimit_Approach2_test.py`](../../../../../../test/python/strings/lc_2468_split_message_based_on_limit/Solution2468_SplitMessageBasedOnLimit_Approach2_test.py)

### 🐍 Python 1: [Python] Easy to understand O(N) solution with clear explanations — [`Solution2468_SplitMessageBasedOnLimit_Approach1.py`](./Solution2468_SplitMessageBasedOnLimit_Approach1.py)

#### 📝 Explanation

**Intuition**

This is a hard problem at first glance.
You need to know total number of parts (which we call N) the message will be broken into to start breaking down the message, but you won't have that number until you have actually split the message. So what can be done?

**Approach**

The key idea here is that you'll only need to know how many digits N is. From the problem description, N can only have between 1 to 4 digits.
In the longest case, if limit is a small number and message is super long (less than 10^4 characters), you'll get fewer than 10,000 parts, which makes N into 4 digits. In the short case, limit will be long and message will be smaller than the limit, meaning you'll get a single digit N.

Since we only need to know how many digits N must have to start, we can test for all possible cases and pick the smallest N that matches our initial guess for count of digits of N.

**Complexity**

- Time complexity:
$$O(n)$$ because you will have at most 4x loops over the message length.

- Space complexity:
Also $$O(n)$$ because you will be storing the results in a new list. If output is excluded from space constraints, space complexity reduces to O(1).

_Explanation source: [original post](https://leetcode.com/problems/split-message-based-on-limit/solutions/6637130/)_

```python
class Solution2468_SplitMessageBasedOnLimit_Approach1:
    def splitMessage(self, message: str, limit: int) -> List[str]:
        # i think key is that the optimal solution is brute force
        # but even if you brute force, you will still be O(N)
        # bc the part lengths is unknown but it can atmost be 4 digits in worse case
        # so you'll loop 4 times at most

        # We will call total number of parts N
        # N is unknown in the beginning and we will try to find it by trying different lengths of N (how many digits in N)
        # at the beginning, we will reserve placeholder characters for N
        # at the end when N is known, we will try to replace the placeholder, 
        # but if the len of characters doesn't match, then we will try increasing len of N by 1 and doing the same thing

        message_len = len(message)
        for len_n in range(1, 5): # N will have between 1-4 digits
            parts = []
            i = 0
            n_placeholder = '?' * len_n
            while i < message_len:
                item_idx = str(len(parts) + 1)  
                suffix = '<'+item_idx+'/'+n_placeholder+'>'

                # what happens if suffix > limit?
                if len(suffix) >= limit:
                    return []

                # for now let's assume suffix < limit
                msg_part = message[i: min(i+ limit-len(suffix), len(message))]
                parts.append(msg_part + suffix)
                i += limit-len(suffix)

            if len(str(len(parts))) == len_n:
                # it means we have found the answer!
                N = str(len(parts))
                for i, part in enumerate(parts):
                    parts[i] = part.replace(n_placeholder, N)
                return parts

        return []
```

### 🐍 Python 2: Piecewise Root-Finding via Single-Step Newton [O(N) Time, O(1) Search Space] — [`Solution2468_SplitMessageBasedOnLimit_Approach2.py`](./Solution2468_SplitMessageBasedOnLimit_Approach2.py)

#### 📝 Explanation

**The Intuition: The Catch-22 of Dynamic Capacities**

At first glance, LeetCode 2468 looks like a simple greedy string-slicing or word-wrap problem. However, it contains a frustrating circular dependency: **You cannot know how much payload space is available in a chunk until you know the length of the suffix** `"<a/b>"`. **But you cannot determine the total number of parts $b$ until you know the exact capacity of the slices.**

Most approaches handle this by sequentially incrementing $b$ using a `while` loop, tracking the cumulative capacity line-by-line. While that works, it obfuscates a beautiful mathematical structure and incurs linear simulation overhead.

If we graph the total available message capacity as a function of $b$, it is **highly non-monotonic**. Every time $b$ crosses a digit boundary ($9 \to 10$, $99 \to 100$), the capacity violently plunges because every single preceding slice suddenly must accommodate an extra digit in its denominator. For example, with a `limit = 9`:

- $b = 9 \implies \text{Total Capacity} = 36$ characters
- $b = 10 \implies \text{Total Capacity} = 29$ characters (Capacity cliff!)

Standard global root-finding methods (like global binary search or standard continuous Newton-Raphson) get tripped up by these discontinuities, either overshooting or getting caught in local minima.

**The Mathematical Lever: Isolated Digit Manifolds**

We can eliminate the capacity cliffs completely by partitioning the search space into distinct **digit intervals** where the total number of parts $b$ has a fixed number of digits ($k$).

Within any single interval (e.g., $10 \le b \le 99$), the denominator length is locked at $k$. The discontinuous step drops vanish, and the capacity function $f_k(b)$ becomes perfectly smooth, monotonic, and **purely linear**.

We can model the discrete summation of numerator digits analytically based on fixed invariants of the decimal number system:

- **1-Digit Interval** ($1 \le b \le 9$): $\sum \text{digits}(i) = b$
- **2-Digit Interval** ($10 \le b \le 99$): $\sum \text{digits}(i) = 9 + (b - 9) \cdot 2 = 2b - 9$
- **3-Digit Interval** ($100 \le b \le 999$): $\sum \text{digits}(i) = 189 + (b - 99) \cdot 3 = 3b - 108$

This allows us to construct an isolated linear objective function for each bucket. Because the function is linear within the interval, its derivative $f'_k(b)$ is a spatial constant. When a derivative is constant, **Newton-Raphson converges to the exact real-valued root in exactly one single step**:

$$b_{\text{root}} = b_0 - \frac{f_k(b_0)}{f'_k(b_0)}$$

We simply evaluate up to 4 intervals sequentially. The first interval that yields a ceiling-adjusted root landing cleanly within its own boundaries is our mathematically guaranteed minimal $b$.

**Clean Architecture: Separation of Constraints and Mutation**

This approach completely decouples constraint resolution (Phase 1) from string slicing (Phase 2). Phase 1 executes in absolute $O(1)$ constant time and memory, guaranteeing a valid state before we ever mutate a string.

**Complexity Analysis**

**Time Complexity**

*** Phase 1 (Search)**: $O(1)$. We check a maximum of 4 intervals using basic scalar arithmetic. No loops scale with the input size.
*** Phase 2 (Slicing)**: $O(N)$, where $N$ is the length of the message. We perform a single deterministic pass across the string array.
* **Total Time Complexity**: $O(N)$ — pushing execution straight to the hardware limit.

**Space Complexity**

* $O(1)$ auxiliary space during calculation. We allocate absolutely nothing on the heap during the root-finding phase because the structural transitions are modeled implicitly via mathematical invariants (`9`, `108`, `1107`). The only allocation is the final return array, resulting in optimal memory efficiency.

_Explanation source: [original post](https://leetcode.com/problems/split-message-based-on-limit/solutions/8287220/)_

```python
class Solution2468_SplitMessageBasedOnLimit_Approach2:
    def splitMessage(self, message: str, limit: int) -> List[str]:
        M = len(message)

        # Define the structural intervals for k-digits
        # Each tuple: (k, interval_min, interval_max, derivative_modifier, constant_offset)
        intervals = [
            (1, 1, 9, 5, 0),
            (2, 10, 99, 7, 9),
            (3, 100, 999, 9, 108),
            (4, 1000, 9999, 11, 1107)
        ]

        target_b = -1

        for k, start, end, deriv_mod, offset in intervals:
            f_prime = limit - deriv_mod

            # If the derivative is zero or negative, expanding b inside this 
            # interval yields zero or negative additional capacity per step.
            if f_prime <= 0:
                continue

            # Evaluate the continuous linear function at the start boundary seed
            f_start = start * f_prime + offset - M

            # Exact single-step Newton update
            real_b = float(start) - (f_start / f_prime)
            candidate_b = int(float(math.ceil(real_b)))

            # Validate that the root lands cleanly within this digit structural frame
            if start <= candidate_b <= end:
                target_b = candidate_b
                break

        if target_b == -1:
            return []

        # ---------------------------------------------------------
        # Deterministic Slicing Step
        # ---------------------------------------------------------
        result = []
        cursor = 0
        for a in range(1, target_b + 1):
            suffix = f"<{a}/{target_b}>"
            payload_space = limit - len(suffix)

            chunk = message[cursor : cursor + payload_space]
            result.append(f"{chunk}{suffix}")
            cursor += payload_space

        return result
```
