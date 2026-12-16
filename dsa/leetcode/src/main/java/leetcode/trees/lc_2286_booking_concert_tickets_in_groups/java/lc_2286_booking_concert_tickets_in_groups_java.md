<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2286 — Booking Concert Tickets in Groups

### *Trees & Tries · Binary Search, Design, Binary Indexed Tree, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2286** | 🔴 Hard | Binary Search, Design, Binary Indexed Tree, Segment Tree | [`Solution2286_BookingConcertTicketsInGroups_Approach1.java`](./Solution2286_BookingConcertTicketsInGroups_Approach1.java) · [`Solution2286_BookingConcertTicketsInGroups_Approach2.java`](./Solution2286_BookingConcertTicketsInGroups_Approach2.java) | [Open Problem](https://leetcode.com/problems/booking-concert-tickets-in-groups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A concert hall has `n` rows numbered from `0` to `n - 1`, each with `m` seats, numbered from `0` to `m - 1`. You need to design a ticketing system that can allocate seats in the following cases:

  * If a group of `k` spectators can sit **together** in a row.
  * If **every** member of a group of `k` spectators can get a seat. They may or **may not** sit together.



Note that the spectators are very picky. Hence:

  * They will book seats only if each member of their group can get a seat with row number **less than or equal** to `maxRow`. `maxRow` can **vary** from group to group.
  * In case there are multiple rows to choose from, the row with the **smallest** number is chosen. If there are multiple seats to choose in the same row, the seat with the **smallest** number is chosen.



Implement the `BookMyShow` class:

  * `BookMyShow(int n, int m)` Initializes the object with `n` as number of rows and `m` as number of seats per row.
  * `int[] gather(int k, int maxRow)` Returns an array of length `2` denoting the row and seat number (respectively) of the **first seat** being allocated to the `k` members of the group, who must sit **together**. In other words, it returns the smallest possible `r` and `c` such that all `[c, c + k - 1]` seats are valid and empty in row `r`, and `r <= maxRow`. Returns `[]` in case it is **not possible** to allocate seats to the group.
  * `boolean scatter(int k, int maxRow)` Returns `true` if all `k` members of the group can be allocated seats in rows `0` to `maxRow`, who may or **may not** sit together. If the seats can be allocated, it allocates `k` seats to the group with the **smallest** row numbers, and the smallest possible seat numbers in each row. Otherwise, returns `false`.



**Example 1:**
    
    
    **Input**
    ["BookMyShow", "gather", "gather", "scatter", "scatter"]
    [[2, 5], [4, 0], [2, 0], [5, 1], [5, 1]]
    **Output**
    [null, [0, 0], [], true, false]
    
    **Explanation**
    BookMyShow bms = new BookMyShow(2, 5); // There are 2 rows with 5 seats each 
    bms.gather(4, 0); // return [0, 0]
                      // The group books seats [0, 3] of row 0. 
    bms.gather(2, 0); // return []
                      // There is only 1 seat left in row 0,
                      // so it is not possible to book 2 consecutive seats. 
    bms.scatter(5, 1); // return True
                       // The group books seat 4 of row 0 and seats [0, 3] of row 1. 
    bms.scatter(5, 1); // return False
                       // There is only one seat left in the hall.
    

**Constraints:**

  * `1 <= n <= 5 * 10^4`
  * `1 <= m, k <= 10^9`
  * `0 <= maxRow <= n - 1`
  * At most `5 * 10^4` calls **in total** will be made to `gather` and `scatter`.

---

## ☕ Java Solutions

### 💡 Approach 1: Segment Tree solution - logn for scatter and gather — [`Solution2286_BookingConcertTicketsInGroups_Approach1.java`](./Solution2286_BookingConcertTicketsInGroups_Approach1.java)

#### 📝 Explanation

**Intuition**

with segment tree we can find the first row with enough seats (by checking max for every node). For scatter we need to check if allocation is possible first (by calculating the sum of free seats for given prefix). if it is, we just updates the rows if not, we return false.

**Complexity**

- Time complexity:
$$O(logn)$$

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/booking-concert-tickets-in-groups/solutions/8614875/)_

