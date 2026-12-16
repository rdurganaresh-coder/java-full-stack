[← Back to Dynamic Programming](../../README.md)

# 🧩 #2222 — Number of Ways to Select Buildings (Python)

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` which represents the types of buildings along a street where:

  * `s[i] = '0'` denotes that the `i^th` building is an office and
  * `s[i] = '1'` denotes that the `i^th` building is a restaurant.



As a city official, you would like to **select** 3 buildings for random inspection. However, to ensure variety, **no two consecutive** buildings out of the **selected** buildings can be of the same type.

  * For example, given `s = "0 _**0**_ 1 _**1**_ 0 _**1**_ "`, we cannot select the `1^st`, `3^rd`, and `5^th` buildings as that would form `"0** _11_** "` which is **not** allowed due to having two consecutive buildings of the same type.



Return _the**number of valid ways** to select 3 buildings._

**Example 1:**
    
    
    **Input:** s = "001101"
    **Output:** 6
    **Explanation:** 
    The following sets of indices selected are valid:
    - [0,2,4] from "_**0**_ 0** _1_** 1** _0_** 1" forms "010"
    - [0,3,4] from "_**0**_ 01 _**10**_ 1" forms "010"
    - [1,2,4] from "0 _**01**_ 1 _**0**_ 1" forms "010"
    - [1,3,4] from "0 _**0**_ 1 _**10**_ 1" forms "010"
    - [2,4,5] from "00 _**1**_ 1 _**01**_ " forms "101"
    - [3,4,5] from "001 _**101**_ " forms "101"
    No other selection is valid. Thus, there are 6 total ways.
    

**Example 2:**
    
    
    **Input:** s = "11100"
    **Output:** 0
    **Explanation:** It can be shown that there are no valid selections.
    

**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2222_NumberOfWaysToSelectBuildings_test.py`](../../../../../../test/python/dp/lc_2222_number_of_ways_to_select_buildings/Solution2222_NumberOfWaysToSelectBuildings_test.py)

### 🐍 Python 1: Python || Prefix Sum || Short and simple solution — [`Solution2222_NumberOfWaysToSelectBuildings.py`](./Solution2222_NumberOfWaysToSelectBuildings.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
- Count total occurrences of `'0's` and `'1's` in the string.
- Initialize counters for tracking seen `'0's`, `'1's`, and `valid triplets`.
- Iterate through the string `s` and for each character:
    - If it's `'0'`, count valid `101` sequences using `previous '1's` and `remaining '1's`.
    - If it's `'1'`, count valid `010` sequences using `previous '0's` and `remaining '0's`.
- Update the prefix count of `'0's` or `'1's` accordingly.
- Return the total number of valid triplets.

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-select-buildings/solutions/6452262/)_

```python
class Solution2222_NumberOfWaysToSelectBuildings:
    def numberOfWays(self, s: str) -> int:
        total_0 = s.count("0")
        total_1 = len(s) - total_0

        count_0, count_1 = 0, 0
        ways = 0

        for i in range(len(s)):
            if s[i] == "0":
                ways += count_1 * (total_1 - count_1)
                count_0 += 1
            else:
                ways += count_0 * (total_0 - count_0)
                count_1 += 1
        return ways
```
