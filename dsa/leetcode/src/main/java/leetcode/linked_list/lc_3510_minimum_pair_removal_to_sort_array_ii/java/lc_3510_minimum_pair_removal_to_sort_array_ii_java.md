<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #3510 — Minimum Pair Removal to Sort Array II

### *Linked Lists · Array, Hash Table, Linked List, Heap (Priority Queue), Simulation, Doubly-Linked List, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3510** | 🔴 Hard | Array, Hash Table, Linked List, Heap (Priority Queue), Simulation, Doubly-Linked List, Ordered Set | [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach1.java`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach1.java) · [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach2.java`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach2.java) · [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach3.java`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums`, you can perform the following operation any number of times:

  * Select the **adjacent** pair with the **minimum** sum in `nums`. If multiple such pairs exist, choose the leftmost one.
  * Replace the pair with their sum.



Return the **minimum number of operations** needed to make the array **non-decreasing**.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous element (if it exists).

**Example 1:**

**Input:** nums = [5,2,3,1]

**Output:** 2

**Explanation:**

  * The pair `(3,1)` has the minimum sum of 4. After replacement, `nums = [5,2,4]`.
  * The pair `(2,4)` has the minimum sum of 6. After replacement, `nums = [5,6]`.



The array `nums` became non-decreasing in two operations.

**Example 2:**

**Input:** nums = [1,2,2]

**Output:** 0

**Explanation:**

The array `nums` is already sorted.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach1.java`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach1.java)

```java
import java.util.*;

class Node {

    long value;
    int left;
    Node prev;
    Node next;

    Node(int value, int left) {
        this.value = value;
        this.left = left;
    }
}

class PQItem implements Comparable<PQItem> {

    Node first;
    Node second;
    long cost;

    PQItem(Node first, Node second, long cost) {
        this.first = first;
        this.second = second;
        this.cost = cost;
    }

    @Override
    public int compareTo(PQItem other) {
        if (this.cost == other.cost) {
            return this.first.left - other.first.left;
        }
        return this.cost < other.cost ? -1 : 1;
    }
}

public class Solution3510_MinimumPairRemovalToSortArrayIi_Approach1 {

    public int minimumPairRemoval(int[] nums) {
        PriorityQueue<PQItem> pq = new PriorityQueue<>();
        boolean[] merged = new boolean[nums.length];

        int decreaseCount = 0;
        int count = 0;
        Node head = new Node(nums[0], 0);
        Node current = head;

        for (int i = 1; i < nums.length; i++) {
            Node newNode = new Node(nums[i], i);
            current.next = newNode;
            newNode.prev = current;
            pq.offer(
                new PQItem(current, newNode, current.value + newNode.value)
            );
            if (nums[i - 1] > nums[i]) {
                decreaseCount++;
            }
            current = newNode;
        }

        while (decreaseCount > 0) {
            PQItem item = pq.poll();
            Node first = item.first;
            Node second = item.second;
            long cost = item.cost;

            if (
                merged[first.left] ||
                merged[second.left] ||
                first.value + second.value != cost
            ) {
                continue;
            }
            count++;
            if (first.value > second.value) {
                decreaseCount--;
            }

            Node prevNode = first.prev;
            Node nextNode = second.next;
            first.next = nextNode;
            if (nextNode != null) {
                nextNode.prev = first;
            }

            if (prevNode != null) {
                if (prevNode.value > first.value && prevNode.value <= cost) {
                    decreaseCount--;
                } else if (
                    prevNode.value <= first.value && prevNode.value > cost
                ) {
                    decreaseCount++;
                }

                pq.offer(new PQItem(prevNode, first, prevNode.value + cost));
            }

            if (nextNode != null) {
                if (second.value > nextNode.value && cost <= nextNode.value) {
                    decreaseCount--;
                } else if (
                    second.value <= nextNode.value && cost > nextNode.value
                ) {
                    decreaseCount++;
                }

                pq.offer(new PQItem(first, nextNode, cost + nextNode.value));
            }

            first.value = cost;
            merged[second.left] = true;
        }

        return count;
    }
}
```

### 💡 Approach 2: Tired of Scrolling Solutions? Read This One Last Time 😎 — [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach2.java`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach2.java)

#### 📝 Explanation

**💎This is a Classic Greedy + Linked List + Ordered Set Problem**

**🧩 Overview**

**😎 Think Like**

**☝️ Lets Visualise**

  ---
**Algorithm (Greedy Merge + Ordered Set Optimization)**

  Each element is represented as a **Segment node** with links to
  its left and right neighbors, forming a doubly linked list.
  For every adjacent pair, we compute a **merge cost**
  (current.value + right.value).

  We maintain all mergeable segments inside a **TreeSet (min-heap behavior)**,
  ordered by merge cost. This guarantees we always choose the **cheapest merge**
  first, minimizing future violations.

  A counter `violations` tracks how many adjacent pairs break the
  non-decreasing rule. Each merge carefully updates this count by
  inspecting only affected neighbors, avoiding full scans.

  Once `violations == 0`, the array is guaranteed to be valid,
  and the number of performed merges is the answer.

