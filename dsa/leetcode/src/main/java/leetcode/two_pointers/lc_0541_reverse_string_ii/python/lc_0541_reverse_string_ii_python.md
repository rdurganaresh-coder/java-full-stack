[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #541 — Reverse String II (Python)

## 📖 Problem Statement

Given a string `s` and an integer `k`, reverse the first `k` characters for every `2k` characters counting from the start of the string.

If there are fewer than `k` characters left, reverse all of them. If there are less than `2k` but greater than or equal to `k` characters, then reverse the first `k` characters and leave the other as original.

**Example 1:**
    
    
    **Input:** s = "abcdefg", k = 2
    **Output:** "bacdfeg"
    

**Example 2:**
    
    
    **Input:** s = "abcd", k = 2
    **Output:** "bacd"
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of only lowercase English letters.
  * `1 <= k <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0541_ReverseStringIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0541_reverse_string_ii/Solution0541_ReverseStringIi_Approach1_test.py) · [`Solution0541_ReverseStringIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0541_reverse_string_ii/Solution0541_ReverseStringIi_Approach2_test.py) · [`Solution0541_ReverseStringIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0541_reverse_string_ii/Solution0541_ReverseStringIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0541_ReverseStringIi_Approach1.py`](./Solution0541_ReverseStringIi_Approach1.py)

```python
class Solution0541_ReverseStringIi_Approach1(object):
    def reverseStr(self, s, k):
        a = list(s)
        for i in xrange(0, len(a), 2*k):
            a[i:i+k] = reversed(a[i:i+k])
        return "".join(a)
```

### 🐍 Python 2: 🚀 Best Solution Optimal | Java | C++ | Python | JavaScript. — [`Solution0541_ReverseStringIi_Approach2.py`](./Solution0541_ReverseStringIi_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

We are given a string `s` and an integer `k`.

The rule is:

- Reverse the **first `k` characters for every `2k` characters**.
- If the remaining characters are **less than `k`**, reverse all of them.
- If the remaining characters are **between `k` and `2k`**, reverse only the first `k`.

Example:

Process:

Result:

---

**⚙️ Approach**

Instead of creating many substrings, we convert the string into a **character array** so we can modify it easily.

Then we process the string in **blocks of size `2k`**.

For every block:

1️⃣ Reverse the first `k` characters.

To handle cases where fewer characters remain, we use:

This prevents index overflow.

---

**Step-by-Step Example**

Initial array:

Iteration 1:

Result:

---

Iteration 2:

Move `2k = 4` steps.

Result:

Final string:

---

**⏱️ Complexity Analysis**

**Time Complexity**

Each character is visited at most once.

---

**Space Complexity**

We convert the string into a character array.

---

**💻 Code**

---

**✅ Key Idea**

Instead of processing every character individually, we move in **blocks of size `2k`** and reverse only the **first `k` characters** of each block.

Using a **character array and two pointers**, we can reverse segments efficiently.

_Explanation source: [original post](https://leetcode.com/problems/reverse-string-ii/solutions/7652063/)_

```python
class Solution0541_ReverseStringIi_Approach2:
    def reverseStr(self, s: str, k: int) -> str:

        arr = list(s)
        step = 2 * k

        for i in range(0, len(arr), step):

            start = i
            end = min(i + k - 1, len(arr) - 1)

            while start < end:
                arr[start], arr[end] = arr[end], arr[start]
                start += 1
                end -= 1

        return "".join(arr)
```

### 🐍 Python 3: Easy Detailed Explanation in Python || 5 lines — [`Solution0541_ReverseStringIi_Approach3.py`](./Solution0541_ReverseStringIi_Approach3.py)

#### 📝 Explanation

**Intuition**

Let's look at an example.

`s = 'abcdefgh' `

`k = 3`
Character and its index:

1. We will need to reverse first `k` characters  (which is 3): `abc -> cba`.
 After this step we have `s = 'cbadefgh'`.

2. Then we reverse `k` (3) characters starting with index `2k` (6). Starting with index 6 we have just `gh -> hg`
3. We stop if the next reverse index is going to be out of range. For our case the next reverse index which is `4k` **is out of range**. (if we had more characters, we would skip next `k` chars and reverse starting with index `4k`) After that we have a final answer assembled: `'cbadefhg'`.

**Algorithm**

A `string` data type is  immutable and an immutable object can't be changed after it is created.

Instead on every iteration we can reassing `s` to a new string that has `k` characters reversed.

So an algorithm:
1. Initialize counter `c` to 0.
This counter multiplied by `k` shows us a **starting point** for every character reversal on every iteration.
2. So if `c*k >= len(s)` we stop iterating because there is nothing left to reverse.
3. We reassing `s` to a new string that has
    1. all its characters prior to `c*k` saved (because all characters before `c*k` are already good and reversed) ;
    2. characters between `c*k` and `c*k+k` reversed. There are `k` charactes between `c*k` and `c*k+k` as in slices we don't include the right border. A nice pythonic way would be to have a `[::-1]` slice as it reversed a string;
    3. all its characters after `c*k+k` saved as well for the next iterations.
    4. Increase counter by 2 to skip next `k` elements

_Explanation source: [original post](https://leetcode.com/problems/reverse-string-ii/solutions/6244296/)_

```python
class Solution0541_ReverseStringIi_Approach3:
    def reverseStr(self, s: str, k: int) -> str:
        c = 0
        while c*k < len(s):
            s = s[:c*k] + s[c*k:c*k+k][::-1] + s[c*k+k:]
            c+=2
        return s
```
