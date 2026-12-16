<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1442 — Count Triplets That Can Form Two Arrays of Equal XOR

### *Bit Manipulation & Math · Array, Hash Table, Math, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1442** | 🟡 Medium | Array, Hash Table, Math, Bit Manipulation, Prefix Sum | [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1.java`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1.java) · [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2.java`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2.java) · [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3.java`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`.

We want to select three indices `i`, `j` and `k` where `(0 <= i < j <= k < arr.length)`.

Let's define `a` and `b` as follows:

  * `a = arr[i] ^ arr[i + 1] ^ ... ^ arr[j - 1]`
  * `b = arr[j] ^ arr[j + 1] ^ ... ^ arr[k]`



Note that **^** denotes the **bitwise-xor** operation.

Return _the number of triplets_ (`i`, `j` and `k`) Where `a == b`.

**Example 1:**
    
    
    **Input:** arr = [2,3,1,6,7]
    **Output:** 4
    **Explanation:** The triplets are (0,1,2), (0,2,2), (2,3,4) and (2,4,4)
    

**Example 2:**
    
    
    **Input:** arr = [1,1,1,1,1]
    **Output:** 10
    

**Constraints:**

  * `1 <= arr.length <= 300`
  * `1 <= arr[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1.java`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

So, let\'s understand! What question is saying?

We have given an array and we have to define three triplets, in which :
* 0 <= i < j <= k < arr.length

We have to define these `i, j, k` where **j** is strictly greater then **i** and **j** can go to **k**,
such that from **i -> j** the XOR is defines as

Such that **X = Y**

Now, how many triplets of **i, j, k** are available, such that **X** and **Y** is defines as the above and **X becomes equals to Y**

___
___

**Approach - 1**

> **The trivial approach to solve this problem is, put loop into loop into loop, means :**

But by this approach, the Complexity will be **n^3**

Let me explain you the code first,

1. **Initialization**: We initialize `count` to 0 to keep track of the number of valid triplets. `n` is the length of the input array `arr`.
2. **First Loop (i)**: Iterate through each possible starting index `i` from 0 to `n-1`.
3. **Second Loop (j)**: Iterate through each possible middle index `j` from `i+1` to `n-1`.
4. **Calculate a**: For each pair `(i, j)`, calculate the bitwise XOR value `a` for the subarray from `i` to `j-1`.
5. **Third Loop (k)**: Iterate through each possible ending index `k` from `j` to `n-1`.
6. **Calculate b and Check**: For each `k`, calculate the bitwise XOR value `Y` for the subarray from `j` to `k`. If `X` equals `Y`, increment the `count`.

Here\'s the solution,

**C++**

**JAVA**

**PYTHON**

___
Complexity Analysis
___

* **Time Complexity :-** BigO(N^3)
* **Space Complexity :-** BigO(1)

___
___

**Approach - 2**

Instead of solving in **N^3**, we will solve now in **N^2**.

How, we going to have two pointers :
* **p1** pointer will move outside, the loop
* **p2** pointer will move inside, the loop

Lets say our pointer **p1** is at **b** in the starting and the pointer **p2** is sitting at **e**, and we calculate the **XOR** between **b** and **e** and it comes out to **0**. Now this will help in finding **i, j, k**

* Now put your **i** at **p1**
* **k** at your **p2**
* and the **j** could vary between **c**, **d** and **e**.

We have calculate the XOR of `b ^ c ^ d ^ e = 0`

But let\'s say we put **j** on **c**, Now what will happen is, the **`bcde`** will going to split to **`b - cde`**
* Now our **X** will become **b**, because the **X** will be the value before the **j**
* And from **j** to **k**, we are having **Y**, i.e. **cde**

But let\'s say we put **j** on **d**, Now what will happen is, the **`bcde`** will going to split to **`bc - de`**
* Now our **X** will become **bc**, because the **X** will be the value before the **j**
* And from **j** to **k**, we are having **Y**, i.e. **de**

