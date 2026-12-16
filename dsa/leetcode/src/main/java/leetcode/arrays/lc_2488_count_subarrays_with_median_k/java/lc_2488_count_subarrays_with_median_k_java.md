<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2488 — Count Subarrays With Median K

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2488** | 🔴 Hard | Array, Hash Table, Prefix Sum | [`Solution2488_CountSubarraysWithMedianK_Approach1.java`](./Solution2488_CountSubarraysWithMedianK_Approach1.java) · [`Solution2488_CountSubarraysWithMedianK_Approach2.java`](./Solution2488_CountSubarraysWithMedianK_Approach2.java) · [`Solution2488_CountSubarraysWithMedianK_Approach3.java`](./Solution2488_CountSubarraysWithMedianK_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-subarrays-with-median-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of size `n` consisting of **distinct** integers from `1` to `n` and a positive integer `k`.

Return _the number of non-empty subarrays in_`nums` _that have a**median** equal to _`k`.

**Note** :

  * The median of an array is the **middle** element after sorting the array in **ascending** order. If the array is of even length, the median is the **left** middle element. 
    * For example, the median of `[2,3,1,4]` is `2`, and the median of `[8,4,3,5,1]` is `4`.
  * A subarray is a contiguous part of an array.



**Example 1:**
    
    
    **Input:** nums = [3,2,1,4,5], k = 4
    **Output:** 3
    **Explanation:** The subarrays that have a median equal to 4 are: [4], [4,5] and [1,4,5].
    

**Example 2:**
    
    
    **Input:** nums = [2,3,1], k = 3
    **Output:** 1
    **Explanation:** [3] is the only subarray that has a median equal to 3.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i], k <= n`
  * The integers in `nums` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/Python 3/C++] 1 pass O(n) codes: Count the prefix sum of the  balance of (greater  - samller). — [`Solution2488_CountSubarraysWithMedianK_Approach1.java`](./Solution2488_CountSubarraysWithMedianK_Approach1.java)

#### 📝 Explanation

**Key observation:** Within any subarray, the # of elements greater than median - the # of those less than median `= 0` or `1`.

In order to guarantee the median `k` to present in subarrays, we ONLY save into HashMap/dict the frequencies of the running balances BEFORE finding the median `k`. e.g.,

`nums = [7, 1, 3, 4, 2, 5, 6], k = 4`
running balance:
`bals =  [1, 0,-1,-1,-2,-1, 0]`
At index:
-1: running balance = 0 Note: -1 is a virtual index for dummy value 0.
0: running balance = 1
1: running balance = 0
2: running balance = -1
3: running balance = -1, median k found! stop saving the frequencies into HashMap/dict; begin to count the # of subarrays and there is a `-1` at index `2`, and `-1 - (-1) = 0`, a subarry with median `k` is found, and it is `[4]`.
4: running balance = -2, no subarray ending here meets the requirement.
5: running balance = -1, there is one `-1`s at index `2`, and the corresponding subarrays is from index `3` to `5`: `[4,2,5]`. Note: though `(-1 -1) == -2` at index `4`, it is not what we need, because the subarray from index `5` to index `5`, `[5]`, does not include median at index `3`.
6: running balance = 0, there are a `0` at index `1` and dummy value of `0` at index `-1`: `[3,4,2,5,6]` & `[7,1,3,4,2,5,6]`, and a `0 - 1 == -1`s at index `2`: `[4,2,5,6]`.

We have to use the running balance after median to minus the running balance before the median. Otherwise, we could NOT make sure the median is in the subarray.

----

Based on the above, we implement the algorithm as follows:
1. Use a HashMap/dict to count the frequencies of the prefix sum of the running balance (bigger ones - smaller ones);
2. If `k` is the median of a subarray, it must present in the subarray. Therefore, before finding the median, no subarray ending at current element meets the problem requirement;
3. After finding `k`during traversal, no need to count the frequencies any more in the HashMap/dict. If `number of bigger ones == number of the smaller (or + 1)`, that is, `the difference between prefix sum of balances (bigger - smaller) is 0 or 1`, then `k`is the median of the subarray ending at current element;
4. Use the difference of prefix sums to get the count of the required number of subarrays.

Credit to **@Sung-Lin** for his cpp code and explanation.

----

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-median-k/solutions/2851944/)_

```java
import java.util.*;

