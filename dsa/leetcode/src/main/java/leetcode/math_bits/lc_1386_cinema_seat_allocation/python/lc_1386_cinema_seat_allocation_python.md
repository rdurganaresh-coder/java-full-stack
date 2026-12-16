[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1386 — Cinema Seat Allocation (Python)

## 📖 Problem Statement

![](../java/images/lc_1386_cinema_seat_allocation_img1.png)

A cinema has `n` rows of seats, numbered from 1 to `n`. Each row has 10 seats, numbered from 1 to 10.

You are given a 2D integer array `reservedSeats`, where `reservedSeats[i] = [row_i, seat_i]` means that seat `seat_i` in row `row_i` is already reserved.

A four-person group must be assigned to four seats in the **same** row. The group can be seated in one of the following seat blocks:

  * seats `2, 3, 4, 5`
  * seats `4, 5, 6, 7`
  * seats `6, 7, 8, 9`



A block can be used only if **none** of its seats are reserved. Each seat can be assigned to **at most** one group.

Return an integer denoting the **maximum** number of four-person groups that can be assigned.

**Example 1:**

![](../java/images/lc_1386_cinema_seat_allocation_img2.png)
    
    
    **Input:** n = 3, reservedSeats = [[1,2],[1,3],[1,8],[2,6],[3,1],[3,10]]
    **Output:** 4
    **Explanation:** The figure above shows an optimal allocation of four groups. Seats marked in blue are already reserved, and each set of four contiguous seats marked in orange is assigned to one group.
    

**Example 2:**
    
    
    **Input:** n = 2, reservedSeats = [[2,1],[1,8],[2,6]]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** n = 4, reservedSeats = [[4,3],[1,4],[4,6],[1,7]]
    **Output:** 4
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `1 <= reservedSeats.length <= min(10 * n, 10^4)`
  * `reservedSeats[i] == [row_i, seat_i]`
  * `1 <= row_i <= n`
  * `1 <= seat_i <= 10`
  * All `reservedSeats[i]` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1386_CinemaSeatAllocation_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1386_cinema_seat_allocation/Solution1386_CinemaSeatAllocation_Approach1_test.py) · [`Solution1386_CinemaSeatAllocation_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1386_cinema_seat_allocation/Solution1386_CinemaSeatAllocation_Approach2_test.py) · [`Solution1386_CinemaSeatAllocation_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1386_cinema_seat_allocation/Solution1386_CinemaSeatAllocation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1386_CinemaSeatAllocation_Approach1.py`](./Solution1386_CinemaSeatAllocation_Approach1.py)

```python
class Solution1386_CinemaSeatAllocation_Approach1:
    def maxNumberOfFamilies(
        self, n: int, reservedSeats: List[List[int]]
    ) -> int:
        left, middle, right = 0b11110000, 0b11000011, 0b00001111
        occupied = collections.defaultdict(int)
        for seat in reservedSeats:
            if 2 <= seat[1] <= 9:
                occupied[seat[0]] |= 1 << (seat[1] - 2)

        ans = (n - len(occupied)) * 2
        for row, bitmask in occupied.items():
            if (
                (bitmask | left) == left
                or (bitmask | middle) == middle
                or (bitmask | right) == right
            ):
                ans += 1
        return ans
```

### 🐍 Python 2: ✅Key Observation + Greedy | Step-by-Step Intuition + O(m log m)✨ — [`Solution1386_CinemaSeatAllocation_Approach2.py`](./Solution1386_CinemaSeatAllocation_Approach2.py)

#### 📝 Explanation

**Intuition**

At first, this problem looks like we should check every row and find how many groups of 4 can be formed.

But there is one big problem:

> `n` can be as large as `10^9`.

So, **we cannot iterate through all `n` rows**.

Instead, we should use the information we are actually given: `reservedSeats`.

The important observation is that **only rows containing reserved seats need special handling**.

For every row that has no reserved seats, we can always place **2 families**:

So, if a row has no reservations, it simply contributes `2`.

Therefore, we only need to explicitly process the rows that appear in `reservedSeats`.

---

**Key Observation for One Row**

A family needs **4 consecutive seats**.

The possible groups are:

However, we don't need to check all of them.

The only three groups that matter are:

Why?

Because these three groups are enough to determine whether the row can contain:

- **2 families**
- **1 family**
- **0 families**

The two outer groups `[2,5]` and `[6,9]` are **non-overlapping**.

So, if both are available, we can place 2 families:

If both outer groups are not available, we only need to know whether the middle group `[4,7]` or one of the outer groups is available.

---

**Approach**

<details>
<summary><b>1. Sort the reserved seats by row</b></summary>

First, sort `reservedSeats` according to the row number.

This makes all reserved seats belonging to the same row appear together.

For example:

becomes groups like:

Now we can process one row at a time.

</details>

<details>
<summary><b>2. Count all completely empty rows</b></summary>

Suppose:

Then all rows from `4` to `99` are completely empty.

Number of empty rows:

Every empty row can accommodate 2 families.

So we can directly add:

families without actually visiting those 96 rows.

This is the main reason we don't need to iterate through all `n` rows.

</details>

<details>
<summary><b>3. Mark the reserved seats of the current row</b></summary>

For the current row, we use a small boolean array:

For example, if seats `5` and `8` are reserved:

Since every row has only 10 seats, this array is always constant size.

</details>

<details>
<summary><b>4. Check the three possible groups</b></summary>

We check:

using a helper function.

There are three possible situations.

**Case 1: Both outer groups are available**

They don't overlap, so we can place **2 families**.

**Case 2: At least one group is available**

If the two outer groups cannot both be used, but at least one of:

is available, we can place **1 family**.

**Case 3: No group is available**

Then the row contributes **0 families**.

</details>

<details>
<summary><b>5. Process the remaining rows</b></summary>

After processing every row that contains reserved seats, there may still be some completely empty rows at the end.

If the last reserved row is `prev`, then the remaining rows are:

There are:

such rows.

Each can contain 2 families, so we add:

</details>

---

**Why Do We Need the Middle Group `4-7`?**

This is an important detail.

Suppose:

Then we cannot place 2 families.

But it is still possible that:

In that case, we can place one family in the middle:

So the three checks together completely describe the possibilities for a row.

---

**Example**

Suppose a row has reservations:

Then:

Therefore, we can place one family:

So this row contributes **1 family**.

---

Another example:

If there are no reservations in a row:

So that row contributes **2 families**.

---

**Algorithm**

1. Sort `reservedSeats` by row.
2. Keep track of the previous row containing reservations.
3. For each group of reservations belonging to the same row:
   - Count the completely empty rows before it.
   - Mark the reserved seats of the current row.
   - Check the three groups:
     - `2-5`
     - `4-7`
     - `6-9`
   - Add `2`, `1`, or `0` families.
4. After processing all reserved rows, count the remaining empty rows.
5. Return the answer.

---

**Complexity**

Let `m = reservedSeats.length`.

**Time Complexity**

Sorting takes:

After sorting, every reserved seat is processed once.

Therefore:

**Space Complexity**

We use a boolean array of only 11 elements:

excluding the space used internally by the sorting algorithm.

---

---

**Final Takeaway**

The main trick is **not to iterate over all `n` rows**.

Instead:

So even though `n` can be as large as `10^9`, we only work with the number of reserved seats.

The final complexity is:

where `m = reservedSeats.length`.

This is the key idea that makes the solution efficient.
---

Happy Coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/cinema-seat-allocation/solutions/8469204/)_

```python
class Solution1386_CinemaSeatAllocation_Approach2:
    def maxNumberOfFamilies(self, n, reservedSeats):

        reservedSeats.sort()

        m = len(reservedSeats)

        reserved = [False] * 11

        ans = 0
        l = 0
        r = 0
        prev = 0

        def check(left, right):
            for seat in range(left, right + 1):
                if reserved[seat]:
                    return False
            return True

        while r < m:

            # Count completely empty rows
            ans += 2 * (reservedSeats[r][0] - prev - 1)

            prev = reservedSeats[r][0]

            # Mark all reserved seats in the current row
            while r < m and reservedSeats[r][0] == reservedSeats[l][0]:
                reserved[reservedSeats[r][1]] = True
                r += 1

            two_to_five = check(2, 5)
            four_to_seven = check(4, 7)
            six_to_nine = check(6, 9)

            if two_to_five and six_to_nine:
                ans += 2
            elif two_to_five or four_to_seven or six_to_nine:
                ans += 1

            l = r

            # Reset for the next row
            reserved = [False] * 11

        # Remaining rows are completely empty
        ans += 2 * (n - prev)

        return ans
```

### 🐍 Python 3: God is Great 437 — [`Solution1386_CinemaSeatAllocation_Approach3.py`](./Solution1386_CinemaSeatAllocation_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/cinema-seat-allocation/solutions/8470212/)_

```python
class Solution1386_CinemaSeatAllocation_Approach3:
  def maxNumberOfFamilies(self, n, reservedSeats):
    # Create a dictionary of sets to store the reserved seats by row
    seats = collections.defaultdict(set)
    # Iterate through the reserved seats
    for i,j in reservedSeats:
      # If the seat is an outside seat in the row, add it to tallies 0 and 1
      if j in {4,5}: 
        seats[i].add(0) 
        seats[i].add(1)
      # If the seat is a middle seat in the row, add it to tallies 1 and 2
      elif j in {6,7}: 
        seats[i].add(1)
        seats[i].add(2)
      # If the seat is another type of seat, add it to the corresponding tally
      elif j in {8,9}: 
        seats[i].add(2)
      elif j in {2,3}:
        seats[i].add(0)
      # Initialize the result to twice the number of rows
      res = 2*n
    # Iterate through the rows of seats
    for i in seats:
      # If a row has all three tallies, subtract two from the result
      if len(seats[i]) == 3: res -= 2
      # Otherwise, subtract one from the result
      else: res -= 1

    # Return the final result
    return res
```
