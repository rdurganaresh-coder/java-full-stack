[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #855 — Exam Room (Python)

## 📖 Problem Statement

There is an exam room with `n` seats in a single row labeled from `0` to `n - 1`.

When a student enters the room, they must sit in the seat that maximizes the distance to the closest person. If there are multiple such seats, they sit in the seat with the lowest number. If no one is in the room, then the student sits at seat number `0`.

Design a class that simulates the mentioned exam room.

Implement the `ExamRoom` class:

  * `ExamRoom(int n)` Initializes the object of the exam room with the number of the seats `n`.
  * `int seat()` Returns the label of the seat at which the next student will set.
  * `void leave(int p)` Indicates that the student sitting at seat `p` will leave the room. It is guaranteed that there will be a student sitting at seat `p`.



**Example 1:**
    
    
    **Input**
    ["ExamRoom", "seat", "seat", "seat", "seat", "leave", "seat"]
    [[10], [], [], [], [], [4], []]
    **Output**
    [null, 0, 9, 4, 2, null, 5]
    
    **Explanation**
    ExamRoom examRoom = new ExamRoom(10);
    examRoom.seat(); // return 0, no one is in the room, then the student sits at seat number 0.
    examRoom.seat(); // return 9, the student sits at the last seat number 9.
    examRoom.seat(); // return 4, the student sits at the last seat number 4.
    examRoom.seat(); // return 2, the student sits at the last seat number 2.
    examRoom.leave(4);
    examRoom.seat(); // return 5, the student sits at the last seat number 5.
    
    

**Constraints:**

  * `1 <= n <= 10^9`
  * It is guaranteed that there is a student sitting at seat `p`.
  * At most `10^4` calls will be made to `seat` and `leave`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0855_ExamRoom_test.py`](../../../../../../test/python/heaps/lc_0855_exam_room/Solution0855_ExamRoom_test.py)

### 🐍 Python 1: Python3 | Optimal Max-Heap approach🔥🔥🔥 — [`Solution0855_ExamRoom.py`](./Solution0855_ExamRoom.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem with a max-heap solution. In our max-heap, we store the tuple `(distance, left boundary, right boundary)`

We start by creating our heap, which is our main data structure as it can keep the larger elements on the top and smaller elements on the bottom. We now create two dictionaries. `left_right` stores the next occupied seat to the right of index `i`, and `right_left` stores the next occupied seat to the left of index `i`. We also create an invalid set to contain invalid ranges we stores in our heap.

We now create a helper function that helps determine the distance between the left occupied seat and the right occupied seat. The function separates three cases, each with a different formula to solve for the distance.

In the `seat` function, we pop from our heap, and if `left, right` are in `invalid`, we continue popping until we get one that is valid. We then clean up our two maps. Now we set the boundaries for the three possible cases. We then call our `distance` function to figure out our distance, and then push the according space to our heap. We then update our two mappings to point to each other, this part kind of feels like pointing linked lists.

In our `leave` function, we first find the two nearest boudnary by using our two maps. We then make the two invalid because we'll be merging the two empty spaces together. We do some more pointing with the maps, and then push the new available space into `heap`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(KlogK)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(K)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/exam-room/solutions/7971168/)_

```python
import heapq


class ExamRoom:

    def __init__(self, n: int):
        self.heap = []
        heapq.heappush(self.heap, (-(n-1), -1, n))
        self.n = n
        self.left_right = {-1: n}
        self.right_left = {n: -1}
        self.invalid = set()

    def distance(self, left, right):
        if left == -1:
            return right
        elif right == self.n:
            return self.n - 1 - left
        return (right - left) // 2

    def seat(self) -> int:
        d, left, right = heapq.heappop(self.heap)
        while (left, right) in self.invalid:
            self.invalid.remove((left, right))
            d, left, right = heapq.heappop(self.heap)

        self.left_right.pop(left, None)
        self.right_left.pop(right, None)

        if left == -1:
            s = 0
        elif right == self.n:
            s = self.n-1
        else:
            s = (left + right) // 2

        left_dist = self.distance(left, s)
        right_dist = self.distance(s, right)

        if s - left > 0:
            heapq.heappush(self.heap, (-left_dist, left, s))
        if right - s > 0:
            heapq.heappush(self.heap, (-right_dist, s, right))

        self.left_right[left] = s
        self.right_left[s] = left
        self.left_right[s] = right
        self.right_left[right] = s
        return s

    def leave(self, p: int) -> None:

        left = self.right_left[p]
        right = self.left_right[p]

        self.invalid.add((left, p))
        self.invalid.add((p, right))

        self.right_left[right] = left
        self.left_right[left] = right

        self.left_right.pop(p, None)
        self.right_left.pop(p, None)
        dist = self.distance(left, right)
        heapq.heappush(self.heap, (-dist, left, right))
```