But let\'s say we put **j** on **e**, Now what will happen is, the **`bcde`** will going to split to **`bcd - e`**
* Now our **X** will become **bcd**, because the **X** will be the value before the **j**
* And from **j** to **k**, we are having **Y**, i.e. **e**

**All of the above possible scenarios, the XOR from b to e, will 0**

Let\'s understand with an example,

If we look at above, the **XOR** from **p1** to **p2** will always be **0**, because
* 2 will cut 2
* 3 will cut 3
* 5 will cut 5
* again, 3 will cut 3

We have calculate the XOR, we going to put **i** at **p1**, **k** at **p2**

And let\'s say we put **j** on **3**, Now what will happen is, the **`2, 3, 3, 5, 3, 2, 5, 3,`** will going to split to **`2 - 3, 3, 5, 3, 2, 5, 3`**
* Now our **X** will have **2**, because the **X** will be the value before the **j** i.e. **X = i to j - 1**
* And from **j** to **k**, we are having **Y**, i.e. **3, 3, 5, 3, 2, 5, 3**

And let\'s say we put **j** on **3**, Now what will happen is, the **`2, 3, 3, 5, 3, 2, 5, 3,`** will going to split to **`2, 3 - 3, 5, 3, 2, 5, 3`**
* Now our **X** will have **2, 3**, because the **X** will be the value before the **j** i.e. **X = i to j - 1**
* And from **j** to **k**, we are having **Y**, i.e. **3, 5, 3, 2, 5, 3**

And let\'s say we put **j** on **5**, Now what will happen is, the **`2, 3, 3, 5, 3, 2, 5, 3,`** will going to split to **`2, 3, 3 - 5, 3, 2, 5, 3`**
* Now our **X** will have **2, 3, 3**, because the **X** will be the value before the **j** i.e. **X = i to j - 1**
* And from **j** to **k**, we are having **Y**, i.e. **5, 3, 2, 5, 3**

And let\'s say we put **j** on **3**, Now what will happen is, the **`2, 3, 3, 5, 3, 2, 5, 3,`** will going to split to **`2, 3, 3, 5 - 3, 2, 5, 3`**
* Now our **X** will have **2, 3, 3, 5**, because the **X** will be the value before the **j** i.e. **X = i to j - 1**
* And from **j** to **k**, we are having **Y**, i.e. **3, 2, 5, 3**

And let\'s say we put **j** on **2**, Now what will happen is, the **`2, 3, 3, 5, 3, 2, 5, 3,`** will going to split to **`2, 3, 3, 5, 3 - 2, 5, 3`**
* Now our **X** will have **2, 3, 3, 5, 3**, because the **X** will be the value before the **j** i.e. **X = i to j - 1**
* And from **j** to **k**, we are having **Y**, i.e. **2, 5, 3**

And let\'s say we put **j** on **5**, Now what will happen is, the **`2, 3, 3, 5, 3, 2, 5, 3,`** will going to split to **`2, 3, 3, 5, 3, 2 - 5, 3`**
* Now our **X** will have **2, 3, 3, 5, 3, 2**, because the **X** will be the value before the **j** i.e. **X = i to j - 1**
* And from **j** to **k**, we are having **Y**, i.e. **5, 3**

And let\'s say we put **j** on **3**, Now what will happen is, the **`2, 3, 3, 5, 3, 2, 5, 3,`** will going to split to **`2, 3, 3, 5, 3, 2, 5 - 3`**
* Now our **X** will have **2, 3, 3, 5, 3, 2, 5**, because the **X** will be the value before the **j** i.e. **X = i to j - 1**
* And from **j** to **k**, we are having **Y**, i.e. **3**
> It will look something like this,

> But if we cancel it out,

So, if the **XOR** from **i** to **k** is **0**. So, how many triplets will come, it will be from **k - i**

