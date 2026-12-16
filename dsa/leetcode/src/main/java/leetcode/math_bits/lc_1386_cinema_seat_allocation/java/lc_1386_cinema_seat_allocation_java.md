<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1386 — Cinema Seat Allocation

### *Bit Manipulation & Math · Array, Hash Table, Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1386** | 🟡 Medium | Array, Hash Table, Greedy, Bit Manipulation | [`Solution1386_CinemaSeatAllocation_Approach1.java`](./Solution1386_CinemaSeatAllocation_Approach1.java) · [`Solution1386_CinemaSeatAllocation_Approach2.java`](./Solution1386_CinemaSeatAllocation_Approach2.java) · [`Solution1386_CinemaSeatAllocation_Approach3.java`](./Solution1386_CinemaSeatAllocation_Approach3.java) | [Open Problem](https://leetcode.com/problems/cinema-seat-allocation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

![](./images/lc_1386_cinema_seat_allocation_img1.png)

A cinema has `n` rows of seats, numbered from 1 to `n`. Each row has 10 seats, numbered from 1 to 10.

You are given a 2D integer array `reservedSeats`, where `reservedSeats[i] = [row_i, seat_i]` means that seat `seat_i` in row `row_i` is already reserved.

A four-person group must be assigned to four seats in the **same** row. The group can be seated in one of the following seat blocks:

  * seats `2, 3, 4, 5`
  * seats `4, 5, 6, 7`
  * seats `6, 7, 8, 9`



A block can be used only if **none** of its seats are reserved. Each seat can be assigned to **at most** one group.

Return an integer denoting the **maximum** number of four-person groups that can be assigned.

**Example 1:**

