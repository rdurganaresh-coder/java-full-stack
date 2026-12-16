<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3068 — Find the Maximum Sum of Node Values

### *Trees & Tries · Array, Dynamic Programming, Greedy, Bit Manipulation, Tree, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3068** | 🔴 Hard | Array, Dynamic Programming, Greedy, Bit Manipulation, Tree, Sorting | [`Solution3068_FindTheMaximumSumOfNodeValues_Approach1.java`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach1.java) · [`Solution3068_FindTheMaximumSumOfNodeValues_Approach2.java`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach2.java) · [`Solution3068_FindTheMaximumSumOfNodeValues_Approach3.java`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-sum-of-node-values/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an **undirected** tree with `n` nodes numbered `0` to `n - 1`. You are given a **0-indexed** 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the tree. You are also given a **positive** integer `k`, and a **0-indexed** array of **non-negative** integers `nums` of length `n`, where `nums[i]` represents the **value** of the node numbered `i`.

Alice wants the sum of values of tree nodes to be **maximum** , for which Alice can perform the following operation **any** number of times (**including zero**) on the tree:

  * Choose any edge `[u, v]` connecting the nodes `u` and `v`, and update their values as follows: 
    * `nums[u] = nums[u] XOR k`
    * `nums[v] = nums[v] XOR k`



Return _the**maximum** possible **sum** of the **values** Alice can achieve by performing the operation **any** number of times_.

**Example 1:**

![](./images/lc_3068_find_the_maximum_sum_of_node_values_img1.png)
    
    
    **Input:** nums = [1,2,1], k = 3, edges = [[0,1],[0,2]]
    **Output:** 6
    **Explanation:** Alice can achieve the maximum sum of 6 using a single operation:
    - Choose the edge [0,2]. nums[0] and nums[2] become: 1 XOR 3 = 2, and the array nums becomes: [1,2,1] -> [2,2,2].
    The total sum of values is 2 + 2 + 2 = 6.
    It can be shown that 6 is the maximum achievable sum of values.
    

**Example 2:**

![](./images/lc_3068_find_the_maximum_sum_of_node_values_img2.png)
    
    
    **Input:** nums = [2,3], k = 7, edges = [[0,1]]
    **Output:** 9
    **Explanation:** Alice can achieve the maximum sum of 9 using a single operation:
    - Choose the edge [0,1]. nums[0] becomes: 2 XOR 7 = 5 and nums[1] become: 3 XOR 7 = 4, and the array nums becomes: [2,3] -> [5,4].
    The total sum of values is 5 + 4 = 9.
    It can be shown that 9 is the maximum achievable sum of values.
    

**Example 3:**

![](./images/lc_3068_find_the_maximum_sum_of_node_values_img3.png)
    
    
    **Input:** nums = [7,7,7,7,7,7], k = 3, edges = [[0,1],[0,2],[0,3],[0,4],[0,5]]
    **Output:** 42
    **Explanation:** The maximum achievable sum is 42 which can be achieved by Alice performing no operations.
    

**Constraints:**

  * `2 <= n == nums.length <= 2 * 10^4`
  * `1 <= k <= 10^9`
  * `0 <= nums[i] <= 10^9`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= edges[i][0], edges[i][1] <= n - 1`
  * The input is generated such that `edges` represent a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3068_FindTheMaximumSumOfNodeValues_Approach1.java`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

So, the first thing you should notice that, this problem doesn\'t have any big examples. So, whenever you see something like this, you should have your examples, because working on a example, will give you some hints. Because the Questioner doesn\'t wanted you to get the hint\'s easily just via there examples!

Let\'s take our on example. But will take one with letters for now,

Now, the first question you should be asking yourself is,
What will happen if I want to work on path between **a** & **d**

->b will become,

-> The next edge we will choose between b and c

as `b ^ k ^ k` will become `b`

-> The next edge we will choose between c and d

as `c ^ k ^ k` will become `c`

and finally

Now from this, we can see that. If we choose any two numbers and apply the operarion over them.

The next question, you should have is!
> Okay so, I can pick any two numbers, I have for example :

