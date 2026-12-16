<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2597 — The Number of Beautiful Subsets

### *Dynamic Programming · Array, Hash Table, Math, Dynamic Programming, Backtracking, Sorting, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2597** | 🟡 Medium | Array, Hash Table, Math, Dynamic Programming, Backtracking, Sorting, Combinatorics | [`Solution2597_TheNumberOfBeautifulSubsets_Approach1.java`](./Solution2597_TheNumberOfBeautifulSubsets_Approach1.java) · [`Solution2597_TheNumberOfBeautifulSubsets_Approach2.java`](./Solution2597_TheNumberOfBeautifulSubsets_Approach2.java) · [`Solution2597_TheNumberOfBeautifulSubsets_Approach3.java`](./Solution2597_TheNumberOfBeautifulSubsets_Approach3.java) | [Open Problem](https://leetcode.com/problems/the-number-of-beautiful-subsets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of positive integers and a **positive** integer `k`.

A subset of `nums` is **beautiful** if it does not contain two integers with an absolute difference equal to `k`.

Return _the number of**non-empty beautiful** subsets of the array_ `nums`.

A **subset** of `nums` is an array that can be obtained by deleting some (possibly none) elements from `nums`. Two subsets are different if and only if the chosen indices to delete are different.

**Example 1:**
    
    
    **Input:** nums = [2,4,6], k = 2
    **Output:** 4
    **Explanation:** The beautiful subsets of the array nums are: [2], [4], [6], [2, 6].
    It can be proved that there are only 4 beautiful subsets in the array [2,4,6].
    

**Example 2:**
    
    
    **Input:** nums = [1], k = 1
    **Output:** 1
    **Explanation:** The beautiful subset of the array nums is [1].
    It can be proved that there is only 1 beautiful subset in the array [1].
    