public class Solution2488_CountSubarraysWithMedianK_Approach1 {
    public int countSubarrays(int[] nums, int k) {
            Map<Integer, Integer> prefixSumOfBalance = new HashMap<>();
            prefixSumOfBalance.put(0, 1); // Dummy value of 0's frequency is 1.
            int ans = 0, runningBalance = 0;
            boolean found = false;
            for (int num : nums) {
                if (num < k) {
                    --runningBalance;
                }else if (num > k) {
                    ++runningBalance;
                }else {
                    found = true;
                }
                if (found) {
                    ans += prefixSumOfBalance.getOrDefault(runningBalance, 0) + prefixSumOfBalance.getOrDefault(runningBalance - 1, 0);
                }else {
                 // prefixSumOfBalance.merge(runningBalance, 1, Integer::sum); // Similar to the following statement, but it is shorter.
                    prefixSumOfBalance.put(runningBalance, prefixSumOfBalance.getOrDefault(runningBalance, 0) + 1);
                }
            }
            return ans;
        }
}
```

### 💡 Approach 2: ⚖️ Count Subarrays with Median Equal to K | Prefix Balance Method | 💯% Beats | O(n) — [`Solution2488_CountSubarraysWithMedianK_Approach2.java`](./Solution2488_CountSubarraysWithMedianK_Approach2.java)

#### 📝 Explanation

**Intuition**

We are asked to count subarrays whose median equals k.
Instead of checking every subarray (which would be too slow), we can notice that the relative order of elements compared to k determines whether a subarray’s median will be k.
So, we convert the array into +1, 0, -1 form — where:
- nums[i] > k → +1
- nums[i] < k → -1
- nums[i] == k → 0

Then, the problem becomes counting subarrays where the number of elements greater than k and less than k are balanced around k.

**Approach**

1. Find the index of k in the array — it must be included in every valid subarray.
2. Compute prefix balances on the left of k:
    - Increase balance by +1 for numbers > k.
    - Decrease by -1 for numbers < k.
    - Store how many times each balance value occurs in a map.
3. Traverse from k to the right:
    - Similarly update balance.
    - For each prefix balance on the right, count matching balances on the left that make the total subarray balanced:
        - A valid median occurs when the total balance is 0 or 1 (for odd/even subarray lengths).
4. Sum all valid combinations to get the result.

**Complexity**

**- Time complexity:**
O(n)

**- Space complexity:**
O(n)

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-median-k/solutions/7318292/)_

```java
import java.util.*;

public class Solution2488_CountSubarraysWithMedianK_Approach2 {
    public int countSubarrays(int[] nums, int k) {
        int n = nums.length;
        int index = -1;
        for(int i = 0; i < n; i++){
            if(nums[i] == k) {
                index = i;
                break;
            }
        }

        Map<Integer,Integer> balanceCount = new HashMap<>();
        int balance = 0;
        balanceCount.put(0,1);

        for(int i = index - 1; i >= 0; i--){
            if(nums[i] > k) balance++;
            else balance--;
            balanceCount.put(balance,balanceCount.getOrDefault(balance,0) + 1);
        }

        int ans = 0;
        balance = 0;

        for(int i = index; i < n; i++){
            if(nums[i] > k) balance++;
            else if(nums[i] < k) balance--;

            ans += balanceCount.getOrDefault(-balance,0);
            ans += balanceCount.getOrDefault(-balance  + 1,0);
        }
        return ans;
    }
}
```

### 💡 Approach 3: One pass without HashMap | 12 lines | O(n) time and space | 3ms, Beats 100% Runtime and Memory — [`Solution2488_CountSubarraysWithMedianK_Approach3.java`](./Solution2488_CountSubarraysWithMedianK_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**There are a few key points to make this problem easier**

- The elements are distinct, meaning there is only one $$k$$
- The actual values dont matter, just whether they are >, <, or = $$k$$
- Subarrays must contain $$k$$, meaning that all valid subarrays start before $$k$$ and end after $$k$$

We can count the number of elements > $$k$$ and the number of elements < $$k$$, and if they are equal or differing by 1, that means $$k$$ must be the median.

**Approach**

<!-- Describe your approach to solving the problem. -->
**We iterate through the array from left to right until we find $$k$$**

- We track the number of elements greater than/less than $$k$$ so far.
This is done using a variable $$sum$$ that increases by one if the current element is greater, or decreases if smaller.

- We also keep a frequency array to track the amount of times a specific $$sum$$ was seen

**Once we find $$k$$, we switch gears**

- At each index we simply add up the amount of times we've seen the current $$sum$$, because for each instance of the same $$sum$$, there is a subarray ending at the current index with an equal amount of > and < elements, leaving $$k$$ as the median

- We also add the number of time we've seen $$sum - 1$$, because those are even length subarrays and will also have $$k$$ as the median

- The total sum of these is the amount of subarrays starting before $$k$$ and ending after $$k$$ with $$k$$ as the median, which is our final answer
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-median-k/solutions/7161833/)_

```java
import java.util.*;

public class Solution2488_CountSubarraysWithMedianK_Approach3 {
    public int countSubarrays(int[] nums, int k) {
        int sum = nums.length + 1, count = 0;
        int[] freq = new int[2 * sum];
        freq[sum] = 1;

        boolean seen = false;
        for(int num : nums) {
            if(num > k) sum++;
            else if(num < k) sum--;
            else seen = true;

            if(seen) count += freq[sum] + freq[sum - 1];
            else freq[sum]++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2488_CountSubarraysWithMedianK_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2488_count_subarrays_with_median_k/java/Solution2488_CountSubarraysWithMedianK_Approach1Test.java)
- [`Solution2488_CountSubarraysWithMedianK_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2488_count_subarrays_with_median_k/java/Solution2488_CountSubarraysWithMedianK_Approach2Test.java)
- [`Solution2488_CountSubarraysWithMedianK_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2488_count_subarrays_with_median_k/java/Solution2488_CountSubarraysWithMedianK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