and now you can look at the input as a list, because the tree structure is **irrelevant** and what will happen is that for each number, you should pick that number **at most once**
Because if you pick it twice, it will become

as ~~a^k^k~~ is a, basically it\'s not going to change.

So, this is the set that the other observation of the property of the **XOR** you should think about this, that I should pick any number **at most once**
> Next you should think, which number should I pick?
Let\'s say you are picking **a** and **b**
* a will become `a^k`
* b will become `b^k`

But there\'s some property, that :
* Greater than a `a^k` > `a` or Smaller than a `a^k` < `a`
As, it\'s either becoming bigger or becoming smaller. Because **k** is not **0**, only **`a ^ 0 = a`** and **k** is greater than **0**

So, now we should think of the input as **two sets**, if we pick them :
* We have a set of **A**, the numbers becoming **bigger**
* And a set of **B**, the numbers becoming **smaller**

Let\'s now think about this difference,
**`a^k` > `a`**
let\'s called it

So, here\'s all the diff going to be **+ve** one like:

And in the B, we going to have **-ve** one like:

These numbers may not be correct, but I just wanna make an example, so what happens is that because we have even number of them those that are becoming bigger, we just going to pair them together. As our operation\'s says we should pick 2 numbers

So, basically our answer would be sum of all of the numbers, because that is going to be the answer, plus these numbers like **`4 2 5 10 9 11`**.
So it\'s going to **sum of X, X is input + sum of ai**
i.e. **`\u2211x + \u2211ai`**
but right now, we don\'t care about **bi**, but we added the numbers that are becoming a smaller but we just ignored the difference as for the numbers that are becoming bigger, we added them but also added the difference.
> So, this was a one example
> > Let\'s have another example

In this example, we going to have **set A** and **set B**. In them we going to have :

In **set A** we can pair

and add the difference to the answer, also in this case we can pair

As **`+4 -1` > `0`**, as it\'s good to pair these two. This is the one case

**The other case could be**

In **set A** we can pair

but we can\'t pair **`+4` and `-6`**, as it is less than **0** **`+4 -6` < `0`**, this won\'t be beneficial for us to Peak these two.

---

When the number of positiveCount is odd, we have two choices, either to remove one of the positiveCount occurrence from set of performed XORs or we can include one of the numbers from not performed XORs to be included in the set to make the XOR operation count to even. Basically we need the XOR op count to be even.

Now lets see how we achieve this using absolute diff -
Let XOR of a number n be n\'. All the positive (n\'-n) diffs are already included in total diff.

How will you remove one of these n\'s to maximize the sum? Simple - you will not perform xor when the difference is minimal. And subtract that minimum diff.