```java
import java.util.*;

public class Solution2286_BookingConcertTicketsInGroups_Approach1 {
    class BookMyShow {
        private final SNode root;
        private final int seatsPerRow;
    
        public BookMyShow(int n, int m) {
            this.root = new SNode(0, n, m, null);
            this.seatsPerRow = m;
        }
    
        public int[] gather(int k, int maxRow) {
            SNode node = root.leftmost(k);
            if (node == null || node.left > maxRow) {
                return new int[]{};
            }
            int freeSeats = node.max;
            node.updateAndPropagate(freeSeats - k);
            return new int[]{node.left, seatsPerRow - freeSeats};
        }
    
        public boolean scatter(int k, int maxRow) {
            long free = root.freeSeats(maxRow);
            if (free < k) {
                return false;
            }
            while (k > 0) {
                SNode n = root.leftmost(1);
                long toSubtract = Math.min(k, n.sum);
                k -= toSubtract;
                n.updateAndPropagate((int) (n.sum - toSubtract));
            }
            return true;
        }
    
    
        static class SNode {
            int left;
            int right;
            SNode lNode;
            SNode rNode;
            SNode parent;
            int max;
            long sum;
    
            public SNode(int left, int right, int free, SNode parent) {
                this.left = left;
                this.right = right;
                this.max = free;
    
                this.parent = parent;
                if (left != right) {
                    int mid = (left + right) / 2;
                    this.lNode = new SNode(left, mid, free, this);
                    this.rNode = new SNode(mid + 1, right, free, this);
                    this.sum = this.lNode.sum + this.rNode.sum;
                } else {
                    this.sum = free;
                }
            }
    
            SNode leftmost(int minFree) {
                if (max < minFree) return null;
                if (left == right) return this;
    
                if (lNode.max >= minFree) return lNode.leftmost(minFree);
                else return rNode.leftmost(minFree);
            }
    
            long freeSeats(int limit) {
                if (right <= limit) return this.sum;
                int mid = (left + right) / 2;
                if (mid >= limit) return lNode.freeSeats(limit);
                else return lNode.freeSeats(limit) + rNode.freeSeats(limit);
            }
    
            void updateAndPropagate(int free) {
                this.max = free;
                this.sum = free;
    
                SNode node = this.parent;
                while (node != null) {
                    node.max = Math.max(node.lNode.max, node.rNode.max);
                    node.sum = node.lNode.sum + node.rNode.sum;
                    node = node.parent;
                }
            }
        }
    }
}
```

### 💡 Approach 2: BookMyShow | Segment Tree | Optimized Gather & Scatter | Java — [`Solution2286_BookingConcertTicketsInGroups_Approach2.java`](./Solution2286_BookingConcertTicketsInGroups_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to support two types of bookings:

- gather(k, maxRow): Find the first row having at least k consecutive empty seats.
- scatter(k, maxRow): Find any k empty seats from the smallest row numbers.

Since n and the number of operations can be as large as 5 * 10^4, checking every row for every operation can be too slow.

A segment tree is suitable because we need two pieces of information:

- The maximum available seats in a range → useful for gather.
- The total available seats in a range → useful for scatter.
**Approach**

<!-- Describe your approach to solving the problem. -->
Maintain a segment tree with two values for every node:
- maxTree[node] = maximum number of remaining seats in that range.
- sumTree[node] = total number of remaining seats in that range.
**For gather(k, maxRow)**
- Search the segment tree for the smallest row r <= maxRow whose available seats are at least k.
- Because seats are always allocated from left to right, the first available seat is: m - remainingSeats.
- Allocate k seats from that row.
- Update the segment tree.
**For scatter(k, maxRow)**
- Query the total number of available seats from firstRow to maxRow.
- If the total is less than k, return false.
- Otherwise, allocate seats starting from firstRow, always taking seats from the smallest possible row.
- When a row becomes full, move firstRow forward.

This guarantees that both the row and seat selection follow the problem's required ordering.
**Complexity**

- **Time complexity:**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- gather: O(log n)
- scatter: O(log n + r log n), where r is the number of rows that become completely full during the operation.
- Across all operations, each row can become completely full only once, so the total complexity is effectively O((n + q) log n), where q is the number of operations.
- **Space complexity:**
- O(n) for the segment tree.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/booking-concert-tickets-in-groups/solutions/8470067/)_

