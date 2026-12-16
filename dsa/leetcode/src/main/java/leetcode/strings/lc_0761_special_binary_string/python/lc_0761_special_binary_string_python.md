[← Back to Strings](../../README.md)

# 🧩 #761 — Special Binary String (Python)

## 📖 Problem Statement

**Special binary strings** are binary strings with the following two properties:

  * The number of `0`'s is equal to the number of `1`'s.
  * Every prefix of the binary string has at least as many `1`'s as `0`'s.



You are given a **special binary** string `s`.

A move consists of choosing two consecutive, non-empty, special substrings of `s`, and swapping them. Two strings are consecutive if the last character of the first string is exactly one index before the first character of the second string.

Return _the lexicographically largest resulting string possible after applying the mentioned operations on the string_.

**Example 1:**
    
    
    **Input:** s = "11011000"
    **Output:** "11100100"
    **Explanation:** The strings "10" [occuring at s[1]] and "1100" [at s[3]] are swapped.
    This is the lexicographically largest string possible after some number of swaps.
    

**Example 2:**
    
    
    **Input:** s = "10"
    **Output:** "10"
    

**Constraints:**

  * `1 <= s.length <= 50`
  * `s[i]` is either `'0'` or `'1'`.
  * `s` is a special binary string.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0761_SpecialBinaryString_Approach1_test.py`](../../../../../../test/python/strings/lc_0761_special_binary_string/Solution0761_SpecialBinaryString_Approach1_test.py) · [`Solution0761_SpecialBinaryString_Approach2_test.py`](../../../../../../test/python/strings/lc_0761_special_binary_string/Solution0761_SpecialBinaryString_Approach2_test.py) · [`Solution0761_SpecialBinaryString_Approach3_test.py`](../../../../../../test/python/strings/lc_0761_special_binary_string/Solution0761_SpecialBinaryString_Approach3_test.py)

### 🐍 Python 1: Recursive Divide & Conquer | Sort Balanced Chunks | O(n²logn) | Java, C++, Python — [`Solution0761_SpecialBinaryString_Approach1.py`](./Solution0761_SpecialBinaryString_Approach1.py)

#### 📝 Explanation

**Intuition**

A special binary string has equal 1s and 0s with the property that any prefix has more or equal 1s than 0s. The key insight: we can recursively find "special" substrings (balanced chunks), make each chunk largest recursively, then sort these chunks in descending order to get the overall largest arrangement.

**Approach**

**The Strategy**

**Step 1: Find balanced special substrings**
- Use a counter: increment for '1', decrement for '0'
- When counter hits 0, we've found a complete balanced chunk
- This chunk can be treated independently

**Step 2: Recursively process each chunk**
- Extract the inner content (remove outer '1' and '0')
- Recursively make the inner part largest
- Wrap result back with '1' and '0'

**Step 3: Sort chunks in descending order**
- Larger lexicographic chunks should come first
- Join all sorted chunks to form the result

**Step 4: Base case**
- Empty or single-level strings return as-is

**Visual Representation**

**Example Walkthrough**

**How the Algorithm Actually Works**

**Why Sorting Works**

**Recursive Structure**

**Complexity**

- Time complexity: $$O(n^2 \log n)$$
  - Finding chunks: O(n) per level
  - Sorting chunks: O(k log k) where k ≤ n
  - Recursion depth: O(n) in worst case
  - String operations (substring, join): O(n)
  - Overall: O(n² log n) worst case

- Space complexity: $$O(n^2)$$
  - Recursion stack depth: O(n)
  - Storing substrings at each level: O(n)
  - Total across all recursive calls: O(n²)

**Step-by-Step Execution**

_Explanation source: [original post](https://leetcode.com/problems/special-binary-string/solutions/7593016/)_

```python
class Solution0761_SpecialBinaryString_Approach1:
    def makeLargestSpecial(self, s: str) -> str:
        count = 0
        i = 0
        res = []

        for j in range(len(s)):
            # Track balance: +1 for '1', -1 for '0'
            count += 1 if s[j] == '1' else -1

            # Found a balanced chunk when count returns to 0
            if count == 0:
                # Recursively maximize inner part, wrap with 1...0
                res.append('1' + self.makeLargestSpecial(s[i + 1:j]) + '0')
                i = j + 1  # Move to next potential chunk

        # Sort chunks in descending order for largest arrangement
        res.sort(reverse=True)
        return ''.join(res)
```

### 🐍 Python 2: Beats 100% | Recursive Greedy Strategy for Largest Special String — [`Solution0761_SpecialBinaryString_Approach2.py`](./Solution0761_SpecialBinaryString_Approach2.py)

```python
class Solution0761_SpecialBinaryString_Approach2:
    def makeLargestSpecial(self, s: str) -> str:
        if s == '':
            return ''
        ans = []
        cnt = 0
        i = j = 0
        while i < len(s):
            cnt += 1 if s[i] == '1' else -1
            if cnt == 0:
                ans.append('1' + self.makeLargestSpecial(s[j + 1 : i]) + '0')
                j = i + 1
            i += 1
        ans.sort(reverse=True)
        return ''.join(ans)
```

### 🐍 Python 3: [Beats 100%🔥] | Hard -> Easy Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0761_SpecialBinaryString_Approach3.py`](./Solution0761_SpecialBinaryString_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

The problem defines a **Special Binary String** with two properties: the number of `1`s equals the number of `0`s, and every prefix has at least as many `1`s as `0`s. This is mathematically identical to **Valid Parentheses**, where `1` is `(` and `0` is `)`.

To make the string "lexicographically largest," we need to move larger special components to the front. Since special strings can be nested (a special string wrapped in `1` and `0`), we must solve the problem recursively: find the immediate special children, sort them in descending order, and join them back together.

---

**🚀 Approach**

1. **Identify Components:** Iterate through the string using a `sum` counter (`+1` for '1', `-1` for '0'). Whenever `sum == 0`, we have found a standalone "special" component.
2. **Recursive Step:** Each component is guaranteed to start with `1` and end with `0`.
* Strip the outer `1` and `0`.
* Recursively call `solve()` on the inner content to ensure nested components are also sorted.
* Re-wrap the result: `"1" + solve(inner) + "0"`.

3. **Greedy Reordering:** Store all these processed components in a list.
4. **Sort and Join:** Sort the list in **reverse order** (descending) to put lexicographically larger strings first. Concatenate them to form the final result.

**⚙️ Dry Run Analogy**

Think of the string as a collection of nested gift boxes.

* First, you identify all the boxes at the current level.
* For each box, you open it, rearrange the smaller boxes inside to be in the "best" order, and close it again.
* Finally, you line up all the big boxes from "best" to "worst."

---

**📈 Complexity**

* **Time complexity:**  — In the worst case (deeply nested), we perform  work at each level of recursion, and there can be  levels. Sorting also contributes to the complexity.
* **Space complexity:**  — To store the substrings and the recursion stack.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/special-binary-string/solutions/7593751/)_

```python
class Solution0761_SpecialBinaryString_Approach3:
    def makeLargestSpecial(self, s: str) -> str:
        count = i = 0
        res = []
        for j, char in enumerate(s):
            count += 1 if char == '1' else -1
            if count == 0:
                res.append("1" + self.makeLargestSpecial(s[i + 1:j]) + "0")
                i = j + 1

        res.sort(reverse=True)
        return "".join(res)
```
