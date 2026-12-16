<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #384 — Shuffle an Array

### *Design & Data Structures · Array, Math, Design, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#384** | 🟡 Medium | Array, Math, Design, Randomized | [`Solution0384_ShuffleAnArray_Approach1.java`](./Solution0384_ShuffleAnArray_Approach1.java) · [`Solution0384_ShuffleAnArray_Approach2.java`](./Solution0384_ShuffleAnArray_Approach2.java) · [`Solution0384_ShuffleAnArray_Approach3.java`](./Solution0384_ShuffleAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/shuffle-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, design an algorithm to randomly shuffle the array. All permutations of the array should be **equally likely** as a result of the shuffling.

Implement the `Solution` class:

  * `Solution(int[] nums)` Initializes the object with the integer array `nums`.
  * `int[] reset()` Resets the array to its original configuration and returns it.
  * `int[] shuffle()` Returns a random shuffling of the array.



**Example 1:**
    
    
    **Input**
    ["Solution", "shuffle", "reset", "shuffle"]
    [[[1, 2, 3]], [], [], []]
    **Output**
    [null, [3, 1, 2], [1, 2, 3], [1, 3, 2]]
    
    **Explanation**
    Solution solution = new Solution([1, 2, 3]);
    solution.shuffle();    // Shuffle the array [1,2,3] and return its result.
                           // Any permutation of [1,2,3] must be equally likely to be returned.
                           // Example: return [3, 1, 2]
    solution.reset();      // Resets the array back to its original configuration [1,2,3]. Return [1, 2, 3]
    solution.shuffle();    // Returns the random shuffling of array [1,2,3]. Example: return [1, 3, 2]
    
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `-10^6 <= nums[i] <= 10^6`
  * All the elements of `nums` are **unique**.
  * At most `10^4` calls **in total** will be made to `reset` and `shuffle`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0384_ShuffleAnArray_Approach1.java`](./Solution0384_ShuffleAnArray_Approach1.java)

```java
import java.util.*;

public class Solution0384_ShuffleAnArray_Approach1 {
    private int[] array;
    private int[] original;

    private Random rand = new Random();

    private List<Integer> getArrayCopy() {
        List<Integer> asList = new ArrayList<Integer>();
        for (int i = 0; i < array.length; i++) {
            asList.add(array[i]);
        }
        return asList;
    }

    public Solution0384_ShuffleAnArray_Approach1(int[] nums) {
        array = nums;
        original = nums.clone();
    }
    
    public int[] reset() {
        array = original;
        original = original.clone();
        return array;
    }
    
