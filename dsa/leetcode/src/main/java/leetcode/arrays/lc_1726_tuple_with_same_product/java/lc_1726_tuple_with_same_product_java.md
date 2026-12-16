<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1726 — Tuple with Same Product

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1726** | 🟡 Medium | Array, Hash Table, Counting | [`Solution1726_TupleWithSameProduct_Approach1.java`](./Solution1726_TupleWithSameProduct_Approach1.java) · [`Solution1726_TupleWithSameProduct_Approach2.java`](./Solution1726_TupleWithSameProduct_Approach2.java) · [`Solution1726_TupleWithSameProduct_Approach3.java`](./Solution1726_TupleWithSameProduct_Approach3.java) | [Open Problem](https://leetcode.com/problems/tuple-with-same-product/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of **distinct** positive integers, return _the number of tuples_`(a, b, c, d)`_such that_`a * b = c * d` _where_`a` _,_`b` _,_`c` _, and_`d` _are elements of_`nums` _, and_`a != b != c != d` _._

**Example 1:**
    
    
    **Input:** nums = [2,3,4,6]
    **Output:** 8
    **Explanation:** There are 8 valid tuples:
    (2,6,3,4) , (2,6,4,3) , (6,2,3,4) , (6,2,4,3)
    (3,4,2,6) , (4,3,2,6) , (3,4,6,2) , (4,3,6,2)
    

**Example 2:**
    
    
    **Input:** nums = [1,2,4,5,10]
    **Output:** 16
    **Explanation:** There are 16 valid tuples:
    (1,10,2,5) , (1,10,5,2) , (10,1,2,5) , (10,1,5,2)
    (2,5,1,10) , (2,5,10,1) , (5,2,1,10) , (5,2,10,1)
    (2,10,4,5) , (2,10,5,4) , (10,2,4,5) , (10,2,5,4)
    (4,5,2,10) , (4,5,10,2) , (5,4,2,10) , (5,4,10,2)
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^4`
  * All elements in `nums` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1726_TupleWithSameProduct_Approach1.java`](./Solution1726_TupleWithSameProduct_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🔥 Intuition**

We need to count **(a, b, c, d)** such that:  **`a * b = c * d`**
Instead of checking all 4-tuples, use a **hashmap to track product frequencies pairwise**.

---

**🚀 Approach**

1️⃣ Compute **all pairs (i, j) and their products**.
2️⃣ Store **product frequencies** in a hashmap.
3️⃣ For each new pair `(x, y)`, if `product = x * y` exists in the map:
   - We can **pair it with all previous occurrences** → forming **8 × count(product)** new tuples.
4️⃣ **Update the hashmap** for future pairs.

---

**🧠 Why `8 × count(product)`?**

Each matching pair `(p1, p2)` & `(q1, q2)` can be arranged as:
✅ `(p1, p2, q1, q2)`, `(p2, p1, q1, q2)`, `(p1, p2, q2, q1)`, … (8 ways).

---

**📝 Example**

**🔹 Input**

**🔹 Step 1: Compute Products**

| Pair      | Product | Count in Map | **New Tuples Formed** |
|----------|---------|-------------|--------------------|
| (1,24)   | **24**  | 0 → 1       | 0                 |
| (2,12)   | **24**  | 1 → 2       | **8 × 1 = 8** 🎯 |
| (3,8)    | **24**  | 2 → 3       | **8 × 2 = 16** 🎯 |
| (4,6)    | **24**  | 3 → 4       | **8 × 3 = 24** 🎯 |

🔹 **Final Output:** `8 + 16 + 24 = 48`

---

**⏳ Complexity**

| Factor       | Complexity |
|-------------|------------|
| **Time**    | **O(n²)** (Checking all pairs) |
| **Space**   | **O(n²)** (Storing product counts) |

---

**🚀 Code (C++, Python, Java, JS)**

_Explanation source: [original post](https://leetcode.com/problems/tuple-with-same-product/solutions/6382729/)_

```java
import java.util.*;

public class Solution1726_TupleWithSameProduct_Approach1 {

    public int tupleSameProduct(int[] nums) {
        int numsLength = nums.length;
        Arrays.sort(nums);

        int totalNumberOfTuples = 0;

        // Iterate over all possible values for 'a'
        for (int aIndex = 0; aIndex < numsLength; aIndex++) {
            // Iterate over all possible values for 'b', starting from the end
            // of the array
            for (int bIndex = numsLength - 1; bIndex >= aIndex + 1; bIndex--) {
                int product = nums[aIndex] * nums[bIndex];

                // Use a hash set to store possible values of 'd'
                Set<Integer> possibleDValues = new HashSet<>();

                // Iterate over all possible values for 'c' between 'a' and 'b'
                for (int cIndex = aIndex + 1; cIndex < bIndex; cIndex++) {
                    // Check if the product is divisible by nums[cIndex]
                    if (product % nums[cIndex] == 0) {
                        int dValue = product / nums[cIndex];

                        // If 'dValue' is in the set, increment the tuple count
                        // by 8
                        if (possibleDValues.contains(dValue)) {
                            totalNumberOfTuples += 8;
                        }

                        // Add nums[cIndex] to the set for future checks
                        possibleDValues.add(nums[cIndex]);
                    }
                }
            }
        }

        return totalNumberOfTuples;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1726_TupleWithSameProduct_Approach2.java`](./Solution1726_TupleWithSameProduct_Approach2.java)

```java
import java.util.*;

public class Solution1726_TupleWithSameProduct_Approach2 {

    public int tupleSameProduct(int[] nums) {
        int numsLength = nums.length;

        List<Integer> pairProducts = new ArrayList<>();

        int totalNumberOfTuples = 0;

        // Iterate over nums to calculate all pairwise products
        for (int firstIndex = 0; firstIndex < numsLength; firstIndex++) {
            for (
                int secondIndex = firstIndex + 1;
                secondIndex < numsLength;
                secondIndex++
            ) {
                pairProducts.add(nums[firstIndex] * nums[secondIndex]);
            }
        }

        Collections.sort(pairProducts);

        int lastProductSeen = -1;
        int sameProductCount = 0;

        // Iterate over pairProducts to count how many times each product occurs
        for (
            int productIndex = 0;
            productIndex < pairProducts.size();
            productIndex++
        ) {
            if (pairProducts.get(productIndex) == lastProductSeen) {
                // Increment the count of same products
                sameProductCount++;
            } else {
                // Calculate how many pairs had the previous product value
                int pairsOfEqualProduct =
                    ((sameProductCount - 1) * sameProductCount) / 2;

                totalNumberOfTuples += 8 * pairsOfEqualProduct;

                // Update lastProductSeen and reset sameProductCount
                lastProductSeen = pairProducts.get(productIndex);
                sameProductCount = 1;
            }
        }

        // Handle the last group of products (since the loop ends without adding
        // it)
        int pairsOfEqualProduct =
            ((sameProductCount - 1) * sameProductCount) / 2;
        totalNumberOfTuples += 8 * pairsOfEqualProduct;

        return totalNumberOfTuples;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1726_TupleWithSameProduct_Approach3.java`](./Solution1726_TupleWithSameProduct_Approach3.java)

