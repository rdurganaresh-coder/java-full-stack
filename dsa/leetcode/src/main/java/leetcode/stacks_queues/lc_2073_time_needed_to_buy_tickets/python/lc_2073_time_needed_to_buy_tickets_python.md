[← Back to Stacks & Queues](../../README.md)

# 🧩 #2073 — Time Needed to Buy Tickets (Python)

## 📖 Problem Statement

There are `n` people in a line queuing to buy tickets, where the `0^th` person is at the **front** of the line and the `(n - 1)^th` person is at the **back** of the line.

You are given a **0-indexed** integer array `tickets` of length `n` where the number of tickets that the `i^th` person would like to buy is `tickets[i]`.

Each person takes **exactly 1 second** to buy a ticket. A person can only buy **1 ticket at a time** and has to go back to **the end** of the line (which happens **instantaneously**) in order to buy more tickets. If a person does not have any tickets left to buy, the person will **leave** the line.

Return the **time taken** for the person **initially** at position **k******(0-indexed) to finish buying tickets.

**Example 1:**

**Input:** tickets = [2,3,2], k = 2

**Output:** 6

**Explanation:**

  * The queue starts as [2,3,_2_], where the kth person is underlined.
  * After the person at the front has bought a ticket, the queue becomes [3,_2_ ,1] at 1 second.
  * Continuing this process, the queue becomes [_2_ ,1,2] at 2 seconds.
  * Continuing this process, the queue becomes [1,2,_1_] at 3 seconds.
  * Continuing this process, the queue becomes [2,_1_] at 4 seconds. Note: the person at the front left the queue.
  * Continuing this process, the queue becomes [_1_ ,1] at 5 seconds.
  * Continuing this process, the queue becomes [1] at 6 seconds. The kth person has bought all their tickets, so return 6.



**Example 2:**

**Input:** tickets = [5,1,1,1], k = 0

**Output:** 8

**Explanation:**

  * The queue starts as [_5_ ,1,1,1], where the kth person is underlined.
  * After the person at the front has bought a ticket, the queue becomes [1,1,1,_4_] at 1 second.
  * Continuing this process for 3 seconds, the queue becomes [_4]_ at 4 seconds.
  * Continuing this process for 4 seconds, the queue becomes [] at 8 seconds. The kth person has bought all their tickets, so return 8.



**Constraints:**

  * `n == tickets.length`
  * `1 <= n <= 100`
  * `1 <= tickets[i] <= 100`
  * `0 <= k < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2073_TimeNeededToBuyTickets_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2073_time_needed_to_buy_tickets/Solution2073_TimeNeededToBuyTickets_Approach1_test.py) · [`Solution2073_TimeNeededToBuyTickets_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2073_time_needed_to_buy_tickets/Solution2073_TimeNeededToBuyTickets_Approach2_test.py) · [`Solution2073_TimeNeededToBuyTickets_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2073_time_needed_to_buy_tickets/Solution2073_TimeNeededToBuyTickets_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2073_TimeNeededToBuyTickets_Approach1.py`](./Solution2073_TimeNeededToBuyTickets_Approach1.py)

```python
class Solution2073_TimeNeededToBuyTickets_Approach1:
    def timeRequiredToBuy(self, tickets: List[int], k: int) -> int:
        queue = deque()

        # Initialize the queue with ticket indices
        for i in range(len(tickets)):
            queue.append(i)

        time = 0

        # Loop until the queue is empty
        while queue:
            # Increment the time counter for each iteration
            time += 1

            # Get the front element of the queue
            front = queue.popleft()

            # Buy a ticket for the front person
            tickets[front] -= 1

            # If person k bought all their tickets, return time
            if k == front and tickets[front] == 0:
                return time

            # Re-add the current index to the queue for the next iteration
            if tickets[front] != 0:
                queue.append(front)

        return time
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2073_TimeNeededToBuyTickets_Approach2.py`](./Solution2073_TimeNeededToBuyTickets_Approach2.py)

```python
class Solution2073_TimeNeededToBuyTickets_Approach2:
    def timeRequiredToBuy(self, tickets: List[int], k: int) -> int:
        n = len(tickets)
        time = 0

        # If person k only needs one ticket, return the time to buy it
        if tickets[k] == 1:
            return k + 1

        # Continue buying tickets until person k buys all their tickets
        while tickets[k] > 0:
            for i in range(n):
                # Buy a ticket at index 'i' if available
                if tickets[i] != 0:
                    tickets[i] -= 1
                    time += 1

                # If person k bought all their tickets, return the time
                if tickets[k] == 0:
                    return time;

        return time
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2073_TimeNeededToBuyTickets_Approach3.py`](./Solution2073_TimeNeededToBuyTickets_Approach3.py)

```python
class Solution2073_TimeNeededToBuyTickets_Approach3:
    def timeRequiredToBuy(self, tickets: List[int], k: int) -> int:
        time = 0

        for i in range(len(tickets)):
            # If the current person is before or at the desired person 'k'
            if i <= k:
                # Buy the minimum of tickets available at person 'k' and the current person
                time += min(tickets[k], tickets[i])
            else:
                # If the current person is after 'k', buy the minimum of 
                # (tickets available at person 'k' - 1) and the current person
                time += min(tickets[k] - 1, tickets[i])

        return time
```
