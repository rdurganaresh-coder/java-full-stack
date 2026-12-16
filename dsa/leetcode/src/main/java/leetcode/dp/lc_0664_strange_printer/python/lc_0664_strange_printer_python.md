[← Back to Dynamic Programming](../../README.md)

# 🧩 #664 — Strange Printer (Python)

## 📖 Problem Statement

There is a strange printer with the following two special properties:

  * The printer can only print a sequence of **the same character** each time.
  * At each turn, the printer can print new characters starting from and ending at any place and will cover the original existing characters.



Given a string `s`, return _the minimum number of turns the printer needed to print it_.

**Example 1:**
    
    
    **Input:** s = "aaabbb"
    **Output:** 2
    **Explanation:** Print "aaa" first and then print "bbb".
    

**Example 2:**
    
    
    **Input:** s = "aba"
    **Output:** 2
    **Explanation:** Print "aaa" first and then print "b" from the second place of the string, which will cover the existing character 'a'.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0664_StrangePrinter_Approach1_test.py`](../../../../../../test/python/dp/lc_0664_strange_printer/Solution0664_StrangePrinter_Approach1_test.py) · [`Solution0664_StrangePrinter_Approach2_test.py`](../../../../../../test/python/dp/lc_0664_strange_printer/Solution0664_StrangePrinter_Approach2_test.py) · [`Solution0664_StrangePrinter_Approach3_test.py`](../../../../../../test/python/dp/lc_0664_strange_printer/Solution0664_StrangePrinter_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0664_StrangePrinter_Approach1.py`](./Solution0664_StrangePrinter_Approach1.py)

```python
class Solution0664_StrangePrinter_Approach1:
    def strangePrinter(self, s: str) -> int:
        # Preprocess the string to remove consecutive duplicate characters
        s = "".join(char for char, _ in itertools.groupby(s))

        memo = {}

        def _minimum_turns(start, end) -> int:
            # Base case: empty string requires 0 turns
            if start > end:
                return 0

            # If result is memoized, return it
            if (start, end) in memo:
                return memo[(start, end)]

            # Initialize with worst case: print each character separately
            min_turns = 1 + _minimum_turns(start + 1, end)

            # Try to optimize by finding matching characters
            for k in range(start + 1, end + 1):
                if s[k] == s[start]:
                    # If match found, try splitting the problem
                    turns_with_match = _minimum_turns(
                        start, k - 1
                    ) + _minimum_turns(k + 1, end)
                    min_turns = min(min_turns, turns_with_match)

            # Memoize and return the result
            memo[(start, end)] = min_turns
            return min_turns

        # Start the recursive process
        return _minimum_turns(0, len(s) - 1)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0664_StrangePrinter_Approach2.py`](./Solution0664_StrangePrinter_Approach2.py)

```python
class Solution0664_StrangePrinter_Approach2:
    def strangePrinter(self, s: str) -> int:
        # Preprocess the string to remove consecutive duplicate characters
        s = "".join(char for char, _ in itertools.groupby(s))
        n = len(s)

        # min_turns[i][j] represents the minimum number of turns to print s[i] to s[j]
        min_turns = [[0] * n for _ in range(n)]

        # Initialize base case
        for i in range(n):
            # It takes 1 turn to print a single character
            min_turns[i][i] = 1

        # Fill the dp table
        for length in range(2, n + 1):
            for start in range(n - length + 1):
                end = start + length - 1

                # Initialize with worst case: print each character separately
                min_turns[start][end] = length

                # Try all possible splits and find the minimum
                for split in range(length - 1):
                    total_turns = (
                        min_turns[start][start + split]
                        + min_turns[start + split + 1][end]
                    )

                    # If the characters at the split and end match, we can save one turn
                    if s[start + split] == s[end]:
                        total_turns -= 1

                    min_turns[start][end] = min(
                        min_turns[start][end], total_turns
                    )

        # Return the minimum turns needed to print the entire string
        return min_turns[0][n - 1] if n > 0 else 0
```

### 🐍 Python 3: 【Video】keep memo — [`Solution0664_StrangePrinter_Approach3.py`](./Solution0664_StrangePrinter_Approach3.py)

#### 📝 Explanation

**Intuition**

Using dynamic programming to keep how many times the strange printer should print characters in current range between start and end.

---

**Solution Video**

**Subscribe to my channel from here.**

---

**Approach**

This is based on Python solution. Other might be different a bit.

1. Initialize an empty dictionary `memo` to store the results of subproblems for memoization.

2. Define a recursive function `min_turns_to_print(start, end)` that calculates the minimum number of turns needed to print the substring `s[start:end+1]`.

3. In the `min_turns_to_print` function:
   a. Base case: If `start` is greater than `end`, there are no characters to print, so return 0 turns.
   b. Check if the result for the current subproblem `(start, end)` is already memoized in `memo`. If yes, return the memoized result to avoid redundant computations.
   c. Initialize the minimum number of turns `res` for the current subproblem by assuming that the last character `s[end]` is printed separately. Therefore, `res = min_turns_to_print(start, end - 1) + 1`.

4. Try to improve the minimum turns `res` by considering all possible break points (middle) between `start` and `end - 1`. For each `middle`:
   a. If the character at `s[middle]` is the same as the character at `s[end]`, it means that we can potentially print the substring `s[start:end+1]` in a single operation. In this case, try to combine the turns needed to print `s[start:middle]` and `s[middle+1:end]` separately. Calculate `min_turns_to_print(start, middle) + min_turns_to_print(middle + 1, end - 1)`.
   b. Update `res` to be the minimum of the current `res` and the value calculated in the previous step, i.e., `res = min(res, min_turns_to_print(start, middle) + min_turns_to_print(middle + 1, end - 1))`.

5. Memoize the result `res` for the current subproblem `(start, end)` in the `memo` dictionary, so that we can use it for future computations.

6. Return the minimum number of turns needed to print the entire string `s`, which is the result of calling `min_turns_to_print(0, len(s) - 1)`.

The main idea of this algorithm is to recursively divide the string into smaller subproblems and use memoization to avoid redundant calculations. By considering all possible break points, we can find the optimal way to print the string with the minimum number of turns.

**Complexity**

This is based on Python solution. Other might be different a bit.

- Time complexity: O(n^3)

n is the length of the input string s. The reason for this time complexity is due to the recursive nature of the min_turns_to_print function and the memoization technique used.

In the min_turns_to_print function, we are considering all possible subproblems by iterating through all possible start and end positions of substrings of s. For each substring, we also consider all possible break points (middle) to find the optimal way to print it. This leads to three nested loops, resulting in a cubic time complexity.

- Space complexity: O(n^2)

n is the length of the input string s. The main reason for this space complexity is the memoization dictionary memo. Since we are memoizing the results of all possible subproblems (start and end positions of substrings), the space required for the memo dictionary grows quadratically with the length of the input string. Additionally, the recursion stack also contributes to the space complexity, but it is limited to O(n) in this case.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/strange-printer/solutions/6280432/)_

```python
class Solution0664_StrangePrinter_Approach3:
    def strangePrinter(self, s: str) -> int:
        memo = {}

        def min_turns_to_print(start, end):
            if start > end:
                return 0

            if (start, end) in memo:
                return memo[(start, end)]

            res = min_turns_to_print(start, end - 1) + 1

            for middle in range(start, end):
                if s[middle] == s[end]:
                    res = min(res, min_turns_to_print(start, middle) + min_turns_to_print(middle + 1, end - 1))

            memo[(start, end)] = res
            return res

        return min_turns_to_print(0, len(s) - 1)
```
