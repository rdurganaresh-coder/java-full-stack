<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1803 — Count Pairs With XOR in a Range

### *Trees & Tries · Array, Bit Manipulation, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1803** | 🔴 Hard | Array, Bit Manipulation, Trie | [`Solution1803_CountPairsWithXorInARange.java`](./Solution1803_CountPairsWithXorInARange.java) | [Open Problem](https://leetcode.com/problems/count-pairs-with-xor-in-a-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **(0-indexed)** integer array `nums` and two integers `low` and `high`, return _the number of**nice pairs**_.

A **nice pair** is a pair `(i, j)` where `0 <= i < j < nums.length` and `low <= (nums[i] XOR nums[j]) <= high`.

**Example 1:**
    
    
    **Input:** nums = [1,4,2,7], low = 2, high = 6
    **Output:** 6
    **Explanation:** All nice pairs (i, j) are as follows:
        - (0, 1): nums[0] XOR nums[1] = 5 
        - (0, 2): nums[0] XOR nums[2] = 3
        - (0, 3): nums[0] XOR nums[3] = 6
        - (1, 2): nums[1] XOR nums[2] = 6
        - (1, 3): nums[1] XOR nums[3] = 3
        - (2, 3): nums[2] XOR nums[3] = 5
    

**Example 2:**
    
    
    **Input:** nums = [9,8,4,2,1], low = 5, high = 14
    **Output:** 8
    **Explanation:** All nice pairs (i, j) are as follows:
    ​​​​​    - (0, 2): nums[0] XOR nums[2] = 13
        - (0, 3): nums[0] XOR nums[3] = 11
        - (0, 4): nums[0] XOR nums[4] = 8
        - (1, 2): nums[1] XOR nums[2] = 12
        - (1, 3): nums[1] XOR nums[3] = 10
        - (1, 4): nums[1] XOR nums[4] = 9
        - (2, 3): nums[2] XOR nums[3] = 6
        - (2, 4): nums[2] XOR nums[4] = 5

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i] <= 2 * 10^4`
  * `1 <= low <= high <= 2 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Trie Approach — [`Solution1803_CountPairsWithXorInARange.java`](./Solution1803_CountPairsWithXorInARange.java)

#### 📝 Explanation

**LeetCode 1803 — Count Pairs With XOR in a Range**

> **Goal:** Learn how to derive the Binary Trie solution for LeetCode 1803 from first principles instead of memorizing the code.

---

**Learning Path**

---

**1. Problem Statement**

Given a **0-indexed integer array** `nums` and two integers `low` and `high`, return the number of pairs `(i, j)` such that:

and:

A pair satisfying this condition is called a **nice pair**.

**Example**

The valid pairs are:

| Pair | Values | Binary | XOR | Valid? |
|---|---|---|---:|---|
| `(0,1)` | `1,4` | `0001 ^ 0100` | `5` | ✅ |
| `(0,2)` | `1,2` | `0001 ^ 0010` | `3` | ✅ |
| `(0,3)` | `1,7` | `0001 ^ 0111` | `6` | ✅ |
| `(1,2)` | `4,2` | `0100 ^ 0010` | `6` | ✅ |
| `(1,3)` | `4,7` | `0100 ^ 0111` | `3` | ✅ |
| `(2,3)` | `2,7` | `0010 ^ 0111` | `5` | ✅ |

All six possible pairs are valid, so:

---

**2. What Does the Problem Really Ask?**

For every current number, we want to find **previous numbers** whose XOR with the current number lies inside the range.

For a current number `nums[i]`, we need previous `nums[j]` satisfying:

The important idea is:

> **We do not need to compare every number with every other number if we process the array from left to right.**

Consider:

When processing:

there are no previous numbers.

previous numbers:

So we only compare:

When:

previous numbers are:

So we compare:

And so on.

**Why does this count every pair exactly once?**

Take any pair:

where:

When we process index `j`, index `i` is already in the data structure.

Therefore the pair is counted exactly when the **later index** is processed.

It is never counted again.

---

**3. Duplicates**

Duplicates are extremely important.

Consider:

We have:

Therefore:

So:

which is inside:

But there are **two occurrences of `8`**.

Therefore:

Both are different pairs.

> **Same value does not mean same array element.**

So the Trie must store **occurrence counts**, not just whether a value exists.