But, it might be more beneficial to include a negative diff i.e which was not already included - the decision to choose to that extra n which reduces the total sum would be to choose the diff which reduces the sum the least. You can find that by including the least negative diff or by maximizing (n-n\').

The implementation does both these things in one shot by using Absolute diff.
**This part explaination by :-** [@kharashubham](https://leetcode.com/u/kharashubham/)

---

Now, you will ask, how do we write the code? The code is super simple, we just add all of the number as I said, **`\u2211xi + \u2211ai`**
Let me try to explain in code!

**Explanation**

1. **Initialization**:
   - Calculate the initial total sum of the `nums` array.
   - Initialize `total_diff` to store the cumulative positive differences.
   - Initialize `positive_count` to count how many positive differences exist.
   - Initialize `min_abs_diff` to store the smallest absolute difference encountered.

2. **Loop through each element in `nums`**:
   - Calculate the difference `diff` when XORing the current element with `k`.
   - If `diff` is positive, add it to `total_diff` and increment `positive_count`.
   - Track the minimum absolute difference encountered using `min_abs_diff`.

3. **Adjust for Odd Positive Count**:
   - If `positive_count` is odd, subtract the smallest absolute difference (`min_abs_diff`) from `total_diff` to maximize the total sum.

4. **Return the Final Sum**:
   - Return the sum of `total` and `total_diff`.

Let\'s code it UP

**`C++`**

**`JAVA`**

**`PYTHON`**

---
Complexity Analysis

---

* **Time Complexity :-** BigO(N)

* **Space Complexity :-** BigO(N)

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-sum-of-node-values/solutions/5176804/)_

```java
import java.util.*;

public class Solution3068_FindTheMaximumSumOfNodeValues_Approach1 {
    public long maximumValueSum(int[] nums, int k, int[][] edges) {
        long[][] memo = new long[nums.length][2];
        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }
        return maxSumOfNodes(0, 1, nums, k, memo);
    }

    private long maxSumOfNodes(int index, int isEven, int[] nums, int k,
            long[][] memo) {
        if (index == nums.length) {
            // If the operation is performed on an odd number of elements return
            // INT_MIN
            return isEven == 1 ? 0 : Integer.MIN_VALUE;
        }
        if (memo[index][isEven] != -1) {
            return memo[index][isEven];
        }
        // No operation performed on the element
        long noXorDone = nums[index] + maxSumOfNodes(index + 1, isEven, nums, k, memo);
        // XOR operation is performed on the element
        long xorDone = (nums[index] ^ k) +
                maxSumOfNodes(index + 1, isEven ^ 1, nums, k, memo);

        // Memoize and return the result
        return memo[index][isEven] = Math.max(xorDone, noXorDone);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3068_FindTheMaximumSumOfNodeValues_Approach2.java`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach2.java)

```java
import java.util.*;

public class Solution3068_FindTheMaximumSumOfNodeValues_Approach2 {
    public long maximumValueSum(int[] nums, int k, int[][] edges) {
        int n = nums.length;
        long[][] dp = new long[n + 1][2];
        dp[n][1] = 0;
        dp[n][0] = Integer.MIN_VALUE;
        
        for (int index = n - 1; index >= 0; index--) {
            for (int isEven = 0; isEven <= 1; isEven++) {
                // Case 1: we perform the operation on this element.
                long performOperation = dp[index + 1][isEven ^ 1] + (nums[index] ^ k);
                // Case 2: we don't perform operation on this element.
                long dontPerformOperation = dp[index + 1][isEven] + nums[index];

                dp[index][isEven] = Math.max(performOperation, dontPerformOperation);
            }
        }
        
        return dp[0][1];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3068_FindTheMaximumSumOfNodeValues_Approach3.java`](./Solution3068_FindTheMaximumSumOfNodeValues_Approach3.java)

```java
import java.util.*;

public class Solution3068_FindTheMaximumSumOfNodeValues_Approach3 {
    public long maximumValueSum(int[] nums, int k, int[][] edges) {
        int n = nums.length;
        int[] netChange = new int[n];
        long nodeSum = 0;

        for (int i = 0; i < n; i++) {
            netChange[i] = (nums[i] ^ k) - nums[i];
            nodeSum += nums[i];
        }

        Arrays.sort(netChange);
        // Reverse the sorted array
        for (int i = 0; i < n / 2; i++) {
            int temp = netChange[i];
            netChange[i] = netChange[n - 1 - i];
            netChange[n - 1 - i] = temp;
        }

        for (int i = 0; i < n; i += 2) {
            // If netChange contains odd number of elements break the loop
            if (i + 1 == n) {
                break;
            }
            long pairSum = netChange[i] + netChange[i + 1];
            // Include in nodeSum if pairSum is positive
            if (pairSum > 0) {
                nodeSum += pairSum;
            }
        }
        return nodeSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3068_FindTheMaximumSumOfNodeValues_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3068_find_the_maximum_sum_of_node_values/java/Solution3068_FindTheMaximumSumOfNodeValues_Approach1Test.java)
- [`Solution3068_FindTheMaximumSumOfNodeValues_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3068_find_the_maximum_sum_of_node_values/java/Solution3068_FindTheMaximumSumOfNodeValues_Approach2Test.java)
- [`Solution3068_FindTheMaximumSumOfNodeValues_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3068_find_the_maximum_sum_of_node_values/java/Solution3068_FindTheMaximumSumOfNodeValues_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
