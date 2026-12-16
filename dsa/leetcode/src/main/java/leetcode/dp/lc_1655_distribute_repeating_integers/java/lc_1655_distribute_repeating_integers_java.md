<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1655 — Distribute Repeating Integers

### *Dynamic Programming · Array, Hash Table, Dynamic Programming, Backtracking, Bit Manipulation, Counting, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1655** | 🔴 Hard | Array, Hash Table, Dynamic Programming, Backtracking, Bit Manipulation, Counting, Bitmask | [`Solution1655_DistributeRepeatingIntegers_Approach1.java`](./Solution1655_DistributeRepeatingIntegers_Approach1.java) · [`Solution1655_DistributeRepeatingIntegers_Approach2.java`](./Solution1655_DistributeRepeatingIntegers_Approach2.java) · [`Solution1655_DistributeRepeatingIntegers_Approach3.java`](./Solution1655_DistributeRepeatingIntegers_Approach3.java) | [Open Problem](https://leetcode.com/problems/distribute-repeating-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `n` integers, `nums`, where there are at most `50` unique values in the array. You are also given an array of `m` customer order quantities, `quantity`, where `quantity[i]` is the amount of integers the `i^th` customer ordered. Determine if it is possible to distribute `nums` such that:

  * The `i^th` customer gets **exactly** `quantity[i]` integers,
  * The integers the `i^th` customer gets are **all equal** , and
  * Every customer is satisfied.



Return `true` _if it is possible to distribute_`nums` _according to the above conditions_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], quantity = [2]
    **Output:** false
    **Explanation:** The 0^th customer cannot be given two different integers.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,3], quantity = [2]
    **Output:** true
    **Explanation:** The 0^th customer is given [3,3]. The integers [1,2] are not used.
    

**Example 3:**
    
    
    **Input:** nums = [1,1,2,2], quantity = [2,2]
    **Output:** true
    **Explanation:** The 0^th customer is given [1,1], and the 1st customer is given [2,2].
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= 1000`
  * `m == quantity.length`
  * `1 <= m <= 10`
  * `1 <= quantity[i] <= 10^5`
  * There are at most `50` unique values in `nums`.

---

## ☕ Java Solutions

### 💡 Approach 1: 99% Beats || Easy & Simple JAVA Solution — [`Solution1655_DistributeRepeatingIntegers_Approach1.java`](./Solution1655_DistributeRepeatingIntegers_Approach1.java)

#### 📝 Explanation

**Complexity**

c = number of customers
u = number of unique numbers
Level 0 → u choices
Level 1 → u choices
Level 2 → u choices
…
Level c-1 → u choices
- Time complexity:$$O(u^c)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(u+c)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/distribute-repeating-integers/solutions/7466613/)_

```java
import java.util.*;

public class Solution1655_DistributeRepeatingIntegers_Approach1 {
    public boolean canDistribute(int[] nums, int[] quantity) {
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        int arr[] = new int[map.size()];
        int j=0;
        for(int i : map.values()){
            arr[j++] = i;
        }

        Arrays.sort(quantity);
        reverse(quantity);

        return helper(0,arr,quantity);

    }