```java
import java.util.*;

public class Solution1726_TupleWithSameProduct_Approach3 {

    public int tupleSameProduct(int[] nums) {
        int numsLength = nums.length;

        // Initialize a map to store the frequency of each product of pairs
        Map<Integer, Integer> pairProductsFrequency = new HashMap<>();

        int totalNumberOfTuples = 0;

        // Iterate through each pair of numbers in `nums`
        for (int firstIndex = 0; firstIndex < numsLength; firstIndex++) {
            for (
                int secondIndex = firstIndex + 1;
                secondIndex < numsLength;
                secondIndex++
            ) {
                // Increment the frequency of the product of the current pair
                pairProductsFrequency.put(
                    nums[firstIndex] * nums[secondIndex],
                    pairProductsFrequency.getOrDefault(
                        nums[firstIndex] * nums[secondIndex],
                        0
                    ) +
                    1
                );
            }
        }

        // Iterate through each product value and its frequency in the map
        for (int productValue : pairProductsFrequency.keySet()) {
            int productFrequency = pairProductsFrequency.get(productValue);
            // Calculate the number of ways to choose two pairs with the same product
            int pairsOfEqualProduct =
                ((productFrequency - 1) * productFrequency) / 2;

            // Add the number of tuples for this product to the total (each pair
            // can form 8 tuples)
            totalNumberOfTuples += 8 * pairsOfEqualProduct;
        }

        return totalNumberOfTuples;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1726_TupleWithSameProduct_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1726_tuple_with_same_product/java/Solution1726_TupleWithSameProduct_Approach1Test.java)
- [`Solution1726_TupleWithSameProduct_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1726_tuple_with_same_product/java/Solution1726_TupleWithSameProduct_Approach2Test.java)
- [`Solution1726_TupleWithSameProduct_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1726_tuple_with_same_product/java/Solution1726_TupleWithSameProduct_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