This becomes especially important when we optimize the Trie and start counting entire subtrees at once.

---

**4. Brute Force**

The most straightforward solution is to try every pair.

**Complexity**

There are approximately:

pairs.

Therefore:

The constraint is:

So in the worst case:

That means hundreds of millions of pair checks.

> **We need a way to search many possible partners without explicitly checking every pair.**

---

**5. Recall LeetCode 421**

LeetCode 421 asks for the maximum XOR pair.

A useful idea from that problem is:

> Represent every number as a sequence of bits and store those bits in a **Binary Trie**.

For example:

A Binary Trie has two children at every level:

So the number becomes a path through the Trie.

---

**6. Binary Trie**

Suppose we insert:

We start from the most significant bit.

Conceptually:

Now insert:

The first three bits are the same:

So they share the prefix:

If we also insert:

we get:

The important point is:

> Every root-to-leaf path represents a binary number.

Because each level represents one bit, Trie traversal allows us to reason about XOR **one bit at a time**.

---

**7. Why MSB → LSB?**

This is one of the most important ideas in the problem.

We process bits:

For 15-bit numbers:

Why?

Because higher bits have greater numerical significance.

For example:

Even though:

contains three `1`s and:

contains only one `1`, the first number is larger.

The highest differing bit decides the numerical comparison.

**First differing bit rule**

Consider:

Compare from left to right:

The first three bits are equal.

At the next bit:

Therefore:

We do not need to inspect the remaining bits to know that.

> **The first differing bit from the MSB determines which number is larger.**

This is exactly what makes the optimized XOR-range search possible.

---

**Why LSB-first is unsafe**

Suppose we compare:

If we start from the LSB:

We might see differences in lower bits first, but those bits do not determine the final numerical relationship.

The MSB eventually dominates them.

For example:

The highest bit immediately tells us:

Therefore, if our algorithm wants to decide whether a partial XOR is already:

or:

we need to process the highest-value bit first.

> **MSB-first turns a numerical comparison into a prefix comparison.**

That is the central connection between binary numbers and Trie pruning.

---

**8. First Trie Approach**

Before reaching the optimized solution, let's build a more direct Trie solution.

For every number:

1. The Trie contains previous numbers.
2. Search the Trie for numbers whose XOR with the current number lies in `[low, high]`.
3. Add the number of matches.
4. Insert the current number.

The processing should conceptually be:

This order is important.

If we insert the current number **before** querying, it can match with itself and violate:

**Trie contents over time**

For:

the correct processing is:

Therefore every query only sees earlier elements.

---

**9. First DFS Approach**

Suppose:

and:

At every bit, we have two possible Trie branches.

Let:

There are two possibilities for the number stored in the Trie.

**Same bit**

If the Trie number has:

then:

So this bit contributes:

to the XOR.

**Opposite bit**

If the Trie number has:

then:

So this bit contributes:

to the XOR.

Therefore the first DFS can maintain:

and when taking the opposite branch:

because all bits processed so far are more significant than all future bits.

A conceptual function is:

**Parameters**

| Parameter | Meaning |
|---|---|
| `current` | Current Trie node |
| `num` | Current array number |
| `level` | Bit position being processed |
| `xor` | XOR value formed by already processed bits |
| `low` | Lower bound |
| `high` | Upper bound |

At the end:

---

**10. Why HIGH Enables Pruning**

Suppose the current XOR prefix has already accumulated:

and:

Then this branch is already invalid.

More generally, suppose we are considering an opposite bit at level `k`.

Choosing it adds:

to the XOR.

If:

then this branch can be pruned.

Why?

Because every remaining bit is **less significant** than bit `k`.

Those lower bits can only add a non-negative amount.

They can never reduce the XOR value.

So once:

the branch can never become valid again.

**Example**

Suppose:

and the current prefix has become:

Already:

Any continuation such as:

will still be greater than `high`.

So we stop.

> **Once an MSB-first prefix exceeds HIGH, the entire subtree is invalid.**

---

**11. Why LOW Is Different**

The lower bound behaves differently.

Suppose:

and our current XOR prefix is:

At this point, the XOR is smaller than the corresponding prefix of `low`.

But that does not mean every continuation is invalid in the same way as the `> high` case.

The remaining lower bits may change the exact value.

For example:

The current prefix is smaller, and the final number is indeed below `low`.

