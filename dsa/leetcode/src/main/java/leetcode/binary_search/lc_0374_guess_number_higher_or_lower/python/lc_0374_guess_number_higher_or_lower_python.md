[← Back to Binary Search](../../README.md)

# 🧩 #374 — Guess Number Higher or Lower (Python)

## 📖 Problem Statement

We are playing the Guess Game. The game is as follows:

I pick a number from `1` to `n`. You have to guess which number I picked (the number I picked stays the same throughout the game).

Every time you guess wrong, I will tell you whether the number I picked is higher or lower than your guess.

You call a pre-defined API `int guess(int num)`, which returns three possible results:

  * `-1`: Your guess is higher than the number I picked (i.e. `num > pick`).
  * `1`: Your guess is lower than the number I picked (i.e. `num < pick`).
  * `0`: your guess is equal to the number I picked (i.e. `num == pick`).



Return _the number that I picked_.

**Example 1:**
    
    
    **Input:** n = 10, pick = 6
    **Output:** 6
    

**Example 2:**
    
    
    **Input:** n = 1, pick = 1
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** n = 2, pick = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`
  * `1 <= pick <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0374_GuessNumberHigherOrLower_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0374_guess_number_higher_or_lower/Solution0374_GuessNumberHigherOrLower_Approach1_test.py) · [`Solution0374_GuessNumberHigherOrLower_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0374_guess_number_higher_or_lower/Solution0374_GuessNumberHigherOrLower_Approach2_test.py) · [`Solution0374_GuessNumberHigherOrLower_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0374_guess_number_higher_or_lower/Solution0374_GuessNumberHigherOrLower_Approach3_test.py)

### 🐍 Python 1: ✅Easy C++  | Java / Script | Python3 | Beats 100% ms | 95% mb🔥✅✅ — [`Solution0374_GuessNumberHigherOrLower_Approach1.py`](./Solution0374_GuessNumberHigherOrLower_Approach1.py)

#### 📝 Explanation

**Intuition**

I decided to use binary search with the given guess() function.
The guess() function tells us whether the picked number is higher or lower than our current middle number:
0 means we found the number.
1 means the picked number is higher, so search the right half.
-1 means the picked number is lower, so search the left half.

**Approach**

Set left = 1 and right = n.
Calculate the middle number.
Call guess(mid) and store the result.
If the result is 0, return mid.
Else if the result is 1, move left to mid + 1.
Else if the result is -1, move right to mid - 1.
Continue until the number is found.
**Complexity**

- Time complexity:
 \(O(log n)\)
- Space complexity:
\(O(1)\)

_Explanation source: [original post](https://leetcode.com/problems/guess-number-higher-or-lower/solutions/8484850/)_

```python
# The guess API is already defined for you.
# @param num, your guess
# @return -1 if num is higher than the picked number
#          1 if num is lower than the picked number
#          otherwise return 0
# def guess(num: int) -> int:

class Solution0374_GuessNumberHigherOrLower_Approach1:
    def guessNumber(self, n: int) -> int:
        left = 1
        right = n

        while left <= right:
            mid = left + (right - left) // 2
            result = guess(mid)

            if result == 0:
                return mid
            elif result == 1:
                left = mid + 1
            else:
                right = mid - 1

        return -1
```

### 🐍 Python 2: Python 3   ||   7 lines,  binary search, w/ explanation and example   ||   T/S: 99%  / 99% — [`Solution0374_GuessNumberHigherOrLower_Approach2.py`](./Solution0374_GuessNumberHigherOrLower_Approach2.py)

#### 📝 Explanation

The problem is a binary search, in which " m < target" is equivalent to guess(m) == 1 and " m > target" is equivalent to guess(m) == -1.

[https://leetcode.com/problems/guess-number-higher-or-lower/submissions/595048857/](https://leetcode.com/problems/guess-number-higher-or-lower/submissions/595048857/)

I could be wrong, but I think that time complexity is *O*(log*N*) and space complexity is *O*(1), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/guess-number-higher-or-lower/solutions/2819126/)_

```python
class Solution0374_GuessNumberHigherOrLower_Approach2:
    def guessNumber(self, n: int) -> int:

        l, r= 1, n                          #     Ex: n = 20  pick = 8
                                            #
        while r >= l:                       #       l     r     m   guess(m)  
                                            #      –––   –––   –––    ––––
            m = (l + r)//2                  #       1     20    10     -1
            query =  guess(m)		        #       1     10     5     -1
                                            #       6     10     8      0
            if query ==  1: l = m+1         #                    |       
            elif query == -1: r = m         #                  answer

            else: return m
```

### 🐍 Python 3: NeetCode Python — [`Solution0374_GuessNumberHigherOrLower_Approach3.py`](./Solution0374_GuessNumberHigherOrLower_Approach3.py)

```python
class Solution0374_GuessNumberHigherOrLower_Approach3:
    def guessNumber(self, n: int) -> int:
        # return a num btw 1,..,n
        
        low = 1
        high = n
        
        while True:
            mid = low + (high - low) // 2
            myGuess = guess(mid)
            if myGuess == 1:
                low = mid + 1
            elif myGuess == -1:
                high = mid - 1
            else:
                return mid
```