    public boolean helper(int j,int arr[], int quantity[]){
        if(j>=quantity.length){
            return true;
        }

        HashSet<Integer>set = new HashSet<>();
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=quantity[j] && set.add(arr[i])){
                arr[i]-=quantity[j];
                if(helper(j+1,arr,quantity)){
                    return true;
                }
                arr[i]+=quantity[j];
            }
        }
        return false;
    }
    private void reverse(int[] a) {
        int l = 0, r = a.length - 1;
        while (l < r) {
            int t = a[l];
            a[l++] = a[r];
            a[r--] = t;
        }
    }
}
```

### 💡 Approach 2: Recursion + Backtracking — [`Solution1655_DistributeRepeatingIntegers_Approach2.java`](./Solution1655_DistributeRepeatingIntegers_Approach2.java)

#### 📝 Explanation

**LeetCode 1655: Distribute Repeating Integers**

**1. Problem Statement**

You are given:

- `nums`: an array of integers. It has **at most 50 unique values**.
- `quantity`: `quantity[i]` is how many integers customer `i` wants.

Rules:

- Customer `i` must get **exactly** `quantity[i]` integers.
- All integers given to one customer must be **equal** (the same value).
- Every customer must be satisfied.

Return `true` if this is possible, otherwise `false`.

**Constraints**

**Examples**

---

**2. Key Idea: Only the Counts Matter**

The actual values (1, 2, 3...) do not matter. Only **how many copies** of each value we have matters.

So think of each unique value as a **bucket** with some capacity:

- Each customer must take their whole order from **one bucket**.
- One bucket can serve **many customers** (as long as copies remain).

This is the same shape as LeetCode 1723 (assign jobs to workers):

| | 1723 | 1655 |
|---|---|---|
| Items | jobs | customers (orders) |
| Places | workers | buckets (unique values) |
| Rule | worker load `<= mid` | bucket remaining `>= order` |

---

**3. Array or HashMap for Frequencies?**

Both work. There are at most 50 unique values, so either is small.

- **Array indexed by value**: `frequencies[value] = count`. Simple and fast. Size is `max + 1` (up to 1001). Many slots stay `0`, but a bucket with `0` copies can never serve a customer (every order is at least 1), and our `HashSet` pruning (see below) checks all the zeros only once.
- **HashMap**: stores only values that exist. Cleaner, but slightly more code.
- **Compact array of counts only**: best for speed (at most 50 entries). Shown in the improved version in section 9.

In the code below we use an array indexed by value:

---

**4. First Idea: Try Everything (Backtracking)**

For each customer, try every bucket. If it fits, take the order from that bucket, go to the next customer, and then undo (backtrack).

1. Pick a customer.
2. Pick a bucket with `remaining >= order`.
3. Subtract the order from the bucket.
4. Recurse for the next customer.
5. Add the order back (backtrack) and try the next bucket.
6. If all customers are served, return `true`.

Worst case: `U` buckets and `m` customers gives about `U^m` paths. With `U = 50` and `m = 10` that is far too many, so we prune.

---

**5. Optimizations**

**Optimization 1: Only use a bucket that has enough copies**

If the bucket has fewer copies than the order, this choice is impossible. Skip it right away.

**Optimization 2: Skip buckets with the same remaining count**

Look at the current counts:

Bucket 0 and bucket 2 both have `3` copies left. Giving the next order to either one leads to the same situation:

These are the same, only the bucket names are swapped. The **value** of a bucket does not matter, only how many copies are left. So trying both is wasted work.

We use a `HashSet` to remember counts we already tried at this level:

Important points:

- The set stores the count **before** subtracting the order.
- A **new set is created in every recursive call**, because duplicates are removed separately at each level.
- All the empty (`0`) slots count as one single try, so the large array does not slow down the recursion much.

**Optimization 3: Serve the biggest orders first**

Big orders fit in very few buckets, so they fail fast if the answer is `false`. Small orders fit almost anywhere, so they are flexible and can wait.

Example:

- **Big first:** place `6` in the first bucket, leaving `[0, 2, 2]`. The three `1`s fit easily. Done quickly.
- **Small first:** the `1`s can go to many buckets in many ways. If a `1` goes into the bucket of size `6`, the order of `6` can never fit later. The code only finds that out after trying many combinations.

Big first exposes impossible choices early, so the search tree stays small. It does not change correctness, it only makes the search faster.

---

**6. Solution 1: Backtracking with Pruning**

---

**7. Dry Run**

Setup:

Call `idx = 1` (order 2):

- `i = 0`: count `0`, order does not fit.
- `i = 1`: count `2`, fits. Now `frequencies = [0, 0, 2]`.

Call `idx = 0` (order 2):

- `i = 0`: count `0`, does not fit.
- `i = 1`: count `0`, already in `visited`, skip.
- `i = 2`: count `2`, fits. Now `frequencies = [0, 0, 0]`.

Call `idx = -1`: return `true`.

---

**8. Can We Use DP? Yes, Memoization**

Many different paths can reach the **same situation**. If we solve that situation once and remember the answer, we never solve it again. This is top-down DP (memoization).

**What is the state?**

Two things describe the future completely:

- `idx`: which customers are still left (we always go in the same order, so `idx` tells us exactly who remains).
- `frequencies`: how many copies each bucket still has.

If two paths reach the same `idx` and the same `frequencies`, the rest of the work is identical, so the answer is identical.

So the key is:

**Why do paths repeat?**

Take buckets with counts `5` and `6`, and customers who each want `2`:

Both paths finish with the same remaining counts and the same next customer. We should solve that state only once.

**Solution 2: Backtracking + Memoization**

Is this correct? Yes. The key is built **before** the loop, and `frequencies` is always restored after each try, so the key matches the state at the start of the call.

---

**9. Two Small Improvements to the Memo**

**Improvement 1: Use only the real counts**

The array indexed by value has up to 1001 slots, mostly zeros. Building a string key from 1001 numbers on every call is slow. Instead, keep **only the counts** (at most 50 numbers).

**Improvement 2: Sort a copy of the counts for the key**

Remember: only the counts matter, not which value owns them. These two states are the same:

Example with buckets `[5, 6]` and two orders of `1`:

Different arrays, but the same future. If we sort a **copy** for the key, both become `[4, 5]` and share one memo entry. We sort a copy, not the real array, so the backtracking is not disturbed.

**Improved version**

Is memoization always worth it? It helps when many paths repeat. It costs time to build the keys. That is why the compact counts array matters.

---

**10. Complexity**

Let `U` = number of unique values (at most 50) and `m` = number of customers (at most 10).

**Plain backtracking**

This is a loose upper bound. Pruning makes the real search much smaller.

**With memoization**

The number of distinct states is much smaller than the number of paths, but it is hard to give a tight bound. Each state costs extra time to build the key. Space grows with the number of stored states.

**Bonus: bitmask DP (guaranteed bound)**

Another standard approach uses a bitmask of which customers are already satisfied. Process unique values one by one. For each value, decide which group of customers it serves, using precomputed sums of orders for every subset of customers.

---

**11. Quick Summary**

**Idea:** Only the counts of each value matter. Each customer takes their whole order from **one** bucket. Try every bucket for every customer, and backtrack.

**Pruning checklist**

1. Use a bucket only if it has enough copies.
2. Skip buckets with the same remaining count (symmetry, using a `HashSet` per level).
3. Serve the biggest orders first.

**DP / memoization**

- State = `idx` + remaining counts.
- Many paths reach the same state, so store the answer.
- Better key: only real counts, and a sorted copy.

_Explanation source: [original post](https://leetcode.com/problems/distribute-repeating-integers/solutions/8613395/)_

```java
import java.util.*;