**⏱ Complexity Analysis**

Time Complexity: O(N log N)
Space Complexity: O(N)

---

Even **Iron Man** failed hundreds of times before building the suit.
Keep solving — one day your **bugs** become your superpower 💪

If this solution saved even **10 minutes** of your day — please connect with me on **LinkedIn** 🤝

**Instagram** : anupsingh5831

🔥 Let’s grow together!

_Explanation source: [original post](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/solutions/7516527/)_

```java
import java.util.*;

public class Solution3510_MinimumPairRemovalToSortArrayIi_Approach2 {

    private static class Segment implements Comparable<Segment> {
        int index;
        long value;
        long mergeCost;
        Segment left;
        Segment right;

        Segment(int idx, long val) {
            index = idx;
            value = val;
        }

        @Override
        public int compareTo(Segment o) {
            if (right == null || o.right == null) {
                return right == null ? 1 : -1;
            }
            long diff = mergeCost - o.mergeCost;
            if (diff != 0) return diff < 0 ? -1 : 1;
            return index - o.index;
        }
    }

    public int minimumPairRemoval(int[] nums) {
        TreeSet<Segment> heap = new TreeSet<>();
        int violations = 0;

        Segment current = null;

        for (int i = 0; i < nums.length; i++) {
            Segment node = new Segment(i, nums[i]);

            if (current != null) {
                if (node.value < current.value) violations++;

                current.right = node;
                node.left = current;

                current.mergeCost = current.value + node.value;
                heap.add(current);
            }
            current = node;
        }

        heap.add(current);

        int operations = 0;

        while (violations > 0) {
            operations++;

            Segment best = heap.pollFirst();
            Segment next = best.right;

            if (next.value < best.value) violations--;

            best.value += next.value;
            best.mergeCost = best.value + (next.right != null ? next.right.value : 0);

            best.right = next.right;
            if (next.right != null) {
                if (next.right.value < next.value) violations--;
                next.right.left = best;
                if (best.value > next.right.value) violations++;
            }

            heap.remove(next);
            heap.add(best);

            Segment prev = best.left;
            if (prev != null) {
                heap.remove(prev);

                if (prev.value > prev.mergeCost - prev.value) violations--;
                if (prev.value > best.value) violations++;

                prev.mergeCost = prev.value + best.value;
                prev.right = best;

                heap.add(prev);
            }
        }

        return operations;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach3.java`](./Solution3510_MinimumPairRemovalToSortArrayIi_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have an array of numbers, and we can repeatedly merge the two adjacent numbers with the smallest sum (choosing the leftmost if there are ties) into their sum, until the entire array becomes non-decreasing. We need to find the minimum number of such operations required.

---

We maintain a priority queue that always gives us the pair with the smallest sum (and leftmost in case of ties). But there's a catch: after we merge a pair, the pairs that involved the merged elements become invalid. So we need a way to efficiently update our priority queue and track the current state of the array.

That's where the magic of **lazy deletion** comes in. We don't immediately remove invalid pairs from the priority queue — instead, we check if a pair is still valid when we take it out. This avoids the expensive operation of removing arbitrary elements from a priority queue.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Step-by-step simulation:**
1. Pairs: (5,2)=7, (2,3)=5, (3,1)=4 ← Smallest sum
2. Merge (3,1) into 4 → Array becomes [5, 2, 4]
3. Now pairs: (5,2)=7, (2,4)=6 ← Smallest sum
4. Merge (2,4) into 6 → Array becomes [5, 6]
5. Array [5, 6] is now non-decreasing

**Answer:** 2 operations

**💠 **Example 2**

**Analysis:**
- The array is already non-decreasing (1 ≤ 2 ≤ 2)
- No operations needed

**Answer:** 0

**💠 **Example 3**

**Analysis:**
- This is a more complex case with negative numbers
- The greedy algorithm finds the optimal sequence of 9 merges
- **Answer:** 9

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION AND BASIC CHECKS</span>**

**What's happening here:**
- If the array has 0 or 1 element, it's trivially sorted → 0 operations
- We check each adjacent pair: if `nums[i] < nums[i-1]`, the array isn't sorted
- If it's already sorted, we can return immediately with 0 operations

**Why this matters:** This early exit saves time. No point running the algorithm if the array is already sorted.

---

**<span style="color:#1E90FF">STEP 2: SETTING UP DATA STRUCTURES</span>**

**What's happening here:**
- We copy the input array into a `long[]` array because sums might overflow `int`
- We create a `removed[]` array to track which elements have been merged (and thus removed)

**The long vs int issue:** When we merge two numbers, their sum could be up to 2 × 10⁹, which fits in an `int`, but after multiple merges, sums could exceed 2³¹. Using `long` prevents overflow.

---

**<span style="color:#1E90FF">STEP 3: CREATING THE PRIORITY QUEUE</span>**

**What's happening here:**
- We create a priority queue that stores pairs (sum, left_index)
- The comparator first compares by sum (smaller sum comes first)
- If sums are equal, it compares by left index (smaller index comes first)

**This is exactly what the problem asks for:** "Select the adjacent pair with the minimum sum in nums. If multiple such pairs exist, choose the leftmost one."

---

**<span style="color:#1E90FF">STEP 4: COUNTING INITIALLY SORTED PAIRS</span>**

**What's happening here:**
- We add all initial adjacent pairs to the priority queue
- We count how many adjacent pairs are already in non-decreasing order (arr[i] ≥ arr[i-1])
- If all n-1 pairs are sorted, the whole array is sorted → return 0

**The sorted_pairs trick:** Instead of checking the entire array after each merge (which would be O(n)), we maintain a count of sorted adjacent pairs. When this count equals `remaining - 1` (where `remaining` is the current array length), we know the array is sorted.

---

**<span style="color:#1E90FF">STEP 5: LINKED LIST STRUCTURE USING ARRAYS</span>**

**What's happening here:**
- We create two arrays `prev[]` and `next[]` to simulate a doubly linked list
- `prev[i]` stores the index of the element before position `i`
- `next[i]` stores the index of the element after position `i`
- This allows us to quickly find neighbors after elements are removed

**Why arrays instead of objects?** This is a performance optimization. Using arrays of integers is faster than creating Node objects with pointers, especially for large n (up to 10⁵).

---

**<span style="color:#1E90FF">STEP 6: MAIN LOOP - PROCESSING MERGES</span>**

**What's happening here:**
- We take the pair with minimum sum from the priority queue
- We check if it's still valid using **lazy deletion**:
  1. Is `right` a valid index? (not beyond array bounds)
  2. Have either `left` or `right` been removed?
  3. Does the actual sum still match the stored sum? (important because `arr[left]` may have changed)

**Lazy deletion is key:** We don't remove invalid pairs from the priority queue immediately (which would be expensive). Instead, we skip them when we take them out. This makes the algorithm efficient.

---

**<span style="color:#1E90FF">STEP 7: ADJUSTING SORTED_PAIRS COUNT</span>**

**What's happening here:**
- We get the neighbors: `pre` (element before `left`) and `nxt` (element after `right`)
- We decrease `sorted_pairs` for three relationships that will be destroyed:
  1. Between `left` and `right` (they're being merged)
  2. Between `pre` and `left` (if `pre` exists)
  3. Between `right` and `nxt` (if `nxt` exists)

**Why adjust before merging?** These pairs are about to disappear or change, so we remove their contribution from our sorted count.

---

**<span style="color:#1E90FF">STEP 8: PERFORMING THE MERGE</span>**

**What's happening here:**
- We replace `arr[left]` with the sum of the pair
- We mark `right` as removed
- We decrease the count of remaining elements
- We count this as one operation

**Note:** We don't physically remove elements from the array (that would be O(n)). Instead, we mark them as removed and update the linked list structure.

---

**<span style="color:#1E90FF">STEP 9: UPDATING THE LINKED LIST LINKS</span>**

**What's happening here:**
- If there's a left neighbor (`pre`), we:
  1. Create a new pair between `pre` and the merged element
  2. Add it to the priority queue
  3. If `pre ≤ merged_element`, increment `sorted_pairs`
  4. Update the linked list: `pre.next = left`, `left.prev = pre`

- If there's a right neighbor (`nxt`), we:
  1. Update the linked list: `nxt.prev = left`, `left.next = nxt`
  2. Create a new pair between the merged element and `nxt`
  3. Add it to the priority queue
  4. If `merged_element ≤ nxt`, increment `sorted_pairs`

**This is where the magic happens:** By updating the linked list and adding new pairs to the priority queue, we maintain the correct state for the next iteration.

---

**<span style="color:#1E90FF">STEP 10: CHECKING IF WE'RE DONE</span>**

**What's happening here:**
- After each merge, we check if the array is now sorted
- An array of length `remaining` has `remaining - 1` adjacent pairs
- If all these pairs are sorted (`sorted_pairs == remaining - 1`), the array is non-decreasing
- We return the number of operations performed

**Why check here?** We could check at the beginning of each loop iteration (and we do with the initial check), but checking here allows us to terminate as soon as we achieve a sorted array, even if there are still pairs in the priority queue.

---

**<span style="color:#1E90FF">THE PAIR HELPER CLASS</span>**

**What's happening here:**
- Simple class to store a pair's sum and the index of its left element
- The priority queue uses this to compare pairs

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/solutions/7518085/)_

```java
import java.util.*;

public class Solution3510_MinimumPairRemovalToSortArrayIi_Approach3 {
    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        if (n <= 1) return 0;
        
        // → First, check if the array is already sorted
        boolean already_sorted = true;
        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[i - 1]) {
                already_sorted = false;
                break;
            }
        }
        if (already_sorted) return 0;
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3510_minimum_pair_removal_to_sort_array_ii/java/Solution3510_MinimumPairRemovalToSortArrayIi_Approach1Test.java)
- [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3510_minimum_pair_removal_to_sort_array_ii/java/Solution3510_MinimumPairRemovalToSortArrayIi_Approach2Test.java)
- [`Solution3510_MinimumPairRemovalToSortArrayIi_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3510_minimum_pair_removal_to_sort_array_ii/java/Solution3510_MinimumPairRemovalToSortArrayIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
