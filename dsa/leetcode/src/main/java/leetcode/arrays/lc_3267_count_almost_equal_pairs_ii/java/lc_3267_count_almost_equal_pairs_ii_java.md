<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3267 — Count Almost Equal Pairs II

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3267** | 🔴 Hard | Array, Hash Table, Sorting, Counting, Enumeration | [`Solution3267_CountAlmostEqualPairsIi.java`](./Solution3267_CountAlmostEqualPairsIi.java) | [Open Problem](https://leetcode.com/problems/count-almost-equal-pairs-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

**Attention** : In this version, the number of operations that can be performed, has been increased to **twice**.

You are given an array `nums` consisting of positive integers.

We call two integers `x` and `y` **almost equal** if both integers can become equal after performing the following operation **at most _twice_** :

  * Choose **either** `x` or `y` and swap any two digits within the chosen number.



Return the number of indices `i` and `j` in `nums` where `i < j` such that `nums[i]` and `nums[j]` are **almost equal**.

**Note** that it is allowed for an integer to have leading zeros after performing an operation.

**Example 1:**

**Input:** nums = [1023,2310,2130,213]

**Output:** 4

**Explanation:**

The almost equal pairs of elements are:

  * 1023 and 2310. By swapping the digits 1 and 2, and then the digits 0 and 3 in 1023, you get 2310.
  * 1023 and 213. By swapping the digits 1 and 0, and then the digits 1 and 2 in 1023, you get 0213, which is 213.
  * 2310 and 213. By swapping the digits 2 and 0, and then the digits 3 and 2 in 2310, you get 0213, which is 213.
  * 2310 and 2130. By swapping the digits 3 and 1 in 2310, you get 2130.



**Example 2:**

**Input:** nums = [1,10,100]

**Output:** 3

**Explanation:**

The almost equal pairs of elements are:

  * 1 and 10. By swapping the digits 1 and 0 in 10, you get 01 which is 1.
  * 1 and 100. By swapping the second 0 with the digit 1 in 100, you get 001, which is 1.
  * 10 and 100. By swapping the first 0 with the digit 1 in 100, you get 010, which is 10.



**Constraints:**

  * `2 <= nums.length <= 5000`
  * `1 <= nums[i] < 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: A much faster approach that doesn't generate permutations — [`Solution3267_CountAlmostEqualPairsIi.java`](./Solution3267_CountAlmostEqualPairsIi.java)

#### 📝 Explanation

**Intuition**

All the solutions I've seen posted for this problem rely on the fact that the combinatorial space for 7 digit numbers is relatively small . But, as we all know, combinatorics is where dreams go to die, so what if we could speed things up and also avoid generating any permutations?

The crux of the idea is simple: let's take the naive approach of just checking every pair of numbers in the input, and try a few techniques to speed up comparisons and also limit the search space.

**Approach**

The first technique to speed things up is obvious - eliminate duplicates in the input. The second technique is to cheaply classify possible matches without knowing if they will end up being actual matches. This classification can be done by grouping together only the numbers that have the same number of each digit - so the same number of zeros, the same number of ones, etc.

We can encode this classification into a single 32 bit integer. Because the maximum digit count we can have is 7, which requires only 3 bits to store, we only need 30 bits to store the count of all digits $$[0-9]$$. So we use every 3 bits in our integer as an individual digit count. The final trick is to discard the count of zeros from our classification - to handle matching numbers that result in leading zero swaps, we assume that every number is 7 digits, including leading zeros, so the zero count is redundant and can be removed so we don't have to manually add in the extra leading zeros.

Now we need a way to quickly compare numbers within a classification group to see if they can be matched. We could store lists of digits and check them all sequentially, but that would be slow. In order to fascilitate fast comparisons, we'll use a form of Binary Coded Decimal (BCD). We need to store digits up to $$9$$, which means we need 4 bits for each decimal digit without doing any fancy compression or packing. We'll add one extra bit per digit to enable fast comparisons later, so we end up needing a minimum of 5 bits per digit, or a total of 35 bits for a 7 digit number. This means we'll need to use a 64 bit integer for our BCD numbers. In the code, we'll actually use 8 bits per digit just for mild convenience, but 5 is all we actually need.

Once the duplicates have been removed, we loop through our distinct input numbers and preprocess them, calculating the BCD form and the classifier integer at the same time. We're left with a collection of lists of BCD numbers that we need to check for approximate matching. Because of the way we packed our BCD numbers, we can be clever and calculate every digit position between 2 numbers that differs with only a few CPU instructions. First, we do an exclusive or (XOR) between two numbers. That will result in a value that has AT LEAST a single bit set to $$1$$ in place of every non-matching digit, and only $$0$$ bits where the digits matched. If we then add this XORed value to a number that has ALL $$1$$ bits for every possible digit bit except the extra bit we added, only the places where the digits didn't match will overflow into the special extra bit positions, which we can then mask out with a bitwise AND. Here's a simplified 3 digit example: let's say the two numbers we're comparing are $$51$$ and $$150$$. Using our 8-bit-per-digit BCD encoding, $$51$$ will be $$00000000,00000101,00000001_2$$ in binary, and $$150$$ will be $$00000001,00000101,00000000_2$$. When we XOR those together, we end up with $$00000001,00000000,00000001_2$$. Notice that we only have $$1$$ bits where the digits didn't match. Now, if we add that XORed value to the special value $$01111111,01111111,01111111_2$$, we get the potentially confusing result $$10000000,01111111,10000000_2$$. But we only care about the most significant bit in each 8 bit digit, so we mask them off and are left with $$10000000,00000000,10000000_2$$. The positions of the remaining $$1$$ bits now tell us every digit that differed, so asking the CPU for the population count of this number quickly tells us exactly how many digits differed.

Now that we can quickly get the count of digit mismatches between our numbers, what does that tell us? Because we previously classified our numbers by their digit counts, with a maximum of two swaps we can match any two numbers with up to 3 positional differences. Here are all the possible permutations of the digits $$123$$: $$123$$ $$132$$ $$213$$ $$231$$ $$312$$ $$321$$. Take a minute to convince yourself that you can transform each of those into any other with a maximum of 2 swaps. We can also conclude that any 2 numbers with 5 or more differences can't be matched with only 2 swaps. That leaves us with only numbers that differ in exactly 4 positions. It's possible to match some such pairs, like $$1234$$ and $$2143$$, but not others, such as $$1234$$ and $$4123$$. A quick way to distinguish such pairs is by looking for any two positions that have the same digit values: if there's one position where the non-matching digits are $$2$$ and $$3$$, finding any other pair that has both a $$2$$ and a $$3$$ means that we can match the numbers using 2 swaps. And, because we already have the bits representing where the 4 differences occur, extracting the digit values and looking for a match in the other 3 positions can be done cheaply. This check is performed in the `canMatch` function in the code below by building an integer with 2 $$1$$ bits whose positions are determined by the first non-matching digits, and then checking to see if it finds a match in any of the other 3 positions.

**Complexity**

- Time complexity:
This is a worst case $$O(n^2)$$ algorithm. In the range $$[0, 10^7)$$, there are 120 different groups that have $$5,040$$ distinct values using our classification system. If the inputs ever include only values from one of those sets, it would be truly $$O(n^2)$$. But, due to the efficient use of hardware capabilities and the classification groupings, the actual runtime for this algorithm is much faster than the existing submitted solutions as of the time I write this. For example, the C++ implementation runs about 700% faster than the current fastest:

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/count-almost-equal-pairs-ii/solutions/8397688/)_

```java
import java.util.*;

public class Solution3267_CountAlmostEqualPairsIi {
    static final long CARRY_BITS = 0x80808080808080L;
    static final long DIGIT_BITS = 0x7F7F7F7F7F7F7FL;

    private static Pair<Long, Integer> process(int n) {
        long bcd = 0;
        int offset = 0;
        int counts = 0;
        for (; n >= 10; offset += 8, n /= 10) {
            var digit = n % 10;
            bcd |= (long)digit << offset;
            counts += 1 << digit * 3;
        }
        counts += 1 << n * 3;
        return new Pair<>(bcd | (long)n << offset, counts >>> 3);
    }

    static boolean canMatch(long a, long b, long diffBits) {
        var offset = Long.numberOfTrailingZeros(diffBits) - 7;
        var key = 1 << (int)(a >>> offset) | 1 << (int)(b >>> offset);
        for (diffBits &= diffBits - 1; diffBits != 0; diffBits &= diffBits - 1) {
            offset = Long.numberOfTrailingZeros(diffBits) - 7;
            var curr = 1 << (int)(a >>> offset) | 1 << (int)(b >>> offset);
            if (key == curr)
                return true;
        }
        return false;
    }

    public int countPairs(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>(nums.length);
        for (var n : nums)
            counts.compute(n, (k, v) -> (v == null ? 0 : v) + 1);

        Map<Integer, List<Pair<Long, Integer>>> groups = new HashMap<>(counts.size());
        var res = 0;
        for (var entry : counts.entrySet()) {
            var pair = process(entry.getKey());
            var bcd = pair.getKey();
            var key = pair.getValue();
            var count = entry.getValue();
            groups.computeIfAbsent(key, _ -> new ArrayList<>()).add(new Pair<>(bcd, count));
            res += count * count - count >>> 1;
        }

        for (var group : groups.values()) {
            for (var l = 0; l < group.size() - 1; ++l) {
                var lPair = group.get(l);
                var lN = lPair.getKey();
                var lC = lPair.getValue();
                for (var r = l + 1; r < group.size(); ++r) {
                    var rPair = group.get(r);
                    var rN = rPair.getKey();
                    var rC = rPair.getValue();
                    var diff = lN ^ rN;
                    var diffBits = DIGIT_BITS + diff & CARRY_BITS;
                    var diffCount = Long.bitCount(diffBits);
                    if (diffCount < 4 || diffCount == 4 && canMatch(lN, rN, diffBits))
                        res += lC * rC;
                }
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3267_CountAlmostEqualPairsIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_3267_count_almost_equal_pairs_ii/java/Solution3267_CountAlmostEqualPairsIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