But the important point is that the decision is made using the **first differing significant bit**.

For range checking directly, we need to carefully maintain whether our prefix is:

or:

or:

This makes direct `[low, high]` traversal more complicated.

> **The clean solution is to avoid maintaining both lower-bound and upper-bound state simultaneously.**

Instead, we transform the range problem into two prefix-count problems.

---

**12. Limitation of the First Approach**

The first DFS is better than brute force because it uses the Trie structure.

But it still has a problem.

A Trie has only:

levels.

However, a range-search DFS can branch into many different Trie nodes.

If the search does not find an opportunity to prune, it can explore a large portion of the Trie.

For example:

The Trie contains:

nodes.

The problem is not the depth.

The problem is that a range query may visit many of those nodes.

The first approach does not have a strong mechanism for saying:

> "This entire subtree is valid. Count it immediately."

Instead, it may continue toward individual leaves.

This motivates the main optimization.

---

**13. The Key Transformation**

The original condition is:

We can rewrite it as:

minus:

Therefore:

**Number-line view**

Therefore:

This is the key simplification.

Now we only need to solve one problem:

> **For a given `limit`, how many previous numbers produce `num XOR previous <= limit`?**

---

**14. Count XOR <= LIMIT**

This is the central idea.

Suppose:

and we are comparing:

against:

We process bits from:

At each level we know:

We choose a Trie bit.

Remember:

because choosing `requiredBit` produces:

while choosing:

produces:

There are exactly four cases.

---

**Case 1: XOR bit = 1, LIMIT bit = 0**

Example:

At this position:

Therefore the XOR prefix is already greater than the limit.

Because we process from MSB to LSB, no lower bits can fix this.

So:

---

**Case 2: XOR bit = 1, LIMIT bit = 1**

Example:

The prefixes are still equal.

We need to inspect the next bit.

So:

---

**Case 3: XOR bit = 0, LIMIT bit = 1**

Example:

At this position:

Therefore the XOR is now **strictly smaller** than the limit.

Once this happens, all remaining lower bits can be anything.

No possible lower-bit combination can make the number exceed the limit because the first differing bit already made the XOR smaller.

Therefore:

We do not need to visit its descendants.

We can simply add:

---

**Case 4: XOR bit = 0, LIMIT bit = 0**

The prefixes remain equal:

So we must continue comparing lower bits.

Therefore:

---

**Decision Table**

| XOR bit | Limit bit | Relationship at first differing bit | Action |
|---:|---:|---|---|
| `1` | `0` | XOR becomes greater | **Prune** |
| `1` | `1` | Still equal | **Recurse** |
| `0` | `1` | XOR becomes smaller | **Count entire subtree** |
| `0` | `0` | Still equal | **Recurse** |

This table is the heart of the optimized solution.

---

**15. Why Same-Bit Branch Can Count the Entire Subtree**

This is the most important optimization.

Suppose the limit prefix is:

and the XOR prefix becomes:

Compare:

The first differing bit is:

Therefore, regardless of what happens later, the XOR remains smaller.

All possible continuations are valid:

Every one of them is smaller than numbers beginning with:

For example:

Therefore:

So instead of:

we do:

This is the major performance improvement.

> **MSB-first comparison lets us know that an entire subtree is valid after the first decisive bit.**

---

**16. Trie Node Count**

A normal Trie implementation might only care about whether a word ends at a leaf.

That is not enough here.

We want to count an entire subtree.

Therefore every node needs:

The meaning is:

> **`count` = number of inserted array elements whose binary path passes through this node.**

---

**Example**

Suppose we insert:

At the beginning:

All three numbers begin with `1`.

Therefore:

Then:

share:

while:

goes through:

Conceptually:

The exact placement of the final leaf is not important for the optimization.

What matters is:

tells us how many inserted values are underneath that node.

Therefore:

is exactly the number of values in that entire subtree.

---

**Duplicates are automatically handled**

Suppose `8` is inserted twice.

Its path receives two increments.

Therefore the relevant nodes contain counts reflecting:

not just:

So if a subtree contains:

then:

and:

correctly counts both array elements.

---

**17. Full Optimized Algorithm**

For every number `num`:

**Step 1**

Count previous numbers satisfying:

**Step 2**

Count previous numbers satisfying:

**Step 3**

The difference gives:

So:

**Step 4**

