<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3020 — Find the Maximum Number of Elements in Subset

### *Arrays, Hashing & Greedy · Array, Hash Table, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3020** | 🟡 Medium | Array, Hash Table, Enumeration | [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1.java`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1.java) · [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2.java`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2.java) · [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3.java`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

You need to select a subset of `nums` which satisfies the following condition:

  * You can place the selected elements in a **0-indexed** array such that it follows the pattern: `[x, x^2, x^4, ..., x^k/2, x^k, x^k/2, ..., x^4, x^2, x]` (**Note** that `k` can be any **non-negative** power of `2`). For example, `[2, 4, 16, 4, 2]` and `[3, 9, 3]` follow the pattern while `[2, 4, 8, 4, 2]` does not.



Return _the**maximum** number of elements in a subset that satisfies these conditions._

**Example 1:**
    
    
    **Input:** nums = [5,4,1,2,2]
    **Output:** 3
    **Explanation:** We can select the subset {4,2,2}, which can be placed in the array as [2,4,2] which follows the pattern and 2^2 == 4. Hence the answer is 3.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,2,4]
    **Output:** 1
    **Explanation:** We can select the subset {1}, which can be placed in the array as [1] which follows the pattern. Hence the answer is 1. Note that we could have also selected the subsets {2}, {3}, or {4}, there may be multiple subsets which provide the same answer. 
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1.java`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1.java)

```java
import java.util.*;

public class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1 {

    public int maximumLength(int[] nums) {
        Map<Long, Integer> cnt = new HashMap<>();
        for (int num : nums) {
            cnt.merge((long) num, 1, Integer::sum);
        }

        int oneCnt = cnt.getOrDefault(1L, 0);
        // ans is at least the number of occurrences of 1, rounded down to an odd number
        int ans = (oneCnt & 1) == 1 ? oneCnt : oneCnt - 1;

        cnt.remove(1L);

        for (long num : cnt.keySet()) {
            int res = 0;
            long x = num;

            while (cnt.containsKey(x) && cnt.get(x) > 1) {
                res += 2;
                x *= x;
            }

            ans = Math.max(ans, res + (cnt.containsKey(x) ? 1 : -1));
        }

        return ans;
    }
}
```

### 💡 Approach 2: Find Subsets using Frequency count | Memory Optimization | Simple Explanation — [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2.java`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2.java)

#### 📝 Explanation

**Intuition**

A $valid~subset$ must be arranged as

$$
\begin{aligned}
[x, x^2,x^4,\ldots,x^k,x^{k/2},\ldots,x^4,x^2,x]
\end{aligned}
$$

Every value except the $center$ appears exactly twice:

- Thus, each non-center value must have at least $two$ occurrences.
- The $center$ only needs $one$ occurrence since it serves as the $peak$.

---
**Example**

$num=[2,5,2,25,16,4,256,2,390625,16,5,625,25,25,2,4,25,625]$
<div align=center>

</div>

---
The values  form $squaring~chains$ starting from some value $x$:
- We can keep extending the chain as long as the current value has at least $two~copies$.
- Once this is no longer possible, the current value can either serve as the $peak$ (if it exists) or the chain must end at the previous level.

<div align=center>

</div>

---

**Edge Case**

The only special case is $1$, since $1^n = 1$.

- A valid sequence consisting only of $1$'s must have $odd$ length.
- Thus, we simply take the $nearest~odd$ number (not exceeding its frequency).

<div align=center>

</div>

---

**Skip Logic**

To avoid processing the same chain multiple times, only process the $base~number$ (smallest possible starting value).

<div align=center>

</div>

If a value is a $perfect~square$ and its square root has at least two occurrences:

* Then, any $subset$ starting from that value can always be extended by starting from its $square~root$ instead.
* Thus, we can safely $skip$ forming the $inner~subset$ for that value.

<div align=center>

</div>

---

