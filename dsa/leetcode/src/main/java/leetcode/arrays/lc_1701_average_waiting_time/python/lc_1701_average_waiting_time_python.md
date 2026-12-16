[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1701 — Average Waiting Time (Python)

## 📖 Problem Statement

There is a restaurant with a single chef. You are given an array `customers`, where `customers[i] = [arrival_i, time_i]:`

  * `arrival_i` is the arrival time of the `i^th` customer. The arrival times are sorted in **non-decreasing** order.
  * `time_i` is the time needed to prepare the order of the `i^th` customer.



When a customer arrives, he gives the chef his order, and the chef starts preparing it once he is idle. The customer waits till the chef finishes preparing his order. The chef does not prepare food for more than one customer at a time. The chef prepares food for customers **in the order they were given in the input**.

Return _the**average** waiting time of all customers_. Solutions within `10^-5` from the actual answer are considered accepted.

**Example 1:**
    
    
    **Input:** customers = [[1,2],[2,5],[4,3]]
    **Output:** 5.00000
    **Explanation:** 1) The first customer arrives at time 1, the chef takes his order and starts preparing it immediately at time 1, and finishes at time 3, so the waiting time of the first customer is 3 - 1 = 2.
    2) The second customer arrives at time 2, the chef takes his order and starts preparing it at time 3, and finishes at time 8, so the waiting time of the second customer is 8 - 2 = 6.
    3) The third customer arrives at time 4, the chef takes his order and starts preparing it at time 8, and finishes at time 11, so the waiting time of the third customer is 11 - 4 = 7.
    So the average waiting time = (2 + 6 + 7) / 3 = 5.
    

**Example 2:**
    
    
    **Input:** customers = [[5,2],[5,4],[10,3],[20,1]]
    **Output:** 3.25000
    **Explanation:** 1) The first customer arrives at time 5, the chef takes his order and starts preparing it immediately at time 5, and finishes at time 7, so the waiting time of the first customer is 7 - 5 = 2.
    2) The second customer arrives at time 5, the chef takes his order and starts preparing it at time 7, and finishes at time 11, so the waiting time of the second customer is 11 - 5 = 6.
    3) The third customer arrives at time 10, the chef takes his order and starts preparing it at time 11, and finishes at time 14, so the waiting time of the third customer is 14 - 10 = 4.
    4) The fourth customer arrives at time 20, the chef takes his order and starts preparing it immediately at time 20, and finishes at time 21, so the waiting time of the fourth customer is 21 - 20 = 1.
    So the average waiting time = (2 + 6 + 4 + 1) / 4 = 3.25.
    

**Constraints:**

  * `1 <= customers.length <= 10^5`
  * `1 <= arrival_i, time_i <= 10^4`
  * `arrival_i <= arrival_i+1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1701_AverageWaitingTime_test.py`](../../../../../../test/python/arrays/lc_1701_average_waiting_time/Solution1701_AverageWaitingTime_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1701_AverageWaitingTime.py`](./Solution1701_AverageWaitingTime.py)

```python
class Solution1701_AverageWaitingTime:
    def averageWaitingTime(self, customers: List[List[int]]) -> float:
        next_idle_time = 0
        net_wait_time = 0

        for customer in customers:
            # The next idle time for the chef is given by the time of delivery
            # of current customer's order.
            next_idle_time = max(customer[0], next_idle_time) + customer[1]

            # The wait time for the current customer is the difference between
            # his delivery time and arrival time.
            net_wait_time += next_idle_time - customer[0]

        # Divide by total customers to get average.
        average_wait_time = net_wait_time / len(customers)
        return average_wait_time
```
