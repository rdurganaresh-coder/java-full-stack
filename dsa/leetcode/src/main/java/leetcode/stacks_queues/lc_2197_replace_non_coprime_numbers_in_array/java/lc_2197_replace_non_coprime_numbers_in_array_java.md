<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2197 — Replace Non-Coprime Numbers in Array

### *Stacks & Queues · Array, Math, Stack, Number Theory, Least Common Multiple, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2197** | 🔴 Hard | Array, Math, Stack, Number Theory, Least Common Multiple, Greatest Common Divisor | [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1.java`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1.java) · [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2.java`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2.java) · [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3.java`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/replace-non-coprime-numbers-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`. Perform the following steps:

  1. Find **any** two **adjacent** numbers in `nums` that are **non-coprime**.
  2. If no such numbers are found, **stop** the process.
  3. Otherwise, delete the two numbers and **replace** them with their **LCM (Least Common Multiple)**.
  4. **Repeat** this process as long as you keep finding two adjacent non-coprime numbers.



Return _the**final** modified array._ It can be shown that replacing adjacent non-coprime numbers in **any** arbitrary order will lead to the same result.

The test cases are generated such that the values in the final array are **less than or equal** to `10^8`.

Two values `x` and `y` are **non-coprime** if `GCD(x, y) > 1` where `GCD(x, y)` is the **Greatest Common Divisor** of `x` and `y`.

**Example 1:**
    
    
    **Input:** nums = [6,4,3,2,7,6,2]
    **Output:** [12,7,6]
    **Explanation:** 
    - (6, 4) are non-coprime with LCM(6, 4) = 12. Now, nums = [**_12_** ,3,2,7,6,2].
    - (12, 3) are non-coprime with LCM(12, 3) = 12. Now, nums = [**_12_** ,2,7,6,2].
    - (12, 2) are non-coprime with LCM(12, 2) = 12. Now, nums = [**_12_** ,7,6,2].
    - (6, 2) are non-coprime with LCM(6, 2) = 6. Now, nums = [12,7,_**6**_].
    There are no more adjacent non-coprime numbers in nums.
    Thus, the final modified array is [12,7,6].
    Note that there are other ways to obtain the same resultant array.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,1,1,3,3,3]
    **Output:** [2,1,1,3]
    **Explanation:** 
    - (3, 3) are non-coprime with LCM(3, 3) = 3. Now, nums = [2,2,1,1,_**3**_ ,3].
    - (3, 3) are non-coprime with LCM(3, 3) = 3. Now, nums = [2,2,1,1,_**3**_].
    - (2, 2) are non-coprime with LCM(2, 2) = 2. Now, nums = [_**2**_ ,1,1,3].
    There are no more adjacent non-coprime numbers in nums.
    Thus, the final modified array is [2,1,1,3].
    Note that there are other ways to obtain the same resultant array.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * The test cases are generated such that the values in the final array are **less than or equal** to `10^8`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1.java`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1.java)

```java
import java.util.*;

public class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1 {