To avoid using $64$-$bit$ integer types like $long$:
- We can terminate the loop early when $x$ exceeds the $square~root$ of the maximum constraint ($\sqrt{10^9} \approx 31622$).

---

**Memory Optimization**

If the overhead of $unordered\_map$ is a concern, we can instead use to a $fixed-sized$ array:
- Since we only need exact counts for the smaller $base~numbers$ up to $\sqrt{10^9}$.
- Then, use a $bitset$ to simply check whether the larger $perfect~squares$ exist.

---

**Time Complexity:** $O(n + m)$ $\color{gray}(\text{amortized})$
**Space Complexity:** $O(n)$ or $O\left(\sqrt{n}\right)$

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/solutions/8360414/)_

```java
import java.util.*;

public class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2 {
    private static final int MAX_BASE = 31622;

    public int maximumLength(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums)
            freq.merge(n, 1, Integer::sum);

        int one = freq.getOrDefault(1, 0);
        int res = (one - 1) | 1;
        freq.remove(1);

        for (int f : freq.keySet()) {
            int sq = (int) Math.sqrt(f);
            if (sq * sq == f && freq.getOrDefault(sq, 0) > 1)
                continue;

            int n = 0, x = f;

            while (x < 31623 && freq.containsKey(x) && freq.get(x) > 1) {
                n += 2;
                x *= x;
            }

            res = Math.max(res, n + (freq.containsKey(x) ? 1 : -1));
        }

        return res;
    }
}
```

### 💡 Approach 3: Easiest solution you will find || Using map || Similar to LC 128 — [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3.java`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to build the longest sequence of the form:

`x, x², x⁴, x⁸ ...`

For every number except the last one, we need **two copies** because one copy is used before moving to the next number and one copy is used after coming back, making the sequence symmetric.

The last element can appear only once.

The number `1` is a special case because:

`1² = 1`

So the entire sequence consists only of `1`s. Since the sequence length must always be odd, if there are an even number of `1`s we simply remove one.

---

**Approach**

1. Store the frequency of every number in a hash map.
2. Iterate through every number.
3. If the number is `1`:
   - If its frequency is odd, all of them can be used.
   - Otherwise, use one less to make the length odd.
4. For every other number:
   - Start from the current number.
   - Keep squaring it while it exists in the map.
   - If the current number appears at least twice, it can be an internal node of the sequence.
   - If it appears only once, it must be the last element, so stop.
5. If the chain length is `ct`, then the answer contributed by this chain is:

   `2 * ct - 1`

6. Return the maximum among all possible chains.

---

**Complexity**

- **Time complexity:** `O(n log log M)` (practically close to `O(n)` since repeated squaring grows extremely fast)

- **Space complexity:** `O(n)`

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/solutions/8360562/)_

```java
import java.util.*;

// AI generated 
public class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3 {
    public int maximumLength(int[] nums) {
        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int x:nums)
            mp.put(x,mp.getOrDefault(x,0)+1);

        int ans=1;

        for(int x:nums){
            if(x==1){
                if(mp.get(x)%2!=0)
                    ans=Math.max(ans,mp.get(x));
                else
                    ans=Math.max(ans,mp.get(x)-1);
            }
            else{
                int ct=0;

                if(mp.get(x)>=2){
                    long curr=x;

                    while(curr<=Integer.MAX_VALUE&&mp.containsKey((int)curr)){
                        if(mp.get((int)curr)==1){
                            ct++;
                            break;
                        }

                        ct++;

                        if(curr>Long.MAX_VALUE/curr)
                            break;

                        curr*=curr;
                    }
                }

                ans=Math.max(ans,ct*2-1);
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3020_find_the_maximum_number_of_elements_in_subset/java/Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1Test.java)
- [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3020_find_the_maximum_number_of_elements_in_subset/java/Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2Test.java)
- [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3020_find_the_maximum_number_of_elements_in_subset/java/Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
