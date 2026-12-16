[← Back to Binary Search](../../README.md)

# 🧩 #710 — Random Pick with Blacklist (Python)

## 📖 Problem Statement

You are given an integer `n` and an array of **unique** integers `blacklist`. Design an algorithm to pick a random integer in the range `[0, n - 1]` that is **not** in `blacklist`. Any integer that is in the mentioned range and not in `blacklist` should be **equally likely** to be returned.

Optimize your algorithm such that it minimizes the number of calls to the **built-in** random function of your language.

Implement the `Solution` class:

  * `Solution(int n, int[] blacklist)` Initializes the object with the integer `n` and the blacklisted integers `blacklist`.
  * `int pick()` Returns a random integer in the range `[0, n - 1]` and not in `blacklist`.



**Example 1:**
    
    
    **Input**
    ["Solution", "pick", "pick", "pick", "pick", "pick", "pick", "pick"]
    [[7, [2, 3, 5]], [], [], [], [], [], [], []]
    **Output**
    [null, 0, 4, 1, 6, 1, 0, 4]
    
    **Explanation**
    Solution solution = new Solution(7, [2, 3, 5]);
    solution.pick(); // return 0, any integer from [0,1,4,6] should be ok. Note that for every call of pick,
                     // 0, 1, 4, and 6 must be equally likely to be returned (i.e., with probability 1/4).
    solution.pick(); // return 4
    solution.pick(); // return 1
    solution.pick(); // return 6
    solution.pick(); // return 1
    solution.pick(); // return 0
    solution.pick(); // return 4
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `0 <= blacklist.length <= min(10^5, n - 1)`
  * `0 <= blacklist[i] < n`
  * All the values of `blacklist` are **unique**.
  * At most `2 * 10^4` calls will be made to `pick`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0710_RandomPickWithBlacklist_test.py`](../../../../../../test/python/binary_search/lc_0710_random_pick_with_blacklist/Solution0710_RandomPickWithBlacklist_test.py)

### 🐍 Python 1: Random Pick with Blacklist — Hash Mapping & Random Sampling Optimization. — [`Solution0710_RandomPickWithBlacklist.py`](./Solution0710_RandomPickWithBlacklist.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/random-pick-with-blacklist/solutions/7698662/)_

```python
from random import randint

class Solution0710_RandomPickWithBlacklist:

    def __init__(self, N: int, blacklist: List[int]):
        blacklist = set(blacklist)  #to avoid TLE
        self.N = N - len(blacklist) #to be used in pick()
        key = [x for x in blacklist if x < N-len(blacklist)]
        val = [x for x in range(N-len(blacklist), N) if x not in blacklist]
        self.mapping = dict(zip(key, val))

    def pick(self) -> int:
        i = randint(0, self.N-1)
        return self.mapping.get(i, i)
```
