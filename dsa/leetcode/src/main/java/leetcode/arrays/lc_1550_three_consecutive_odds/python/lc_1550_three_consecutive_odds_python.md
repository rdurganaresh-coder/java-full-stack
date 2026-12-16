[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1550 — Three Consecutive Odds (Python)

## 📖 Problem Statement

Given an integer array `arr`, return `true` if there are three consecutive odd numbers in the array. Otherwise, return `false`. 

**Example 1:**
    
    
    **Input:** arr = [2,6,4,1]
    **Output:** false
    **Explanation:** There are no three consecutive odds.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,34,3,4,5,7,23,12]
    **Output:** true
    **Explanation:** [5,7,23] are three consecutive odds.
    

**Constraints:**

  * `1 <= arr.length <= 1000`
  * `1 <= arr[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1550_ThreeConsecutiveOdds_Approach1_test.py`](../../../../../../test/python/arrays/lc_1550_three_consecutive_odds/Solution1550_ThreeConsecutiveOdds_Approach1_test.py) · [`Solution1550_ThreeConsecutiveOdds_Approach2_test.py`](../../../../../../test/python/arrays/lc_1550_three_consecutive_odds/Solution1550_ThreeConsecutiveOdds_Approach2_test.py) · [`Solution1550_ThreeConsecutiveOdds_Approach3_test.py`](../../../../../../test/python/arrays/lc_1550_three_consecutive_odds/Solution1550_ThreeConsecutiveOdds_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1550_ThreeConsecutiveOdds_Approach1.py`](./Solution1550_ThreeConsecutiveOdds_Approach1.py)

```python
class Solution1550_ThreeConsecutiveOdds_Approach1:
    def threeConsecutiveOdds(self, arr: List[int]) -> bool:
        # Loop through the array up to the third-to-last element
        for i in range(len(arr) - 2):
            # Check if the current element and the next two elements are all odd
            if arr[i] % 2 == 1 and arr[i + 1] % 2 == 1 and arr[i + 2] % 2 == 1:
                return True
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1550_ThreeConsecutiveOdds_Approach2.py`](./Solution1550_ThreeConsecutiveOdds_Approach2.py)

```python
class Solution1550_ThreeConsecutiveOdds_Approach2:
    def threeConsecutiveOdds(self, arr: List[int]) -> bool:
        consecutive_odds = 0

        # Loop through each element in the array
        for num in arr:
            # Increment the counter if the number is odd,
            # else reset the counter
            if num % 2 == 1:
                consecutive_odds += 1
            else:
                consecutive_odds = 0

            # Check if there are three consecutive odd numbers
            if consecutive_odds == 3:
                return True

        return False
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1550_ThreeConsecutiveOdds_Approach3.py`](./Solution1550_ThreeConsecutiveOdds_Approach3.py)

```python
class Solution1550_ThreeConsecutiveOdds_Approach3:
    def threeConsecutiveOdds(self, arr: list[int]) -> bool:
        # Loop through the array up to the third-to-last element
        for i in range(len(arr) - 2):
            product = arr[i] * arr[i + 1] * arr[i + 2]
            # Check if the product is odd
            if product % 2 == 1:
                return True
        return False
```