**Constraints:**

  * `1 <= nums.length <= 18`
  * `1 <= nums[i], k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2597_TheNumberOfBeautifulSubsets_Approach1.java`](./Solution2597_TheNumberOfBeautifulSubsets_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

For every element $x$, we have a choice to take or not take it to make the subset. So, maximum number of possible subsets can be $2^n$.

---

***\u2714\uFE0F Solution - I (Recursion + Backtracking) [Accepted]***

Let\'s say we have to decide to take or not take the element at index $i$. We can recursively make two calls, one for not taking it and another for taking it. Since, question says subset should be non-empty, $1$ is subtracted from final result.

To take the element at index $i$, the elements $nums[i] \\pm k$ should not be taken in the subset before. Frequency map can be made to keep the track of elements taken till now.

Since, maximum no. of subsets can be $2^n$, time complexity will be $O(2^n)$.
Recursion stack space and frequency map will make space complexity $O(n)$.

- Time Complexity: $$O(2^n)$$
- Space Complexity: $$O(n)$$

---

***\u2714\uFE0F Solution - II (Recursion + Backtracking) [Accepted]***

Since time complexity is already $O(2^n)$, sorting the array beforehand, for $O(n \\log n)$, will not change it. Also, if we know that before the current index $i$, there were no larger elements, then we have to check just for the existence of $nums[i] - k$, and not for $nums[i] + k$. Therefore, we sort the array.

Time/Space Complexities will be same as before but LeetCode\'s Online Judge shows difference of $1200 ms$ and $800 ms$, so I thought to mention it too, as number of operations will be less.

- Time Complexity: $$O(2^n)$$
- Space Complexity: $$O(n)$$

---

***\u2714\uFE0F Solution - III (Recursion Optimized) [Accepted]***

In the above approach, we are trying to make every possible subset. The reason why we can\'t directly return $2^n$ without going to every subset, is that we don\'t know how many of them will satisfy the condition of *beautiful*. But what if there are no elements in the array whose difference is $k$?

**Example 1**
Suppose $nums = [1, 3, 5, 7]$, $k = 1$. We have differences of $2, 4, 6$ but never $1$. So, if we knew this before, we could have directly returned $2^n - 1 = 15$, ($-1$ for empty subset) without actually going to every subset by backtracking.

**Example 2**
Now, suppose $nums = [1, 2, 3, 4]$, $k = 2$. Difference of $2$ can be made by $4-2$, and $3-1$. That means $[2, 4]$ can\'t be in the same subset. Also, $[1, 3]$ can\'t be in the same subset. So, how can we write the answer if we knew this before?
We have two sets,
$s_1 = [1, 3]$
$s_2 = [2, 4]$
We can calculate number of *beautiful* subsets for $s_1$ and $s_2$ separately because the choices in $s_1$ is independent of $s_2$ and vice versa. Let the answers be $f(s_1)$ and $f(s_2)$.
For final answer, we can multiply both of them because there is no pair $(x_1,x_2)$ such that $x_1 \\in s_1$, $x_2 \\in s_2$ and $|x_1-x_2| = k$.
$f(nums) = f(s_1) \\times f(s_2) - 1$ ($-1$ for empty subset)

**Example 3**
So, one thing we can do is to separate the given array into these subsets, such that there is no pair $(x_1,x_2)$, $x_1$ and $x_2$ belonging to different subsets and $|x_1-x_2| = k$.
In one subset, there will be elemenets of the form: $[x, x + k, x + 2k, ..., x + \\lambda k]$.
If we take $x$, then we can\'t take $x+k$, but can take $x+2k$ and so on.
All these elements have common remainder when divided by $k$. So we can make these subsets by separating on the basis of remainder ($\\mod k$ ).
For example, $nums = [1, 2, 3, 4, 5, 6]$, $k = 2$.
- $s_1$ : $nums[i] \\enspace \\% \\enspace k = 0$ : $[2,4,6]$
- $s_2$ : $nums[i] \\enspace \\% \\enspace k = 1$ : $[1,3,5]$

Note that all $x+\\lambda k$ might not be available in $s_1$. For example, there might be a possibility where $x+k$ is not present in $nums$ at all so subset will look like $[x, x+2k, ...]$.

**Example 4**
Now, suppose $nums = [5, 5, 5, 7, 7, 11, 11]$, $k = 2$. We can\'t take $[5, 7]$ in the same subset. Representing $s_1$ in $\\{value: frequency\\}$ form
$s_1 = [5: 3, 7: 2, 11: 2]$
Let\'s say $f(i)$ calculates number of beautiful subsets in $s_1$ starting from index $i$. We want to calculate $f(0)$.

- When $i = 0$, we are at $5$, there are two options, whether we skip it or take it. There are $2^3$ ways, out of which in $2^3-1=7$ ways, we take atleast one $5$, and one way where we skip $5$.
$take_5=7$, $skip_5=1$
- Now, next element at $i + 1$ is $7=5+2=5+k$, so we can\'t take it if we took $5$. Therefore, number of ways of taking $5$ will be $take_5 \\times f(i + 2)$.
- Number of ways of skipping $5$ will be $skip_5 \\times f(i + 1)$.
> $take_{s[i]} = 2 ^ {frequency(s[i])} - 1$
$skip_{s[i]} = 1$
$f(i) = take_{s[i]} \\times f(i + 2) + skip_{s[i]} \\times f(i + 1)$
- $f(0) = 7.f(2) + 1.f(1)$
- When $i=1$, we are at $7$, there are two options, $take_7=2^2-1=3$ and $skip_7=1$. Next element is $11 = 7 + 4 = 7 + 2k$, so we can take it even if we took $7$.
> $f(i) = take_{s[i]} \\times f(i + 1) + skip_{s[i]} \\times f(i + 1)$
- $f(1) = 3.f(2) + 1.f(2)$
- When $i=2$, we are at $11$, there are two options, $take_{11}=2^2-1=3$ and $skip_{11}=1$. Next element is nothing. So we will denote this as base case $f(n)=1$.
> $f(i) = take_{s[i]} \\times f(i + 1) + skip_{s[i]} \\times f(i + 1)$
- $f(2)=3.f(3)+1.f(3)=3.1+1.1=4$
- $f(1)=3.f(2)+1.f(2)=3.4+1.4=16$
- $f(0)=7.f(2)+1.f(1)=7.4+1.16=44$
- $answer=f(0)-1=43$

Now, general recurrence relation for $f(i)$ will be

$$
f(i) = skip_{s[i]} \\times f(i + 1) + take_{s[i]} \\times
\\begin{cases}
    f(i + 2) & \\text{if } s[i + 1] - s[i] = k \\\\
    f(i + 1) & \\text{otherwise}
\\end{cases}
$$

Split the array into different $s_i$\'s based on their remainder with $k$. Sort them and represent in $\\{value : frequency\\}$ form. Final answer will be:

$$answer = \\Big(\\prod_i f_{s_i}(0)\\Big) - 1$$

Since map is sorted, it is implemented by Self Balancing BST. Insert operation is $O(\\log n)$, it will take $O(n \\log n)$ to make map. There can be $k$ different remainders, meaning maximum $k$ subset splits.
Worst case hits when remainder is same for all numbers (i.e., all comes in same subset $s_1$) and no number is repeated ($frequency = 1$), time is still $O(2^n)$.

- Time Complexity: $$O(n \\log n + 2^n) = O(2^n)$$
- Space Complexity: $$O(n + k)$$

---

***\u2714\uFE0F Solution - IV (DP: Recursion + Memoization) [Accepted]***

$f(i)$ calculates number of beautiful subsets in $s$ starting from index $i$. Memoize the function $f(i)$.

Making map is still $O(n \\log n)$. Calculating answer for one subset will be equal to number of states in DP which makes it $O(n)$.

- Time Complexity: $$O(n \\log n + n) = O(n \\log n)$$
- Space Complexity: $$O(n + k)$$

---

***\u2714\uFE0F Solution - V (Iterative DP) [Accepted]***

Changing recursion to iteration. To calculate $f(i)$, we need to know $f(i + 1)$ and $f(i + 2)$. So DP should be filled right to left.

- Time Complexity: $$O(n \\log n)$$
- Space Complexity: $$O(n + k)$$

---

***\u2714\uFE0F Solution - VI (Iterative DP Space Optimized) [Accepted]***

To calculate $f(i)$, we only need $f(i + 1)$ and $f(i + 2)$.
Storing $f(i + 3)$ onwards is useless.
- $curr = f(i)$
- $next_1 = f(i + 1)$
- $next_2 = f(i + 2)$

- Time Complexity: $$O(n \\log n)$$
- Space Complexity: $$O(n + k)$$

---

***\u2714\uFE0F Solution - VII (Iterative DP: Forward) [Accepted]***

In previous approaches, we were calculating in reverse direction (right to left) of $s$. Due to this, we needed to convert sorted map to array first. It can be avoided if we traverse left to right.

- Time Complexity: $O(n \\log n)$
- Space Complexity: $O(n + k)$

---

For any mistakes / suggestions / questions, please do comment below \uD83D\uDC47

_Explanation source: [original post](https://leetcode.com/problems/the-number-of-beautiful-subsets/solutions/3363862/)_

```java
import java.util.*;

public class Solution2597_TheNumberOfBeautifulSubsets_Approach1 {

    public int beautifulSubsets(int[] nums, int k) {
        return countBeautifulSubsets(nums, k, 0, 0);
    }

    private int countBeautifulSubsets(
        int[] nums,
        int difference,
        int index,
        int mask
    ) {
        // Base case: Return 1 if mask is greater than 0 (non-empty subset)
        if (index == nums.length) return mask > 0 ? 1 : 0;

        // Flag to check if the current subset is beautiful
        boolean isBeautiful = true;

        // Check if the current number forms a beautiful pair with any previous number
        // in the subset
        for (int j = 0; j < index && isBeautiful; ++j) {
            isBeautiful = ((1 << j) & mask) == 0 ||
            Math.abs(nums[j] - nums[index]) != difference;
        }

        // Recursively calculate beautiful subsets including and excluding the current
        // number
        int skip = countBeautifulSubsets(nums, difference, index + 1, mask);
        int take;
        if (isBeautiful) {
            take = countBeautifulSubsets(
                nums,
                difference,
                index + 1,
                mask + (1 << index)
            );
        } else {
            take = 0;
        }

        return skip + take;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2597_TheNumberOfBeautifulSubsets_Approach2.java`](./Solution2597_TheNumberOfBeautifulSubsets_Approach2.java)

```java
import java.util.*;

public class Solution2597_TheNumberOfBeautifulSubsets_Approach2 {

    public int beautifulSubsets(int[] nums, int k) {
        // Frequency map to track elements
        Map<Integer, Integer> freqMap = new HashMap<>();
        // Sort nums array
        Arrays.sort(nums);
        return countBeautifulSubsets(nums, k, freqMap, 0) - 1;
    }

    private int countBeautifulSubsets(
        int[] nums,
        int difference,
        Map<Integer, Integer> freqMap,
        int i
    ) {
        // Base case: Return 1 for a subset of size 1
        if (i == nums.length) {
            return 1;
        }
        // Count subsets where nums[i] is not taken
        int totalCount = countBeautifulSubsets(
            nums,
            difference,
            freqMap,
            i + 1
        );

        // If nums[i] can be taken without violating the condition
        if (!freqMap.containsKey(nums[i] - difference)) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1); // Mark nums[i] as taken

            // Recursively count subsets where nums[i] is taken
            totalCount +=
            countBeautifulSubsets(nums, difference, freqMap, i + 1);
            freqMap.put(nums[i], freqMap.get(nums[i]) - 1); // Backtrack: mark nums[i] as not taken

            // Remove nums[i] from freqMap if its count becomes 0
            if (freqMap.get(nums[i]) == 0) {
                freqMap.remove(nums[i]);
            }
        }

        return totalCount;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2597_TheNumberOfBeautifulSubsets_Approach3.java`](./Solution2597_TheNumberOfBeautifulSubsets_Approach3.java)

