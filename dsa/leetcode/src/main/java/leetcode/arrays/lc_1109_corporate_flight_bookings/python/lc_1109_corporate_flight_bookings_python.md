[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1109 — Corporate Flight Bookings (Python)

## 📖 Problem Statement

There are `n` flights that are labeled from `1` to `n`.

You are given an array of flight bookings `bookings`, where `bookings[i] = [first_i, last_i, seats_i]` represents a booking for flights `first_i` through `last_i` (**inclusive**) with `seats_i` seats reserved for **each flight** in the range.

Return _an array_`answer` _of length_`n` _, where_`answer[i]`_is the total number of seats reserved for flight_`i`.

**Example 1:**
    
    
    **Input:** bookings = [[1,2,10],[2,3,20],[2,5,25]], n = 5
    **Output:** [10,55,45,25,25]
    **Explanation:**
    Flight labels:        1   2   3   4   5
    Booking 1 reserved:  10  10
    Booking 2 reserved:      20  20
    Booking 3 reserved:      25  25  25  25
    Total seats:         10  55  45  25  25
    Hence, answer = [10,55,45,25,25]
    

**Example 2:**
    
    
    **Input:** bookings = [[1,2,10],[2,2,15]], n = 2
    **Output:** [10,25]
    **Explanation:**
    Flight labels:        1   2
    Booking 1 reserved:  10  10
    Booking 2 reserved:      15
    Total seats:         10  25
    Hence, answer = [10,25]
    
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `1 <= bookings.length <= 2 * 10^4`
  * `bookings[i].length == 3`
  * `1 <= first_i <= last_i <= n`
  * `1 <= seats_i <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1109_CorporateFlightBookings_test.py`](../../../../../../test/python/arrays/lc_1109_corporate_flight_bookings/Solution1109_CorporateFlightBookings_test.py)

### 🐍 Python 1: Difference Array + Prefix Sum | O(m + n) | Easiest to Understand ⭐ — [`Solution1109_CorporateFlightBookings.py`](./Solution1109_CorporateFlightBookings.py)

#### 📝 Explanation

**Intuition**

At first, I thought of updating every flight in every booking.

For example, if we have:

we would do:

This works, but for every booking we're updating an entire range.

If there are **m bookings** and **n flights**, the complexity becomes **O(m × n)**.

Can we update an entire range in **O(1)** instead?

---

**The Difference Array Trick**

Instead of filling the whole range, we only mark **where the change starts** and **where it ends**.

For the same booking:

Instead of:

we store only:

If there were a flight after 5, we'd also subtract there:

Why?

Because later we'll compute a **prefix sum**.

The `+10` starts adding seats.

The `-10` tells the prefix sum to stop adding after the booking ends.

---

**Example**

Suppose

**Step 1: Build the Difference Array**

Initially

Booking `[1,2,10]`

Booking `[2,3,20]`

Booking `[2,5,25]`

Notice that we never updated every flight individually.

---

**Step 2: Compute Prefix Sum**

Now accumulate from left to right:

Result:

Exactly what we wanted!

---

**Why This Works**

Think of the difference array as recording **changes**, not values.

The prefix sum naturally spreads that change across the entire range.

---

**Approach**

1. Create a difference array of size `n`.
2. For every booking:
   - Add the seats at the starting flight.
   - Subtract the seats just after the ending flight (if it exists).
3. Compute the prefix sum.
4. The prefix sum reconstructs the final seat count for every flight.

---

**Complexity**

- **Time:** `O(m + n)`
- **Space:** `O(n)`

where `m` is the number of bookings.

---

_Explanation source: [original post](https://leetcode.com/problems/corporate-flight-bookings/solutions/8428489/)_

```python
class Solution1109_CorporateFlightBookings:
    def corpFlightBookings(self, bookings: List[List[int]], n: int) -> List[int]:
        ans = [0] * n

        for st, end, seats in bookings:
            ans[st - 1] += seats
            if end < n:
                ans[end] -= seats

        for i in range(1, n):
            ans[i] += ans[i - 1]

        return ans
```