Add the current number to the Trie.

The correct order is:

This guarantees that only previous array elements are considered.

---

**18. Full Java Implementation**

There are two important corrections to the supplied implementation:

1. **Query must happen before insertion** to maintain `i < j` and prevent self-pairs.
2. `low - 1` can be `-1`. Since XOR is never negative, `count(XOR <= -1)` must return `0`.

---

**19. Code Walkthrough**

**19.1 Main function**

We process one number at a time.

The Trie contains only numbers that appeared **before** this `num`.

---

**19.2 Count XOR <= high**

This asks:

> How many previous numbers `x` satisfy `num XOR x <= high`?

---

**19.3 Count XOR <= low - 1**

This asks:

> How many previous numbers `x` satisfy `num XOR x <= low - 1`?

Those are exactly the XOR values that are too small.

---

**19.4 Difference**

Suppose:

Then:

previous numbers have XOR in:

---

**20. `insertNode()`**

Suppose we insert:

At every level we follow the appropriate bit.

When we enter a child:

means:

> One more array element now passes through this node.

Therefore the node count represents the size of the subtree in terms of **occurrences**.

---

**21. `findPairs()`**

The important variables are:

**`numBit`**

The current bit of the number we are querying.

Example:

At a particular level:

or:

---

**`requiredBit`**

We want to know which Trie bit produces:

If:

then:

so:

If:

then:

so:

Therefore:

---

**`limitBit`**

This is the current bit of the limit.

We compare:

against:

bit by bit from MSB to LSB.

---

**22. Required-Bit Branch**

Choosing this branch creates:

Now there are two cases.

**`limitBit == 0`**

Therefore:

The branch is invalid.

So:

This is pruning.

---

**`limitBit == 1`**

The prefixes are still equal.

Therefore we need to inspect lower bits:

---

**23. Same-Bit Branch**

Choosing the same bit gives:

So:

Again there are two cases.

---

**`limitBit == 1`**

We get:

Therefore:

This is decisive.

Every possible lower-bit combination is valid.

So:

This is the major optimization.

---

**`limitBit == 0`**

We get:

The prefixes are still equal.

So we continue:

---

**24. Duplicate Walkthrough**

Consider:

Process:

The Trie is empty.

Now:

Process:

Query previous values:

So this contributes:

Then insert `8`.

Now the Trie contains:

Later we reach the second `8`.

At this point the Trie contains:

The second `8` is a separate array occurrence.

The pair:

is found because:

The Trie counts occurrences rather than distinct values, so duplicate values are handled naturally.

---

**25. Why the Original Supplied Ordering Must Be Corrected**

A tempting implementation is:

But this is wrong for this problem.

Suppose:

If we insert `5` first and then query:

we have effectively considered:

But the problem requires:

Therefore the correct invariant is:

> **Before querying `nums[i]`, the Trie contains exactly `nums[0 ... i-1]`.**

So:

not:

This is also how we guarantee that duplicates are counted correctly without counting the current element against itself.

---

**26. Why `low - 1` Needs Care**

The transformation is:

Suppose:

Then:

But XOR values can never be negative.

Therefore:

The implementation should explicitly handle:

Without this check, Java's right shift of a negative integer uses sign extension, and the bit-level limit logic would not represent the intended mathematical comparison.

---

**27. Common Mistakes**

**27.1 Using an LSB-first Trie**

Wrong idea:

Why?

Because numerical comparison is determined by the highest differing bit.

Use:

---

**27.2 Inserting before querying**

Wrong:

This allows:

and violates the pair condition.

Correct:

---

**27.3 Not storing counts**

If duplicate values exist, a boolean Trie cannot distinguish:

from:

We need:

---

**27.4 Counting only leaf nodes**

The optimization requires:

because sometimes an entire subtree is valid.

If counts only exist at leaves, we cannot count the subtree in O(1).

---

**27.5 Forgetting `low - 1`**

The desired range:

becomes:

not:

The latter is mathematically equivalent, but the Trie function is designed as a `<= limit` function, so `low - 1` is the natural form.

---

**27.6 Counting a subtree too early**

If:

then the XOR prefix is smaller, so we can count the entire subtree.

But if:

the prefixes are still equal.

We **cannot** count the entire subtree yet.

We must recurse.

---

**27.7 Pruning the wrong branch**

The branch:

