<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1899 — Merge Triplets to Form Target Triplet

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1899** | 🟡 Medium | Array, Greedy | [`Solution1899_MergeTripletsToFormTargetTriplet_Approach1.java`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach1.java) · [`Solution1899_MergeTripletsToFormTargetTriplet_Approach2.java`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach2.java) · [`Solution1899_MergeTripletsToFormTargetTriplet_Approach3.java`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **triplet** is an array of three integers. You are given a 2D integer array `triplets`, where `triplets[i] = [a_i, b_i, c_i]` describes the `i^th` **triplet**. You are also given an integer array `target = [x, y, z]` that describes the **triplet** you want to obtain.

To obtain `target`, you may apply the following operation on `triplets` **any number** of times (possibly **zero**):

  * Choose two indices (**0-indexed**) `i` and `j` (`i != j`) and **update** `triplets[j]` to become `[max(a_i, a_j), max(b_i, b_j), max(c_i, c_j)]`. 
    * For example, if `triplets[i] = [2, 5, 3]` and `triplets[j] = [1, 7, 5]`, `triplets[j]` will be updated to `[max(2, 1), max(5, 7), max(3, 5)] = [2, 7, 5]`.



Return `true` _if it is possible to obtain the_`target` _**triplet** _`[x, y, z]`_as an**element** of _`triplets` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** triplets = [[2,5,3],[1,8,4],[1,7,5]], target = [2,7,5]
    **Output:** true
    **Explanation:** Perform the following operations:
    - Choose the first and last triplets [_[2,5,3]_ ,[1,8,4],_[1,7,5]_]. Update the last triplet to be [max(2,1), max(5,7), max(3,5)] = [2,7,5]. triplets = [[2,5,3],[1,8,4],_[2,7,5]_]
    The target triplet [2,7,5] is now an element of triplets.
    

**Example 2:**
    
    
    **Input:** triplets = [[3,4,5],[4,5,6]], target = [3,2,5]
    **Output:** false
    **Explanation:** It is impossible to have [3,2,5] as an element because there is no 2 in any of the triplets.
    

**Example 3:**
    
    
    **Input:** triplets = [[2,5,3],[2,3,4],[1,2,5],[5,2,3]], target = [5,5,5]
    **Output:** true
    **Explanation:** Perform the following operations:
    - Choose the first and third triplets [_[2,5,3]_ ,[2,3,4],_[1,2,5]_ ,[5,2,3]]. Update the third triplet to be [max(2,1), max(5,2), max(3,5)] = [2,5,5]. triplets = [[2,5,3],[2,3,4],_[2,5,5]_ ,[5,2,3]].
    - Choose the third and fourth triplets [[2,5,3],[2,3,4],_[2,5,5]_ ,_[5,2,3]_]. Update the fourth triplet to be [max(2,5), max(5,2), max(5,3)] = [5,5,5]. triplets = [[2,5,3],[2,3,4],[2,5,5],_[5,5,5]_].
    The target triplet [5,5,5] is now an element of triplets.
    

**Constraints:**

  * `1 <= triplets.length <= 10^5`
  * `triplets[i].length == target.length == 3`
  * `1 <= a_i, b_i, c_i, x, y, z <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Merge Triplets to Form Target Triplet: Easy Implementation — [`Solution1899_MergeTripletsToFormTargetTriplet_Approach1.java`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach1.java)

#### 📝 Explanation

**Intuition**

> [Jump to the Code](#code)

The important thing to notice is that the only operation we can perform is taking the `maximum` of corresponding values.

For example:

The values can only **increase**, never decrease.

Therefore, if a triplet contains a value greater than the corresponding value in `target`, that triplet can never be used.

For example:

The second value is `8`, but the target requires `7`.

If we use this triplet, the second value of the result will become at least `8`:

We can never bring `8` back down to `7`.

So we can safely ignore any triplet where:

---

The next observation is that the three values of the target do **not** have to come from the same triplet.

For example:

Each triplet is valid because none of its values exceeds the target.

We can combine them:

Then:

Therefore, we can process all valid triplets and keep track of the maximum value we can obtain at each position.

We maintain:

For every valid triplet:

At the end:

means that we can construct the target.

---

**Approach**

**Step 1: Create an Answer Array**

We start with:

So:

This stores the maximum values that we can safely obtain for each position.

---

**Step 2: Iterate Through Every Triplet**

For each triplet, we first determine whether it is safe to use.

---

**Step 3: Ignore Invalid Triplets**

A triplet is invalid if **any** value is greater than the corresponding target value.

For example:

This triplet is invalid because:

If we use it, we can never produce a target whose second value is `7`.

So we skip it.

---

**Step 4: Merge Valid Triplets Conceptually**

For a valid triplet, we update `ans`:

Suppose:

and we have:

Initially:

After `[2, 5, 3]`:

After `[1, 7, 5]`:

Now:

so the target can be formed.

---

**Step 5: Compare with Target**

After processing all triplets:

If even one position is different, we could not obtain the target.

Otherwise:

---

**Example Walkthrough**

Consider:

Start:

**Triplet 1**

All values are less than or equal to the target:

So we use it:

**Triplet 2**

Check:

Because `8 > 7`, we skip it.

`ans` remains:

**Triplet 3**

All values are valid:

Update:

So:

Finally:

Therefore:

---

**Why the Greedy Approach Works**

The key property is that the operation is based on `max`.

Once a value becomes larger than the target, there is no operation that can reduce it.

Therefore, every triplet containing an oversized value is permanently unusable.

For all remaining triplets, every value is at most the target.

Taking the maximum of these safe values can never exceed the target.

Therefore, the only question is:

> Can we reach the target value at every position?

By taking the maximum of every safe triplet, we obtain the largest value possible at each position without exceeding the target.

If that maximum is exactly the target, then the target is achievable.

---

**Complexity**

Let `n` be the number of triplets.

We examine every triplet exactly once.

Each triplet contains exactly 3 values, so processing one triplet takes constant time.

Therefore:

* **Time complexity:** `O(n)`
* **Space complexity:** `O(1)`

The `ans` array always contains exactly 3 elements, regardless of the number of triplets.

_Explanation source: [original post](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/solutions/8543121/)_

```java
import java.util.*;

public class Solution1899_MergeTripletsToFormTargetTriplet_Approach1 {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int[] ans= new int[3];
        for(int[] t: triplets){
            if(t[0]>target[0] || t[1]>target[1] || t[2]>target[2]){
                continue;
            }
            else{
                ans[0]=Math.max(ans[0], t[0]);
                ans[1]=Math.max(ans[1], t[1]);
                ans[2]=Math.max(ans[2], t[2]);
            }
        }
        for(int i=0; i<3; i++){
            if(ans[i]!=target[i]){
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: 100% Best Solution By Greedy Approach || Linear Time Complexity O(N). — [`Solution1899_MergeTripletsToFormTargetTriplet_Approach2.java`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach2.java)

#### 📝 Explanation

**Intuition**

Iterate over the given array and try to find out all potential triplet (All values in potential triplet should be less or equal to Target values), Then keep a track of Max Values among all Potential Triplets.
In the End, If All MAX VALUES are equal to TARGET VALUES then return TRUE otherwise return FALSE.
**Complexity**

- Time complexity:
O(N) Linear Time Space Complexity.

- Space complexity:
- O(1) Constant Time Space Complexity.

_Explanation source: [original post](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/solutions/8376156/)_

```java
import java.util.*;

public class Solution1899_MergeTripletsToFormTargetTriplet_Approach2 {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int[] maxTriplet = new int[3];
        boolean ans = false;

        for (int[] triplet : triplets) {
            if (triplet[0] <= target[0] && triplet[1] <= target[1] && triplet[2] <= target[2]) {
                maxTriplet[0] = Math.max(maxTriplet[0], triplet[0]);
                maxTriplet[1] = Math.max(maxTriplet[1], triplet[1]);
                maxTriplet[2] = Math.max(maxTriplet[2], triplet[2]);
            }
        }

        if (maxTriplet[0] == target[0] && maxTriplet[1] == target[1] && maxTriplet[2] == target[2]) {
            ans = true;
        }
        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1899_MergeTripletsToFormTargetTriplet_Approach3.java`](./Solution1899_MergeTripletsToFormTargetTriplet_Approach3.java)

```java
import java.util.*;

public class Solution1899_MergeTripletsToFormTargetTriplet_Approach3 {

    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] greedy = new boolean[3];
        loop:for (int[] triplet : triplets) {
            for (int i = 0; i < 3; i++) if (
                triplet[i] > target[i]
            ) continue loop;

            for (int i = 0; i < 3; i++) if (triplet[i] == target[i]) greedy[i] =
                true;
        }

        return greedy[0] && greedy[1] && greedy[2];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1899_MergeTripletsToFormTargetTriplet_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1899_merge_triplets_to_form_target_triplet/java/Solution1899_MergeTripletsToFormTargetTriplet_Approach1Test.java)
- [`Solution1899_MergeTripletsToFormTargetTriplet_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1899_merge_triplets_to_form_target_triplet/java/Solution1899_MergeTripletsToFormTargetTriplet_Approach2Test.java)
- [`Solution1899_MergeTripletsToFormTargetTriplet_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1899_merge_triplets_to_form_target_triplet/java/Solution1899_MergeTripletsToFormTargetTriplet_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