Let me give you the code, explanation first!

1. **Initialization**: `count` is initialized to 0 to keep track of the number of valid triplets.
2. **First Loop (i)**: Iterates through each possible starting index `i` from 0 to the length of the array minus 1.
3. **Second Loop (k)**: Iterates through each possible ending index `k` from `i + 1` to the end of the array.
4. **Calculate XOR Value**: For each pair `(i, k)`, calculates the cumulative XOR value `val` for the subarray from `i` to `k`.
5. **Check and Increment**: If `val` is zero, it increments the `count` by `(k - i)`.

Now, let\'s code it UP!

**C++**

**JAVA**

**PYTHON**

___
Complexity Analysis
___

* **Time Complexity :-** BigO(N^2)
* **Space Complexity :-** BigO(1)

_Explanation source: [original post](https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/solutions/5228547/)_

```java
import java.util.*;

public class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1 {

    public int countTriplets(int[] arr) {
        int count = 0;

        // Iterate over each possible starting index i
        for (int start = 0; start < arr.length - 1; ++start) {
            // Initialize XOR value for the subarray from start to mid-1
            int xorA = 0;

            // Iterate over each possible middle index j
            for (int mid = start + 1; mid < arr.length; ++mid) {
                // Update xorA to include arr[mid - 1]
                xorA ^= arr[mid - 1];

                // Initialize XOR value for the subarray from mid to end
                int xorB = 0;

                // Iterate over each possible ending index k (starting from mid)
                for (int end = mid; end < arr.length; ++end) {
                    // Update xorB to include arr[end]
                    xorB ^= arr[end];

                    // found a valid triplet (start, mid, end)
                    if (xorA == xorB) {
                        ++count;
                    }
                }
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2.java`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2.java)

```java
import java.util.*;

public class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2 {

    public int countTriplets(int[] arr) {
        int[] prefixXOR = new int[arr.length + 1];
        prefixXOR[0] = 0;
        System.arraycopy(arr, 0, prefixXOR, 1, arr.length);
        int size = prefixXOR.length;

        // Perform XOR on consecutive elements in the modified array
        for (int i = 1; i < size; i++) {
            prefixXOR[i] ^= prefixXOR[i - 1];
        }

        int count = 0;

        // Iterate through the modified array to count triplets
        for (int start = 0; start < size; start++) {
            for (int end = start + 1; end < size; end++) {
                if (prefixXOR[start] == prefixXOR[end]) {
                    // Increment the result by the count of valid triplets
                    count += end - start - 1;
                }
            }
        }

        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3.java`](./Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3.java)

```java
import java.util.*;

public class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3 {

    public int countTriplets(int[] arr) {
        int[] prefixXOR = new int[arr.length + 1];
        prefixXOR[0] = 0;
        System.arraycopy(arr, 0, prefixXOR, 1, arr.length);
        int size = prefixXOR.length;
        int count = 0;

        // Performing XOR operation on the array elements
        for (int i = 1; i < size; ++i) prefixXOR[i] ^= prefixXOR[i - 1];

        // Maps to store counts and totals of XOR values encountered
        HashMap<Integer, Integer> countMap = new HashMap<>();
        HashMap<Integer, Integer> totalMap = new HashMap<>();

        // Iterating through the array
        for (int i = 0; i < size; ++i) {
            // Calculating contribution of current element to the result
            count +=
            countMap.getOrDefault(prefixXOR[i], 0) * (i - 1) -
            totalMap.getOrDefault(prefixXOR[i], 0);

            // Updating total count of current XOR value
            totalMap.put(
                prefixXOR[i],
                totalMap.getOrDefault(prefixXOR[i], 0) + i
            );
            countMap.put(
                prefixXOR[i],
                countMap.getOrDefault(prefixXOR[i], 0) + 1
            );
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor/java/Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1Test.java)
- [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor/java/Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2Test.java)
- [`Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor/java/Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