```java
import java.util.*;

public class Solution2597_TheNumberOfBeautifulSubsets_Approach3 {

    public int beautifulSubsets(int[] nums, int k) {
        int totalCount = 1;
        Map<Integer, Map<Integer, Integer>> freqMap = new TreeMap<>();

        // Calculate frequencies based on remainder
        for (int num : nums) {
            Map<Integer, Integer> fr = freqMap.getOrDefault(
                num % k,
                new TreeMap<>()
            );
            fr.put(num, fr.getOrDefault(num, 0) + 1);
            freqMap.put(num % k, fr);
        }

        // Calculate subsets for each remainder group
        for (Map.Entry<
            Integer,
            Map<Integer, Integer>
        > entry : freqMap.entrySet()) {
            ArrayList<Pair<Integer, Integer>> subsets = new ArrayList<
                Pair<Integer, Integer>
            >(entry.getValue().entrySet().size());
            for (Map.Entry<Integer, Integer> subsetEntry : entry
                .getValue()
                .entrySet()) {
                subsets.add(
                    new Pair<>(subsetEntry.getKey(), subsetEntry.getValue())
                );
            }
            totalCount *= countBeautifulSubsets(subsets, subsets.size(), k, 0);
        }

        return totalCount - 1;
    }

    private int countBeautifulSubsets(
        ArrayList<Pair<Integer, Integer>> subsets,
        int numSubsets,
        int difference,
        int i
    ) {
        // Base case: Return 1 for a subset of size 1
        if (i == numSubsets) {
            return 1;
        }

        // Calculate subsets where the current subset is not taken
        int skip = countBeautifulSubsets(
            subsets,
            numSubsets,
            difference,
            i + 1
        );
        // Calculate subsets where the current subset is taken
        int take = (1 << subsets.get(i).getValue()) - 1;

        // If next number has a 'difference', calculate subsets; otherwise, move
        // to next
        if (
            i + 1 < numSubsets &&
            subsets.get(i + 1).getKey() - subsets.get(i).getKey() == difference
        ) {
            take *=
            countBeautifulSubsets(subsets, numSubsets, difference, i + 2);
        } else {
            take *=
            countBeautifulSubsets(subsets, numSubsets, difference, i + 1);
        }

        return skip + take; // Return total count of subsets
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2597_TheNumberOfBeautifulSubsets_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2597_the_number_of_beautiful_subsets/java/Solution2597_TheNumberOfBeautifulSubsets_Approach1Test.java)
- [`Solution2597_TheNumberOfBeautifulSubsets_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2597_the_number_of_beautiful_subsets/java/Solution2597_TheNumberOfBeautifulSubsets_Approach2Test.java)
- [`Solution2597_TheNumberOfBeautifulSubsets_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2597_the_number_of_beautiful_subsets/java/Solution2597_TheNumberOfBeautifulSubsets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