    public List<Integer> replaceNonCoprimes(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        for (int num : nums) {
            while (!ans.isEmpty()) {
                int last = ans.get(ans.size() - 1);
                int g = gcd(last, num);
                if (g > 1) {
                    num = (last / g) * num;
                    ans.remove(ans.size() - 1);
                } else {
                    break;
                }
            }
            ans.add(num);
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
```

### 💡 Approach 2: 💥 Beats 94% | ✅ Simple Explanation | 👶 Beginner-Friendly | ⚡ Efficient — [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2.java`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2.java)

#### 📝 Explanation

**Intuition**

We’re given a list of numbers and asked to repeatedly replace adjacent **non-coprime** numbers (numbers that share a common factor greater than 1) with their **LCM** (Least Common Multiple).
This means we keep combining numbers until all adjacent numbers are **coprime** (GCD = 1).

To do this efficiently, we need a way to look at the previous number and decide whether to combine it with the current one — a **stack** is perfect for this kind of problem.

**Approach**

* We go through the list one number at a time.
* We use a **stack** to keep track of the final sequence of numbers.
* For each number:

  * While the top number on the stack and the current number are **not coprime** (i.e. their GCD is greater than 1):

    * Pop the top number off the stack.
    * Combine it with the current number by finding their **LCM**.
    * Now check again with the new number and the new top of the stack.
* After all possible merges, we push the final number onto the stack.
* In the end, the stack will contain numbers where all adjacent values are **coprime**.

**Complexity**

* **Time Complexity**:

  * $O(n \log M)$

    * Where $n$ is the number of elements in the list and $M$ is the largest number.
    * We might do multiple merges, but each merge is efficient due to using GCD.

* **Space Complexity**:

  * $O(n)$ for the stack in the worst case (when no numbers are merged).

**If you like it please Upvote.. Thank You**

_Explanation source: [original post](https://leetcode.com/problems/replace-non-coprime-numbers-in-array/solutions/7194480/)_

```java
import java.util.*;

public class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2 {
    public List<Integer> replaceNonCoprimes(int[] nums) {
        List<Integer> stack = new ArrayList<>();
        
        for (int num : nums) {
            while (!stack.isEmpty()) {
                int top = stack.get(stack.size() - 1);
                int g = gcd(top, num);
                if (g == 1) {
                    break;
                }
                // merge top with current num (via LCM)
                stack.remove(stack.size() - 1);
                num = (top / g) * num;  // safer LCM
            }
            stack.add(num);
        }
        
        return stack;
    }
    
    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
```

### 💡 Approach 3: 🔥 Beats 100% | Straightforward | Clean & Direct Approach with Just Lists — [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3.java`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3.java)

#### 📝 Explanation

A concise and practical approach using a stack‑like list. Iterate through the input array, push each element onto the list, and whenever the last two elements are non‑coprime (gcd > 1) replace them with their LCM. After each replacement, immediately recheck the new last element against its previous neighbor (local backtrack). This avoids restarting a full scan after every merge and is straightforward to implement.

**Why the naive approach is not suitable**

A naive method that repeatedly scans from the beginning and restarts after each merge can lead to O(n²) behavior in the worst case because each merge may cause a full re‑scan. That approach is likely to TLE on large inputs.

**Algorithm (step-by-step)**

1. Initialize an empty list `result` (used as a stack).
2. For each number `x` in `nums`:

   * Push `x` onto `result`.
   * While `result` has at least two elements and `gcd(last, second_last) > 1`:

     * Pop the last two elements, compute their LCM as `(long)last / gcd * second_last`, and push the LCM back onto `result`.
     * Repeat the check with the new last element and its previous neighbor (this is the local backtrack).
3. After processing all numbers, `result` is the final modified array.

**Sequence Diagram Explanation**

<details>
<summary>Expand if you want further explanation of this graphic</summary>

**Step-by-step explanation**

1. **Call** : `User` calls `Solution.replaceNonCoprimes(nums)`.
2. **Initialize / Outer loop** : `Solution` iterates over each element in `nums`.
3. **Push** : For the current `num`, `Solution` pushes it onto the `Result List`.
4. **Check while** : If the `Result List` has fewer than 2 elements, continue with the next `num`. Otherwise, proceed.
5. **Read last two** : Take the last two elements `a` and `b` from `Result List`.
6. **GCD check** : Compute `g = gcd(a, b)`.
7. **Decision**:

   * **g > 1 (merge case):**

     * Pop the last two elements.
     * Compute `lcm = a/g * b`.
     * Push `lcm` back onto `Result List`.
     * Re-evaluate with the new last element (local backtrack).
   * **g == 1 (no merge case):**

     * Break inner loop and continue outer loop.
8. **Repeat** : Continue steps 3–7 until all numbers are processed.
9. **Return** : Return the final `Result List` to the user.

**Key idea:** every merge reduces the list size by one, and merges are always local to the stack top: that’s why only local backtracking is needed instead of restarting from the beginning.

</details>

**Complexity**

* **Time (amortized):** roughly O(n \* log M), where M is the value magnitude. Each element is pushed once and can be merged a limited number of times; GCD cost dominates per check.
* **Space:** O(n) for the `result` list.

**Edge cases and notes**

* Empty or single-element input returns as-is.
* Use `long` for the intermediate LCM multiplication to prevent overflow; the final value is within problem constraints.
* This solution performs local backtracking after each merge instead of restarting a full-array scan.

**Example (brief)**

Input: `[6,4,3,2,7,6,2]`

* Push 6, push 4 → gcd(6,4)=2 → merge → `result=[12]`.
* Push 3 → gcd(12,3)=3 → merge → `result=[12]`.
* Push 2 → gcd(12,2)=2 → merge → `result=[12]`.
* Push 7 → gcd(12,7)=1 → no merge → `result=[12,7]`.
* Push 6 → gcd(7,6)=1 → no merge → `result=[12,7,6]`.
* Push 2 → gcd(6,2)=2 → merge 6 & 2 → lcm=6 → `result=[12,7,6]` (then gcd(7,6)=1 → stop).
  Final result: `[12,7,6]`.

---

_Explanation source: [original post](https://leetcode.com/problems/replace-non-coprime-numbers-in-array/solutions/7194482/)_

```java
import java.util.*;

public class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3 {
    public List<Integer> replaceNonCoprimes(int[] nums) {
        
         int n = nums.length;
         int[] stack = new int[n];
         int top = -1;

         for(int num:nums){

            while(top != -1){
              int x = gcd(stack[top], num);
              if(x == 1) break;
              num *= stack[top--]/x;
            }

            stack[++top] = num;
        }
        
        List<Integer> result = new ArrayList<Integer>(top + 1);
        for(int i = 0; i <= top; ++i)
            result.add(stack[i]);
        
        return result;
    }
    
    public int gcd(int a, int b){
        return b == 0 ? a: gcd(b, a % b);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2197_replace_non_coprime_numbers_in_array/java/Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1Test.java)
- [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2197_replace_non_coprime_numbers_in_array/java/Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2Test.java)
- [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2197_replace_non_coprime_numbers_in_array/java/Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