is invalid.

But:

is not invalid.

Those prefixes are equal, so we must continue.

---

**27.8 Confusing `numBit` with XOR bit**

`numBit` is the bit from the query number.

The XOR bit depends on **both** numbers.

---

**27.9 Double counting pairs**

If we query every number against the entire Trie containing all numbers, a pair could be counted twice.

Use the invariant:

Then each pair is counted exactly once.

---

**27.10 Ignoring duplicates**

Do not treat the Trie as a set.

The array is a collection of indexed elements.

Two equal values at different indices create different pairs.

---

**28. Complexity**

Let:

For this problem, numbers fit within 15 bits, so we can use:

**Insertion**

Each number follows exactly `B` levels.

**One `count XOR <= limit` query**

At each level, we make a constant amount of work.

Because the algorithm can count an entire valid subtree immediately, it does not enumerate every leaf.

Therefore:

per query.

**All numbers**

For every number we perform two queries:

Each is:

and insertion is:

Therefore:

overall.

For fixed 15-bit integers:

is a constant.

So we can describe the runtime as:

with respect to `n`, while the more precise bound is:

or:

---

**Space**

Each inserted number contributes at most `B` Trie nodes.

Therefore:

space in the worst case.

For fixed `B = 15`:

with respect to the number of input elements.

---

**Comparison**

| Approach | Time | Space |
|---|---:|---:|
| Brute force | `O(n²)` | `O(1)` |
| First Trie DFS | Better than brute force in many cases, but can visit many Trie states per query | `O(nB)` |
| Optimized Trie | `O(nB)` | `O(nB)` |

For:

the difference between:

and:

is enormous.

---

**29. Final Decision Table**

At every Trie node:

Choosing:

produces:

Choosing:

produces:

Now compare against:

**Required-bit branch**

| Limit bit | Meaning | Action |
|---:|---|---|
| `0` | `1 > 0` → XOR prefix too large | **PRUNE** |
| `1` | `1 == 1` → still equal | **RECURSE** |

**Same-bit branch**

| Limit bit | Meaning | Action |
|---:|---|---|
| `1` | `0 < 1` → XOR prefix already smaller | **ADD `child.count`** |
| `0` | `0 == 0` → still equal | **RECURSE** |

The entire algorithm can therefore be remembered as:

---

**30. Final Mental Model**

The solution is easier to derive if you remember these points rather than memorizing the code.

**1. We are counting pairs**

For each current number:

whose XOR is inside the range.

---

**2. Previous-only Trie prevents double counting**

Before processing `nums[i]`:

Therefore every pair `(i, j)` with `i < j` is counted exactly once.

---

**3. Duplicates are occurrences**

Two equal values at different indices are different array elements.

Therefore Trie nodes store:

---

**4. XOR is decided bit by bit**

For each bit:

---

**5. We process MSB → LSB**

Higher bits have greater numerical significance.

Therefore the first differing bit determines whether one binary number is greater or smaller.

---

**6. Direct range checking is harder**

Trying to maintain:

directly creates lower-bound and upper-bound state.

Instead transform:

into:

---

**7. `count(XOR <= limit)` is a prefix comparison**

At every bit:

---

**8. Whole-subtree counting is the optimization**

Once:

the lower bits no longer matter.

Therefore we count all elements in that Trie subtree at once:

---

**9. The Trie turns pair searching into bit-prefix searching**

Instead of:

we do:

---

**10. The final derivation**

Start with:

Transform:

Then solve:

using:

That gives:

instead of:

---

**Final One-Line Mental Model**

> **Build a Binary Trie of previous numbers, process bits from MSB to LSB, count `XOR <= limit` using prefix comparison, count an entire subtree as soon as the XOR prefix becomes smaller than the limit, and obtain the required range with `count(high) - count(low - 1)`.**

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-with-xor-in-a-range/solutions/8480533/)_

```java
import java.util.*;

public class Solution1803_CountPairsWithXorInARange {
    public int countPairs(int[] nums, int low, int high) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {

                int xor = nums[i] ^ nums[j];

                if (xor >= low && xor <= high) {
                    count++;
                }
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1803_CountPairsWithXorInARangeTest.java`](../../../../../../test/java/leetcode/trees/lc_1803_count_pairs_with_xor_in_a_range/java/Solution1803_CountPairsWithXorInARangeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
