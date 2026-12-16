[← Back to Trees & Tries](../../README.md)

# 🧩 #386 — Lexicographical Numbers (Python)

## 📖 Problem Statement

Given an integer `n`, return all the numbers in the range `[1, n]` sorted in lexicographical order.

You must write an algorithm that runs in `O(n)` time and uses `O(1)` extra space. 

**Example 1:**
    
    
    **Input:** n = 13
    **Output:** [1,10,11,12,13,2,3,4,5,6,7,8,9]
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** [1,2]
    

**Constraints:**

  * `1 <= n <= 5 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0386_LexicographicalNumbers_Approach1_test.py`](../../../../../../test/python/trees/lc_0386_lexicographical_numbers/Solution0386_LexicographicalNumbers_Approach1_test.py) · [`Solution0386_LexicographicalNumbers_Approach2_test.py`](../../../../../../test/python/trees/lc_0386_lexicographical_numbers/Solution0386_LexicographicalNumbers_Approach2_test.py) · [`Solution0386_LexicographicalNumbers_Approach3_test.py`](../../../../../../test/python/trees/lc_0386_lexicographical_numbers/Solution0386_LexicographicalNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0386_LexicographicalNumbers_Approach1.py`](./Solution0386_LexicographicalNumbers_Approach1.py)

```python
class Solution0386_LexicographicalNumbers_Approach1:
    def lexicalOrder(self, n: int) -> List[int]:
        lexicographical_numbers = []
        # Start generating numbers from 1 to 9
        for start in range(1, 10):
            self._generate_lexical_numbers(start, n, lexicographical_numbers)
        return lexicographical_numbers

    def _generate_lexical_numbers(
        self, current_number: int, limit: int, result: List[int]
    ):
        # If the current number exceeds the limit, stop recursion
        if current_number > limit:
            return
        # Add the current number to the result
        result.append(current_number)

        # Try to append digits from 0 to 9 to the current number
        for next_digit in range(10):
            next_number = current_number * 10 + next_digit
            # If the next number is within the limit, continue recursion
            if next_number <= limit:
                self._generate_lexical_numbers(next_number, limit, result)
            else:
                break  # No need to continue if next_number exceeds limit
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0386_LexicographicalNumbers_Approach2.py`](./Solution0386_LexicographicalNumbers_Approach2.py)

```python
class Solution0386_LexicographicalNumbers_Approach2:
    def lexicalOrder(self, n: int) -> List[int]:
        lexicographical_numbers = []
        current_number = 1

        # Generate numbers from 1 to n
        for _ in range(n):
            lexicographical_numbers.append(current_number)

            # If multiplying the current number by 10 is within the limit, do it
            if current_number * 10 <= n:
                current_number *= 10
            else:
                # Adjust the current number by moving up one digit
                while current_number % 10 == 9 or current_number >= n:
                    current_number //= 10  # Remove the last digit
                current_number += 1  # Increment the number

        return lexicographical_numbers
```

### 🐍 Python 3: From Brute to DFS then to Iterative || Recursion Tree Diagram || Easiest Explanation You will find — [`Solution0386_LexicographicalNumbers_Approach3.py`](./Solution0386_LexicographicalNumbers_Approach3.py)

#### 📝 Explanation

> This is an Updated Post of my previous similar post [old_post_click_here](https://leetcode.com/problems/lexicographical-numbers/solutions/5814141/diagrams-ek-recursion-esa-bhi-chalo-smjhe-dfs-recursion-tree-iterative)
**Youtube Explanation**

> PS: Recursion Question like this are better understood with video

**Intuition & Approach - [Lecture Notes]**

> Before You move ahead I includes beginners concept in Notes, so move to section you want to learn

Here we tried to generate all possible number in sequence, to actually know the `precendence order` of all  the number in a certain range,

How did we get to know precedence order of each digit in a number,
i.e.
`1010` < `102` in lexico. order but how ??
Ans : when we check lexicographical order we always compare digit index wise index in given numbers, e.g.
`ind = 1` : 1 == 1
`ind = 2` : 0 == 0
`ind = 3` : 1 < 2
... we dont need to compare for index 4 as we get a higher digit at `index 3`

Here Some More Examples to get it through the concept 😀,

> Brute Ideation Begins

> From Above 1e4 i.e. 10,000 can support O(n*n) but given is 5 * 1e4 i.e. 50,000 so we need atleast O(nlogn) solution to make things work

> Let's Optimize it !!

How is the space complexity in DFS in O(1) ?

> Note : There is another iterative approach which is more likely you can able to solve on the basis of the logic you learned in recursion

> Iterative Dry Run

**Solution Explanation (Iterative Lexicographical Order)**

**Approach**

1. Initialize `cur = 1`.
2. Repeat **n** times:
   - Append `cur` to the result list.
   - **If** `cur * 10 <= n`, go “deeper”:

   - **Else**:
     1. If `cur >= n`, backtrack one digit:

     2. Increment to the next number:

     3. Strip any trailing zeroes:

**Dry Run for n = 20**

| Iter | cur before | Action                                                                                   | cur after |
|:----:|:----------:|:-----------------------------------------------------------------------------------------|:---------:|
| 0    | 1          | Append 1; `1*10 <= 20` ⇒ `cur = 10`                                                      | 10        |
| 1    | 10         | Append 10; `10*10 > 20`; `10 < 20`; `cur = 10+1 = 11`                                     | 11        |
| 2    | 11         | Append 11; `11*10 > 20`; `cur = 11+1 = 12`                                               | 12        |
| 3    | 12         | Append 12; `cur = 12+1 = 13`                                                             | 13        |
| 4    | 13         | Append 13; `cur = 13+1 = 14`                                                             | 14        |
| 5    | 14         | Append 14; `cur = 14+1 = 15`                                                             | 15        |
| 6    | 15         | Append 15; `cur = 15+1 = 16`                                                             | 16        |
| 7    | 16         | Append 16; `cur = 16+1 = 17`                                                             | 17        |
| 8    | 17         | Append 17; `cur = 17+1 = 18`                                                             | 18        |
| 9    | 18         | Append 18; `cur = 18+1 = 19`                                                             | 19        |
| 10   | 19         | Append 19; `cur = 19+1 = 20`                                                             | 20        |
| 11   | 20         | Append 20; `20*10 > 20`; backtrack ⇒ `cur = 20/10 = 2`; `cur = 2+1 = 3`                   | 3         |
| 12   | 3          | Append 3; `cur = 3+1 = 4`                                                                | 4         |
| 13   | 4          | Append 4; `cur = 4+1 = 5`                                                                | 5         |
| 14   | 5          | Append 5; `cur = 5+1 = 6`                                                                | 6         |
| 15   | 6          | Append 6; `cur = 6+1 = 7`                                                                | 7         |
| 16   | 7          | Append 7; `cur = 7+1 = 8`                                                                | 8         |
| 17   | 8          | Append 8; `cur = 8+1 = 9`                                                                | 9         |
| 18   | 9          | Append 9; `cur = 9+1 = 10`; strip zero ⇒ `cur = 10/10 = 1`                                | 1         |
| 19   | 1          | (loop ends; all n numbers visited)                                                      | —         |

**Final Result:**
`[1,10,11,12,13,14,15,16,17,18,19,2,3,4,5,6,7,8,9,20]`

**Complexity [ for best solution code - 2, 3]**

- Time complexity: `O(n)`
- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/lexicographical-numbers/solutions/6821576/)_

```python
class Solution0386_LexicographicalNumbers_Approach3:
    def lexicalOrder(self, n: int) -> list[int]:
        self.ans = []

        def solve(i):
            # base conditon - where recursion gets over
            if i > n:
                return

            cur = i  # 1 
            self.ans.append(cur)
            for i in range(10):
                tmp = str(cur) + str(i)  # 1 0 
                solve(int(tmp))

                # int tmp = cur*10 +  i;
                # solve(tmp,n);

        for i in range(1, 10):
            solve(i)

        return self.ans
```
