[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1845 — Seat Reservation Manager (Python)

## 📖 Problem Statement

Design a system that manages the reservation state of `n` seats that are numbered from `1` to `n`.

Implement the `SeatManager` class:

  * `SeatManager(int n)` Initializes a `SeatManager` object that will manage `n` seats numbered from `1` to `n`. All seats are initially available.
  * `int reserve()` Fetches the **smallest-numbered** unreserved seat, reserves it, and returns its number.
  * `void unreserve(int seatNumber)` Unreserves the seat with the given `seatNumber`.



**Example 1:**
    
    
    **Input**
    ["SeatManager", "reserve", "reserve", "unreserve", "reserve", "reserve", "reserve", "reserve", "unreserve"]
    [[5], [], [], [2], [], [], [], [], [5]]
    **Output**
    [null, 1, 2, null, 2, 3, 4, 5, null]
    
    **Explanation**
    SeatManager seatManager = new SeatManager(5); // Initializes a SeatManager with 5 seats.
    seatManager.reserve();    // All seats are available, so return the lowest numbered seat, which is 1.
    seatManager.reserve();    // The available seats are [2,3,4,5], so return the lowest of them, which is 2.
    seatManager.unreserve(2); // Unreserve seat 2, so now the available seats are [2,3,4,5].
    seatManager.reserve();    // The available seats are [2,3,4,5], so return the lowest of them, which is 2.
    seatManager.reserve();    // The available seats are [3,4,5], so return the lowest of them, which is 3.
    seatManager.reserve();    // The available seats are [4,5], so return the lowest of them, which is 4.
    seatManager.reserve();    // The only available seat is seat 5, so return 5.
    seatManager.unreserve(5); // Unreserve seat 5, so now the available seats are [5].
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= seatNumber <= n`
  * For each call to `reserve`, it is guaranteed that there will be at least one unreserved seat.
  * For each call to `unreserve`, it is guaranteed that `seatNumber` will be reserved.
  * At most `10^5` calls **in total** will be made to `reserve` and `unreserve`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1845_SeatReservationManager_Approach1_test.py`](../../../../../../test/python/heaps/lc_1845_seat_reservation_manager/Solution1845_SeatReservationManager_Approach1_test.py) · [`Solution1845_SeatReservationManager_Approach2_test.py`](../../../../../../test/python/heaps/lc_1845_seat_reservation_manager/Solution1845_SeatReservationManager_Approach2_test.py) · [`Solution1845_SeatReservationManager_Approach3_test.py`](../../../../../../test/python/heaps/lc_1845_seat_reservation_manager/Solution1845_SeatReservationManager_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1845_SeatReservationManager_Approach1.py`](./Solution1845_SeatReservationManager_Approach1.py)

```python
class SeatManager:
    def __init__(self, n):
        # Min heap to store all unreserved seats.
        self.available_seats = [i for i in range(1, n + 1)]

    def reserve(self):
        # Get the smallest-numbered unreserved seat from the min heap.
        seat_number = heapq.heappop(self.available_seats)
        return seat_number

    def unreserve(self, seat_number):
        # Push the unreserved seat back into the min heap.
        heapq.heappush(self.available_seats, seat_number)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1845_SeatReservationManager_Approach2.py`](./Solution1845_SeatReservationManager_Approach2.py)

```python
class SeatManager:
    def __init__(self, n):
        # Set marker to the first unreserved seat.
        self.marker = 1

        # Min heap to store all unreserved seats.
        self.available_seats = []

    def reserve(self):
        # If min-heap has any element in it, then,
        # get the smallest-numbered unreserved seat from the min heap.
        if self.available_seats:
            seat_number = heapq.heappop(self.available_seats)
            return seat_number

        # Otherwise, the marker points to the smallest-numbered seat.
        seat_number = self.marker
        self.marker += 1
        return seat_number

    def unreserve(self, seat_number):
        # Push unreserved seat in the min heap.
        heapq.heappush(self.available_seats, seat_number)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1845_SeatReservationManager_Approach3.py`](./Solution1845_SeatReservationManager_Approach3.py)

```python
from sortedcontainers import SortedSet

class SeatManager:
    def __init__(self, n):
        # Set marker to the first unreserved seat.
        self.marker = 1

        # Sorted set to store all unreserved seats.
        self.available_seats = SortedSet()

    def reserve(self):
        # If the sorted set has any element in it, then,
        # get the smallest-numbered unreserved seat from it.
        if self.available_seats:
            seat_number = self.available_seats.pop(0)
            return seat_number

        # Otherwise, the marker points to the smallest-numbered seat.
        seat_number = self.marker
        self.marker += 1
        return seat_number


    def unreserve(self, seat_number):
        # Push the unreserved seat in the sorted set.
        self.available_seats.add(seat_number)
```
