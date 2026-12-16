[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #670 — Maximum Swap (Python)

## 📖 Problem Statement

You are given an integer `num`. You can swap two digits at most once to get the maximum valued number.

Return _the maximum valued number you can get_.

**Example 1:**
    
    
    **Input:** num = 2736
    **Output:** 7236
    **Explanation:** Swap the number 2 and the number 7.
    

**Example 2:**
    
    
    **Input:** num = 9973
    **Output:** 9973
    **Explanation:** No swap.
    

**Constraints:**

  * `0 <= num <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0670_MaximumSwap_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0670_maximum_swap/Solution0670_MaximumSwap_Approach1_test.py) · [`Solution0670_MaximumSwap_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0670_maximum_swap/Solution0670_MaximumSwap_Approach2_test.py) · [`Solution0670_MaximumSwap_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0670_maximum_swap/Solution0670_MaximumSwap_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0670_MaximumSwap_Approach1.py`](./Solution0670_MaximumSwap_Approach1.py)

```python
class Solution0670_MaximumSwap_Approach1:
    def maximumSwap(self, num: int) -> int:
        num_str = str(num)  # Convert num to string for easy manipulation
        n = len(num_str)
        max_num = num  # Track the maximum number found

        # Try all possible swaps
        for i in range(n):
            for j in range(i + 1, n):
                num_list = list(
                    num_str
                )  # Convert the string to list for swapping

                num_list[i], num_list[j] = (
                    num_list[j],
                    num_list[i],
                )  # Swap digits at index i and j
                temp = int(
                    "".join(num_list)
                )  # Convert the list back to string and then to integer

                max_num = max(
                    max_num, temp
                )  # Update max_num if the new number is larger

        return max_num  # Return the largest number after all possible swaps
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0670_MaximumSwap_Approach2.py`](./Solution0670_MaximumSwap_Approach2.py)

```python
class Solution0670_MaximumSwap_Approach2:
    def maximumSwap(self, num: int) -> int:
        num_str = list(str(num))
        n = len(num_str)
        max_right_index = [0] * n

        max_right_index[n - 1] = n - 1
        for i in range(n - 2, -1, -1):
            max_right_index[i] = (
                i
                if num_str[i] > num_str[max_right_index[i + 1]]
                else max_right_index[i + 1]
            )

        for i in range(n):
            if num_str[i] < num_str[max_right_index[i]]:
                num_str[i], num_str[max_right_index[i]] = (
                    num_str[max_right_index[i]],
                    num_str[i],
                )
                return int("".join(num_str))

        return num
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0670_MaximumSwap_Approach3.py`](./Solution0670_MaximumSwap_Approach3.py)

```python
class Solution0670_MaximumSwap_Approach3:
    def maximumSwap(self, num: int) -> int:
        num_str = str(num)
        n = len(num_str)
        last_seen = [-1] * 10  # Store the last occurrence of each digit

        # Record the last occurrence of each digit
        for i in range(n):
            last_seen[int(num_str[i])] = i

        # Traverse the string to find the first digit that can be swapped with a larger one
        for i in range(n):
            for d in range(9, int(num_str[i]), -1):
                if last_seen[d] > i:
                    # Perform the swap
                    num_str = list(num_str)
                    num_str[i], num_str[last_seen[d]] = (
                        num_str[last_seen[d]],
                        num_str[i],
                    )
                    num_str = "".join(num_str)

                    return int(
                        num_str
                    )  # Return the new number immediately after the swap

        return num  # Return the original number if no swap can maximize it
```