public class Solution1655_DistributeRepeatingIntegers_Approach2 {
    int frequencies[];

    public boolean canDistribute(int[] nums, int[] quantity) {
        int max = 0;
        for (int i : nums) max = Math.max(max, i);

        frequencies = new int[max + 1];
        for (int i : nums) frequencies[i]++;

        Arrays.sort(quantity); // process bigger orders first
        int n = quantity.length;
        return canDistribute(quantity, n - 1);
    }

    public boolean canDistribute(int[] quantity, int idx) {
        // all customers are satisfied
        if (idx == -1) return true;

        Set<Integer> visited = new HashSet<>();
        for (int i = 0; i < frequencies.length; i++) {

            // skip buckets with a count we already tried
            if (visited.contains(frequencies[i])) continue;
            visited.add(frequencies[i]);

            // bucket must have enough copies
            if (quantity[idx] <= frequencies[i]) {
                frequencies[i] -= quantity[idx];                      // take
                boolean distribute = canDistribute(quantity, idx - 1);
                frequencies[i] += quantity[idx];                      // backtrack

                if (distribute) return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 3: Java Solution — [`Solution1655_DistributeRepeatingIntegers_Approach3.java`](./Solution1655_DistributeRepeatingIntegers_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/distribute-repeating-integers/solutions/7689317/)_

```java
import java.util.*;

public class Solution1655_DistributeRepeatingIntegers_Approach3 {
    public boolean canDistribute(int[] nums, int[] quantity) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        Integer[] keys = map.keySet().toArray(new Integer[0]);

        int[] ans = new int[keys.length];
        for (int i = 0; i < keys.length; i++) {
            ans[i] = map.get(keys[i]);
        }
        Arrays.sort(ans);
        Arrays.sort(quantity);
        reverse(quantity);
        return dfs(ans, quantity, 0);

    }

    boolean dfs(int[] nums, int[] quantity, int start) {
        if (start == quantity.length) {
            return true;
        }
        Set<Integer> set = new HashSet<>();
        int needed = quantity[start];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= needed && set.add(nums[i])) {
                nums[i] = nums[i] - needed;
                boolean possible = dfs(nums, quantity, start + 1);
                if (possible) {
                    return true;
                }
                nums[i] = nums[i] + needed;

            }
        }

        return false;

    }

    private void reverse(int[] a) {
        int l = 0, r = a.length - 1;
        while (l < r) {
            int t = a[l];
            a[l++] = a[r];
            a[r--] = t;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1655_DistributeRepeatingIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1655_distribute_repeating_integers/java/Solution1655_DistributeRepeatingIntegers_Approach1Test.java)
- [`Solution1655_DistributeRepeatingIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1655_distribute_repeating_integers/java/Solution1655_DistributeRepeatingIntegers_Approach2Test.java)
- [`Solution1655_DistributeRepeatingIntegers_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1655_distribute_repeating_integers/java/Solution1655_DistributeRepeatingIntegers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
