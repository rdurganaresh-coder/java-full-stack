[← Back to Dynamic Programming](../../README.md)

# 🧩 #2147 — Number of Ways to Divide a Long Corridor (Python)

## 📖 Problem Statement

Along a long library corridor, there is a line of seats and decorative plants. You are given a **0-indexed** string `corridor` of length `n` consisting of letters `'S'` and `'P'` where each `'S'` represents a seat and each `'P'` represents a plant.

One room divider has **already** been installed to the left of index `0`, and **another** to the right of index `n - 1`. Additional room dividers can be installed. For each position between indices `i - 1` and `i` (`1 <= i <= n - 1`), at most one divider can be installed.

Divide the corridor into non-overlapping sections, where each section has **exactly two seats** with any number of plants. There may be multiple ways to perform the division. Two ways are **different** if there is a position with a room divider installed in the first way but not in the second way.

Return _the number of ways to divide the corridor_. Since the answer may be very large, return it **modulo** `10^9 + 7`. If there is no way, return `0`.

**Example 1:**

![](../java/images/lc_2147_number_of_ways_to_divide_a_long_corridor_img1.png)
    
    
    **Input:** corridor = "SSPPSPS"
    **Output:** 3
    **Explanation:** There are 3 different ways to divide the corridor.
    The black bars in the above image indicate the two room dividers already installed.
    Note that in each of the ways, **each** section has exactly **two** seats.
    

**Example 2:**

![](../java/images/lc_2147_number_of_ways_to_divide_a_long_corridor_img2.png)
    
    
    **Input:** corridor = "PPSPSP"
    **Output:** 1
    **Explanation:** There is only 1 way to divide the corridor, by not installing any additional dividers.
    Installing any would create some section that does not have exactly two seats.
    

**Example 3:**

![](../java/images/lc_2147_number_of_ways_to_divide_a_long_corridor_img3.png)
    
    
    **Input:** corridor = "S"
    **Output:** 0
    **Explanation:** There is no way to divide the corridor because there will always be a section that does not have exactly two seats.
    

**Constraints:**

  * `n == corridor.length`
  * `1 <= n <= 10^5`
  * `corridor[i]` is either `'S'` or `'P'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach1_test.py`](../../../../../../test/python/dp/lc_2147_number_of_ways_to_divide_a_long_corridor/Solution2147_NumberOfWaysToDivideALongCorridor_Approach1_test.py) · [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach2_test.py`](../../../../../../test/python/dp/lc_2147_number_of_ways_to_divide_a_long_corridor/Solution2147_NumberOfWaysToDivideALongCorridor_Approach2_test.py) · [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach3_test.py`](../../../../../../test/python/dp/lc_2147_number_of_ways_to_divide_a_long_corridor/Solution2147_NumberOfWaysToDivideALongCorridor_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach1.py`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach1.py)

```python
class Solution2147_NumberOfWaysToDivideALongCorridor_Approach1:
    def numberOfWays(self, corridor: str) -> int:
        # Store 1000000007 in a variable for convenience
        MOD = 1_000_000_007

        # Cache the result of each sub-problem
        cache = [[-1] * 3 for _ in range(len(corridor))]

        # Count the number of ways to divide from "index" to the last index
        # with "seats" number of "S" in the current section
        def count(index, seats):
            # If we have reached the end of the corridor, then
            # the current section is valid only if "seats" is 2
            if index == len(corridor):
                return 1 if seats == 2 else 0

            # If we have already computed the result of this sub-problem,
            # then return the cached result
            if cache[index][seats] != -1:
                return cache[index][seats]

            # If the current section has exactly 2 "S"
            if seats == 2:
                # If the current element is "S", then we have to close the
                # section and start a new section from this index. Next index
                # will have one "S" in the current section
                if corridor[index] == "S":
                    result = count(index + 1, 1)
                else:
                    # If the current element is "P", then we have two options
                    # 1. Close the section and start a new section from this index
                    # 2. Keep growing the section
                    result = (count(index + 1, 0) + count(index + 1, 2)) % MOD
            else:
                # Keep growing the section. Increment "seats" if present
                # element is "S"
                if corridor[index] == "S":
                    result = count(index + 1, seats + 1)
                else:
                    result = count(index + 1, seats)

            # Memoize the result, and return it
            cache[index][seats] = result
            return cache[index][seats]

        # Call the count function
        return count(0, 0)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach2.py`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach2.py)

```python
class Solution2147_NumberOfWaysToDivideALongCorridor_Approach2:
    def numberOfWays(self, corridor: str) -> int:
        # Store 1000000007 in a variable for convenience
        MOD = 1_000_000_007

        # Initialize the array to store the result of each sub-problem
        count = [[-1] * 3 for _ in range(len(corridor) + 1)]

        # Base cases
        count[len(corridor)][0] = 0
        count[len(corridor)][1] = 0
        count[len(corridor)][2] = 1

        # Fill the array in a bottom-up fashion
        for index in range(len(corridor) - 1, -1, -1):
            if corridor[index] == "S":
                count[index][0] = count[index + 1][1]
                count[index][1] = count[index + 1][2]
                count[index][2] = count[index + 1][1]
            else:
                count[index][0] = count[index + 1][0]
                count[index][1] = count[index + 1][1]
                count[index][2] = (count[index + 1][0] + count[index + 1][2]) % MOD

        # Return the result
        return count[0][0]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach3.py`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach3.py)

```python
class Solution2147_NumberOfWaysToDivideALongCorridor_Approach3:
    def numberOfWays(self, corridor: str) -> int:
        # Store 1000000007 in a variable for convenience
        MOD = 1_000_000_007

        # Initial values of three variables
        zero = 0
        one = 0
        two = 1

        # Compute using derived equations
        for thing in corridor:
            if thing == "S":
                zero = one
                one, two = two, one
            else:
                two = (two + zero) % MOD

        # Return the result
        return zero
```