    public int[] shuffle() {
        List<Integer> aux = getArrayCopy();

        for (int i = 0; i < array.length; i++) {
            int removeIdx = rand.nextInt(aux.size());
            array[i] = aux.get(removeIdx);
            aux.remove(removeIdx);
        }

        return array;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0384_ShuffleAnArray_Approach2.java`](./Solution0384_ShuffleAnArray_Approach2.java)

```java
import java.util.*;

public class Solution0384_ShuffleAnArray_Approach2 {
    private int[] array;
    private int[] original;

    Random rand = new Random();

    private int randRange(int min, int max) {
        return rand.nextInt(max - min) + min;
    }

    private void swapAt(int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public Solution0384_ShuffleAnArray_Approach2(int[] nums) {
        array = nums;
        original = nums.clone();
    }
    
    public int[] reset() {
        array = original;
        original = original.clone();
        return original;
    }
    
    public int[] shuffle() {
        for (int i = 0; i < array.length; i++) {
            swapAt(i, randRange(i, array.length));
        }
        return array;
    }
}
```

### 💡 Approach 3: Easy and Most intutive approaches from Naive -> Most Optimal — [`Solution0384_ShuffleAnArray_Approach3.java`](./Solution0384_ShuffleAnArray_Approach3.java)

#### 📝 Explanation

---

**🧠 Problem Understanding**

For an array of size $n$, total possible permutations are:

$$
n!
$$

A correct shuffle must ensure:

$$
P(each\ permutation) = \frac{1}{n!}
$$

If probability distribution is not uniform, the shuffle is biased.

We analyze three approaches from most naive to most optimal.

---

**🥉 Approach 1 — Nested Random Swap (Naive O(n²))**

**🧠 Intuition**

For every index, choose a random index and swap. Add an inner loop hoping to increase randomness.

---

**🔍 Code**

---

**❌ Mathematical Issue**

Inner loop is redundant.

Total operations:

$$
\sum_{i=0}^{n-1} n = n^2
$$

Time complexity becomes $O(n^2)$.

Even worse, probability is not uniform because swaps can cancel previous swaps.

---

**🔎 Dry Run Example (n = 3)**

Array: [1,2,3]

Possible permutations: 6

Due to repeated swapping and cancellation, some permutations appear more frequently.

Thus probability ≠ $\frac{1}{6}$.

---

**⏱ Complexity**

* Time: $O(n^2)$
* Space: $O(n)$

---

**🥈 Approach 2 — Random Swap From Full Range (O(n))**

**🧠 Intuition**

Remove inner loop. For each index, swap with random index from full range [0, n-1].

---

**🔍 Code**

---

**❌ Mathematical Bias Explanation**

Each swap has probability $\frac{1}{n}$.

Total sequences of swaps = $n^n$.

But total permutations = $n!$.

Since $n^n$ is not divisible evenly by $n!$, mapping from swap sequences to permutations is uneven.

Therefore permutations have different probabilities.

Example (n=3):

Total swap sequences = $3^3 = 27$
Total permutations = 6

27 cannot be evenly divided by 6.

Hence distribution is biased.

---

**🔎 Dry Run Example**

[1,2,3]

Swaps may undo earlier swaps, increasing probability of some permutations.

---

**⏱ Complexity**

* Time: $O(n)$
* Space: $O(n)$

Efficient but incorrect.

---

**🥇 Approach 3 — Fisher–Yates Shuffle (Optimal)**

**🧠 Intuition**

Instead of swapping with full range every time, shrink the range.

Algorithm:

1. Start from last index.
2. Pick random index from [0, i].
3. Swap.
4. Move left.

Each element is fixed exactly once.

---

**🔍 Code (C++)**

---

**✅ Mathematical Proof of Uniformity**

Step 1: Choose position for last element → probability = $\frac{1}{n}$

Step 2: Choose position for second last → probability = $\frac{1}{n-1}$

Continue...

Final probability:

$$
\frac{1}{n} \times \frac{1}{n-1} \times ... \times \frac{1}{1} = \frac{1}{n!}
$$

Every permutation equally likely.

---

**🔎 Dry Run Example (n=3)**

[1,2,3]

i=2 → choose j in [0,2]
i=1 → choose j in [0,1]
i=0 → choose j in [0]

All 6 permutations reachable with equal probability.

---

**⏱ Complexity**

* Time: $O(n)$
* Space: $O(n)$

Optimal and interview expected.

---

**🏁 Final Conclusion**

| Approach           |   Time   | Uniform | Recommended |
| :----------------- | :------: | :-----: | :---------: |
| Nested Random Swap | $O(n^2)$ |    ❌    |      ❌      |
| Full Range Swap    |  $O(n)$  |    ❌    |      ❌      |
| Fisher–Yates       |  $O(n)$  |    ✅    |      ✅      |

Fisher–Yates is mathematically correct, efficient, and industry standard.

_Explanation source: [original post](https://leetcode.com/problems/shuffle-an-array/solutions/7622762/)_

```java
import java.util.*;

public class Solution0384_ShuffleAnArray_Approach3 {
    private int[] original;
    private Random rand = new Random();

    public Solution0384_ShuffleAnArray_Approach3(int[] nums) {
        original = nums.clone();
    }

    public int[] reset() {
        return original.clone();
    }

    public int[] shuffle() {
        int[] arr = original.clone();
        int n = arr.length;
        for(int i = 0; i < n; i++){
            int x = rand.nextInt(n);
            for(int j = 0; j < n; j++){
                if(i == j){
                    int temp = arr[x];
                    arr[x] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0384_ShuffleAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_0384_shuffle_an_array/java/Solution0384_ShuffleAnArray_Approach1Test.java)
- [`Solution0384_ShuffleAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_0384_shuffle_an_array/java/Solution0384_ShuffleAnArray_Approach2Test.java)
- [`Solution0384_ShuffleAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/design/lc_0384_shuffle_an_array/java/Solution0384_ShuffleAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