![](./images/lc_1386_cinema_seat_allocation_img2.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1386_CinemaSeatAllocation_Approach1.java`](./Solution1386_CinemaSeatAllocation_Approach1.java)

```java
import java.util.*;

public class Solution1386_CinemaSeatAllocation_Approach1 {

    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        int left = 0b11110000;
        int middle = 0b11000011;
        int right = 0b00001111;

        Map<Integer, Integer> occupied = new HashMap<Integer, Integer>();
        for (int[] seat : reservedSeats) {
            if (seat[1] >= 2 && seat[1] <= 9) {
                int origin = occupied.containsKey(seat[0])
                    ? occupied.get(seat[0])
                    : 0;
                int value = origin | (1 << (seat[1] - 2));
                occupied.put(seat[0], value);
            }
        }

        int ans = (n - occupied.size()) * 2;
        for (Map.Entry<Integer, Integer> entry : occupied.entrySet()) {
            int row = entry.getKey(),
                bitmask = entry.getValue();
            if (
                (bitmask | left) == left ||
                (bitmask | middle) == middle ||
                (bitmask | right) == right
            ) {
                ++ans;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: ✅Key Observation + Greedy | Step-by-Step Intuition + O(m log m)✨ — [`Solution1386_CinemaSeatAllocation_Approach2.java`](./Solution1386_CinemaSeatAllocation_Approach2.java)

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

```java
import java.util.*;

public class Solution1386_CinemaSeatAllocation_Approach2 {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {

        int l = 0, r = 0, prev = 0;
        int sz = reservedSeats.length;

        Arrays.sort(reservedSeats, (a, b) -> a[0] - b[0]);

        boolean[] isReserved = new boolean[11];
        int ans = 0;

        while (r < sz) {

            // Count rows with no reservations
            ans += 2 * (reservedSeats[r][0] - prev - 1);

            prev = reservedSeats[r][0];

            // Mark all reserved seats in the current row
            while (r < sz && reservedSeats[l][0] == reservedSeats[r][0]) {
                isReserved[reservedSeats[r][1]] = true;
                r++;
            }

            // Check the three possible groups
            boolean twoToFive = check(isReserved, 2, 5);
            boolean fourToSeven = check(isReserved, 4, 7);
            boolean sixToNine = check(isReserved, 6, 9);

            // Two non-overlapping groups
            if (twoToFive && sixToNine) {
                ans += 2;
            }
            // At least one group is available
            else if (twoToFive || fourToSeven || sixToNine) {
                ans++;
            }

            l = r;

            // Reset for the next row
            Arrays.fill(isReserved, false);
        }

        // Remaining rows are completely empty
        ans += 2 * (n - prev);

        return ans;
    }

    public boolean check(boolean[] b, int l, int r) {
        for (int i = l; i <= r; i++) {
            if (b[i]) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: Easy Solution for Beginner's✅| JAVA/C++/Python/JS | O(m) Time & O(m) Space — [`Solution1386_CinemaSeatAllocation_Approach3.java`](./Solution1386_CinemaSeatAllocation_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

There are only 3 possible positions for a family in each row:

- Group A → seats `2,3,4,5`
- Group B → seats `4,5,6,7`
- Group C → seats `6,7,8,9`

I first group the reserved seats by row using a `Map<Integer, List<Integer>>`.

For every row that has reserved seats, I check whether Group A, B, or C is possible.

If both Group A and Group C are possible, we can place **2 families** because they do not overlap.

Otherwise, if any one of A, B, or C is possible, we can place **1 family**.

Rows with no reserved seats can always fit **2 families**.

**🚀 Approach**

1. Store all reserved seats in a map:
   `row → list of reserved seats`.

2. Go through every row that has reserved seats.

3. For each row, assume all three groups are available:
   - `groupA = true`
   - `groupB = true`
   - `groupC = true`

4. Check every reserved seat:
   - If it is in `2-5`, Group A is unavailable.
   - If it is in `4-7`, Group B is unavailable.
   - If it is in `6-9`, Group C is unavailable.

5. Count families:
   - If `A && C` → add `2`.
   - Else if `A || B || C` → add `1`.
   - Otherwise → add `0`.

6. Finally, rows that are not present in the map have no reserved seats. Each such row can fit 2 families:
   `group += (n - count) * 2`.

**⏱️ Complexity**

- **Time complexity:** `O(m)`, where `m` is the number of reserved seats.
- **Space complexity:** `O(m)` for storing the reserved seats in the map.

_Explanation source: [original post](https://leetcode.com/problems/cinema-seat-allocation/solutions/8470328/)_

```java
import java.util.*;

public class Solution1386_CinemaSeatAllocation_Approach3 {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int group = 0;
        int count = 0;
        boolean groupA = true;
        boolean groupB = true;
        boolean groupC = true;

        for(int[] seat : reservedSeats){
            if(!map.containsKey(seat[0])){
                map.put(seat[0], new ArrayList<>());
            }

            map.get(seat[0]).add(seat[1]);
        }

        for(int k : map.keySet()){
            groupA = true;
            groupB = true;
            groupC = true;
            count++;
            for(int v : map.get(k)){
                if(v == 2 || v == 3 || v == 4 || v == 5){
                    groupA = false;
                }
                if(v == 4 || v == 5 || v == 6 || v == 7){
                    groupB = false;
                }
                if(v == 6 || v == 7 || v == 8 || v == 9){
                    groupC = false;
                }
            }
            if(groupA && groupC){
                group += 2;
            } 
            else if(groupA || groupB || groupC){
                group++;
            }
        }

        group += (n - count) * 2;
        return group;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1386_CinemaSeatAllocation_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1386_cinema_seat_allocation/java/Solution1386_CinemaSeatAllocation_Approach1Test.java)
- [`Solution1386_CinemaSeatAllocation_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1386_cinema_seat_allocation/java/Solution1386_CinemaSeatAllocation_Approach2Test.java)
- [`Solution1386_CinemaSeatAllocation_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1386_cinema_seat_allocation/java/Solution1386_CinemaSeatAllocation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