```java
import java.util.*;

public class Solution2286_BookingConcertTicketsInGroups_Approach2 {
    class BookMyShow {
    
        private final int n;
        private final long m;
    
        // maxTree[node] = maximum remaining seats in this range
        // sumTree[node] = total remaining seats in this range
        private final long[] maxTree;
        private final long[] sumTree;
    
        // First row that is not completely full
        private int firstRow = 0;
    
        public BookMyShow(int n, int m) {
            this.n = n;
            this.m = m;
    
            maxTree = new long[4 * n];
            sumTree = new long[4 * n];
    
            build(1, 0, n - 1);
        }
    
        private void build(int node, int l, int r) {
    
            if (l == r) {
                maxTree[node] = m;
                sumTree[node] = m;
                return;
            }
    
            int mid = l + (r - l) / 2;
    
            build(node * 2, l, mid);
            build(node * 2 + 1, mid + 1, r);
    
            pull(node);
        }
    
        private void pull(int node) {
            maxTree[node] =
                    Math.max(maxTree[node * 2],
                             maxTree[node * 2 + 1]);
    
            sumTree[node] =
                    sumTree[node * 2] +
                    sumTree[node * 2 + 1];
        }
    
        // Update one row
        private void update(int node, int l, int r,
                            int index, long value) {
    
            if (l == r) {
                maxTree[node] = value;
                sumTree[node] = value;
                return;
            }
    
            int mid = l + (r - l) / 2;
    
            if (index <= mid) {
                update(node * 2, l, mid, index, value);
            } else {
                update(node * 2 + 1, mid + 1, r, index, value);
            }
    
            pull(node);
        }
    
        // Find the first row <= maxRow
        // having at least k available seats
        private int findFirst(int node, int l, int r,
                              int maxRow, long k) {
    
            if (l > maxRow || maxTree[node] < k) {
                return -1;
            }
    
            if (l == r) {
                return l;
            }
    
            int mid = l + (r - l) / 2;
    
            // Search left side first
            int result = findFirst(
                    node * 2,
                    l,
                    mid,
                    maxRow,
                    k
            );
    
            if (result != -1) {
                return result;
            }
    
            return findFirst(
                    node * 2 + 1,
                    mid + 1,
                    r,
                    maxRow,
                    k
            );
        }
    
        // Query total seats in [ql, qr]
        private long querySum(int node, int l, int r,
                              int ql, int qr) {
    
            if (qr < l || r < ql) {
                return 0;
            }
    
            if (ql <= l && r <= qr) {
                return sumTree[node];
            }
    
            int mid = l + (r - l) / 2;
    
            return querySum(
                        node * 2,
                        l,
                        mid,
                        ql,
                        qr
                    )
                    +
                    querySum(
                        node * 2 + 1,
                        mid + 1,
                        r,
                        ql,
                        qr
                    );
        }
    
        public int[] gather(int k, int maxRow) {
    
            int row = findFirst(
                    1,
                    0,
                    n - 1,
                    maxRow,
                    k
            );
    
            if (row == -1) {
                return new int[0];
            }
    
            /*
             * Seats in every row are always occupied
             * from left to right.
             *
             * Therefore:
             *
             * starting seat = m - remaining seats
             */
            long remaining = getRemaining(
                    1,
                    0,
                    n - 1,
                    row
            );
    
            int startSeat = (int)(m - remaining);
    
            remaining -= k;
    
            update(
                    1,
                    0,
                    n - 1,
                    row,
                    remaining
            );
    
            if (row == firstRow && remaining == 0) {
                moveFirstRow();
            }
    
            return new int[]{
                    row,
                    startSeat
            };
        }
    
        public boolean scatter(int k, int maxRow) {
    
            // Check total available seats
            long available = querySum(
                    1,
                    0,
                    n - 1,
                    firstRow,
                    maxRow
            );
    
            if (available < k) {
                return false;
            }
    
            /*
             * Allocate from the smallest row number.
             */
            while (k > 0) {
    
                long remaining = getRemaining(
                        1,
                        0,
                        n - 1,
                        firstRow
                );
    
                long take = Math.min(
                        remaining,
                        (long) k
                );
    
                remaining -= take;
                k -= take;
    
                update(
                        1,
                        0,
                        n - 1,
                        firstRow,
                        remaining
                );
    
                if (remaining == 0) {
                    firstRow++;
                }
            }
    
            return true;
        }
    
        // Get remaining seats in one row
        private long getRemaining(int node, int l, int r,
                                  int index) {
    
            if (l == r) {
                return sumTree[node];
            }
    
            int mid = l + (r - l) / 2;
    
            if (index <= mid) {
                return getRemaining(
                        node * 2,
                        l,
                        mid,
                        index
                );
            }
    
            return getRemaining(
                    node * 2 + 1,
                    mid + 1,
                    r,
                    index
            );
        }
    
        private void moveFirstRow() {
            while (firstRow < n) {
    
                long seats = getRemaining(
                        1,
                        0,
                        n - 1,
                        firstRow
                );
    
                if (seats > 0) {
                    break;
                }
    
                firstRow++;
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2286_BookingConcertTicketsInGroups_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2286_booking_concert_tickets_in_groups/java/Solution2286_BookingConcertTicketsInGroups_Approach1Test.java)
- [`Solution2286_BookingConcertTicketsInGroups_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2286_booking_concert_tickets_in_groups/java/Solution2286_BookingConcertTicketsInGroups_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
