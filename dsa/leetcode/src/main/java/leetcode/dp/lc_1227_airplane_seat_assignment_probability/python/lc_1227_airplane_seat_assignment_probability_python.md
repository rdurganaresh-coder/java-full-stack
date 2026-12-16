[← Back to Dynamic Programming](../../README.md)

# 🧩 #1227 — Airplane Seat Assignment Probability (Python)

## 📖 Problem Statement

`n` passengers board an airplane with exactly `n` seats. The first passenger has lost the ticket and picks a seat randomly. But after that, the rest of the passengers will:

  * Take their own seat if it is still available, and
  * Pick other seats randomly when they find their seat occupied



Return _the probability that the_`n^th` _person gets his own seat_.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 1.00000
    **Explanation:** The first person can only get the first seat.

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 0.50000
    **Explanation:** The second person has a probability of 0.5 to get the second seat (when first person gets the first seat).
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1227_AirplaneSeatAssignmentProbability_Approach1_test.py`](../../../../../../test/python/dp/lc_1227_airplane_seat_assignment_probability/Solution1227_AirplaneSeatAssignmentProbability_Approach1_test.py) · [`Solution1227_AirplaneSeatAssignmentProbability_Approach2_test.py`](../../../../../../test/python/dp/lc_1227_airplane_seat_assignment_probability/Solution1227_AirplaneSeatAssignmentProbability_Approach2_test.py) · [`Solution1227_AirplaneSeatAssignmentProbability_Approach3_test.py`](../../../../../../test/python/dp/lc_1227_airplane_seat_assignment_probability/Solution1227_AirplaneSeatAssignmentProbability_Approach3_test.py)

### 🐍 Python 1: Probability || Easy Explanation|| Handwritten note|| Beasts 100%  — [`Solution1227_AirplaneSeatAssignmentProbability_Approach1.py`](./Solution1227_AirplaneSeatAssignmentProbability_Approach1.py)

#### 📝 Explanation

**Intuition**

This is really easy. The passenger without the ticket can sits on the seats from 1 to n(on every seat). Passenger 1 at any seat creates n branches and each branch with its own set of valid arrangement. But the number of the arrangements when the passenger n is at his own seat is exactly the half of the total valid arrangements. So that is the reason.

Read the solution below for better understanding

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
    O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
    Constant space
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/airplane-seat-assignment-probability/solutions/6719390/)_

```python
class Solution1227_AirplaneSeatAssignmentProbability_Approach1:
    def nthPersonGetsNthSeat(self, n: int) -> float:
        return 1 if n==1 else 0.5
```

### 🐍 Python 2: O(1) Solution with Logic-Based Explanation — [`Solution1227_AirplaneSeatAssignmentProbability_Approach2.py`](./Solution1227_AirplaneSeatAssignmentProbability_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This question can be thought of more as a mathematical brainteaser than a computational problem.

Let the first person be assigned seat $1$, and the last person seat $n$.
- By the time the last person arrives, _all other seats_ (outside of $1$ and $n$), will be taken
    - Remember, everyone from the second to second-last person will "take their own seat if it is still available" --> thus there's _no way_ for any of the seats from $2$ to $n-1$ to not be taken (as if they were still free, then the person assigned to that seat should've been able to take it)
- Thus, the last person will have either seat $1$ or $n$ to take
    - By symmetry, the two probabilities are equal --> the first person picked a seat _at random_, and after this, the seat chosen was either (A) a seat from $2$ to $n-1$, or (B) chosen at random --> thus seat $1$ and $n$ must be equally likely to be taken
    - Put another way, _at no point in the question was there any reason that one seat would be more likely to be taken that the other_ (out of $1$ and $n$)

Thus, the probability must be 0.5, excluding the case where there is only 1 person.

**One-Liner**

_Explanation source: [original post](https://leetcode.com/problems/airplane-seat-assignment-probability/solutions/7492159/)_

```python
class Solution1227_AirplaneSeatAssignmentProbability_Approach2:
    def nthPersonGetsNthSeat(self, n: int) -> float:
        if n == 1:
            return 1
        else:
            return 0.5
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution1227_AirplaneSeatAssignmentProbability_Approach3.py`](./Solution1227_AirplaneSeatAssignmentProbability_Approach3.py)

```python
class Solution1227_AirplaneSeatAssignmentProbability_Approach3:
    def nthPersonGetsNthSeat(self, n: int) -> float:
        return 1.0 if n == 1 else 0.5
```
