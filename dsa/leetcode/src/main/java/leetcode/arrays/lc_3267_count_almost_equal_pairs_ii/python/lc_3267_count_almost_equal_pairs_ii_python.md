[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3267 — Count Almost Equal Pairs II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3267_CountAlmostEqualPairsIi_Approach1_test.py`](../../../../../../test/python/arrays/lc_3267_count_almost_equal_pairs_ii/Solution3267_CountAlmostEqualPairsIi_Approach1_test.py) · [`Solution3267_CountAlmostEqualPairsIi_Approach2_test.py`](../../../../../../test/python/arrays/lc_3267_count_almost_equal_pairs_ii/Solution3267_CountAlmostEqualPairsIi_Approach2_test.py)

### 🐍 Python 1: A much faster approach that doesn't generate permutations — [`Solution3267_CountAlmostEqualPairsIi_Approach1.py`](./Solution3267_CountAlmostEqualPairsIi_Approach1.py)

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

```python
import numpy as np

CARRY_BITS = np.int64(0x80808080808080)
DIGIT_BITS = np.int64(0x7F7F7F7F7F7F7F)
ONE = np.int32(1)
FIFTEEN = np.int64(0xF)
POW_TENS = np.array([[1_000_000], [100_000], [10_000], [1_000], [100], [10], [1]], dtype=np.int64)
SHIFTS = np.array([[6 << 3], [5 << 3], [4 << 3], [3 << 3], [2 << 3], [1 << 3], [0 << 3]], dtype=np.int32)

class Solution3267_CountAlmostEqualPairsIi_Approach1:
    @staticmethod
    def process(n):
        digits = n // POW_TENS
        np.mod(digits, 10, out=digits)
        shifted = digits << SHIFTS
        bcd = np.bitwise_or.reduce(shifted)
        np.bitwise_left_shift(digits, 2, out=shifted)
        count_bits = np.int64(1) << shifted
        counts = np.add.reduce(count_bits)
        return counts, bcd

    @staticmethod
    def can_match(ab, diff_bits):
        diff_bits >>= 7
        lsb = diff_bits & -diff_bits

        offset, diff_bits = np.astype(np.log2(lsb), np.int32), diff_bits ^ lsb
        bits = ab >> offset
        np.bitwise_and(bits, FIFTEEN, out=bits)
        np.bitwise_left_shift(ONE, bits, out=bits)
        key = np.bitwise_or.reduce(bits)

        matches = np.zeros(key.shape, np.bool)
        curr = np.empty(key.shape, dtype=np.int64)
        for _ in range(3):
            np.bitwise_and(diff_bits, -diff_bits, out=lsb)
            offset = np.log2(lsb, casting='unsafe', out=offset)
            np.bitwise_xor(diff_bits, lsb, out=diff_bits)

            np.bitwise_right_shift(ab, offset, out=bits)
            np.bitwise_and(bits, FIFTEEN, out=bits)
            np.bitwise_left_shift(ONE, bits, out=bits)

            np.bitwise_or.reduce(bits, out = curr)
            np.logical_or(matches, key == curr, out=matches)
        return matches

    def countPairs(self, lst: List[int]) -> int:
        counts = Counter(lst)
        nums = np.array(list(counts.items()), dtype=np.int64)

        keys, bcds = Solution3267_CountAlmostEqualPairsIi_Approach1.process(nums[:,0])
        sort_idxs = keys.argsort()
        keys = keys[sort_idxs]
        bcds = bcds[sort_idxs]
        np.take(nums, sort_idxs, axis=0, out=nums)
        _, group_idxs = np.unique(keys, return_index=True)

        res = 0
        counts_col = nums[:,1]
        for i, r_idx in chain(enumerate(group_idxs[1:], 1), ((len(group_idxs), len(keys)),)):
            l_idx = group_idxs[i - 1]
            group_len = r_idx - l_idx
            if group_len < 2:
                continue
            group = bcds[l_idx:r_idx]
            l_idxs, r_idxs = np.triu_indices(group_len, 1, group_len)
            l_nums, r_nums = group[l_idxs], group[r_idxs]
            diffs = l_nums ^ r_nums
            np.add(DIGIT_BITS, diffs, out=diffs)
            np.bitwise_and(CARRY_BITS, diffs, out=diffs)
            diff_counts = np.bitwise_count(diffs)

            bools = diff_counts <= 3
            four_idxs = np.nonzero(diff_counts == 4)
            bools[four_idxs] = Solution3267_CountAlmostEqualPairsIi_Approach1.can_match(np.vstack((l_nums[four_idxs], r_nums[four_idxs])), diffs[four_idxs])

            match_idxs = bools.nonzero()
            cs = counts_col[l_idx:r_idx]
            res += np.sum(cs[l_idxs][match_idxs] * cs[r_idxs][match_idxs])

        return int(res + np.sum(counts_col * counts_col - counts_col >> 1))
```

### 🐍 Python 2: Intuitive | generating atmost 2 swaps with optimised recursion — [`Solution3267_CountAlmostEqualPairsIi_Approach2.py`](./Solution3267_CountAlmostEqualPairsIi_Approach2.py)

#### 📝 Explanation

**Intuition**

Try to use the generalised `generate_atmost_swaps` recursive function to generate almost equal numbers for a given number. Use the frequency of each number for counting number of almost equal pairs.

**Approach**

I've got TLE when i used the recursive function directly so i tweaked it to prevent a few redundant generations and repeated swaps.
I used the `seen` set to store unique generations.
Do not forget to normalise each number to 7 digits by padding with `0`s (because each number <= `9999999` < `10^7`)

**Complexity**

- Time complexity: $$O(n*7^2*maxSwaps)$$, here `maxSwaps` is 2

- Space complexity: $$O(n)$$, `n` is no. of unique permutations

**Observations**

1. `C++` coders : You might get a TLE by passing set as a parameter to the generation function instead try global declaration and clear it using `setName.clear()` method or try reassigning it to an empty set or try `set<T>.swap(setName)`.
2. `Python` coders : You might get a TLE by passing string as a parameter instead consider using a list(reason: less number of str-to-list or list-to-str conversions, mutation friendly). Also consider reinitialising a set using `set()`->$$O(1)$$ instead of `setName.clear()`->$$O(n)$$.

**Note**

- This solution is not a fully optimised one but i feed it as intuitive and beginner friendly. Feel free to share your views and optimisations.

_Explanation source: [original post](https://leetcode.com/problems/count-almost-equal-pairs-ii/solutions/6278781/)_

```python
class Solution3267_CountAlmostEqualPairsIi_Approach2:
    def countPairs(self, nums: List[int]) -> int:
        freq=Counter()

        def generate_atmost_swaps(l,swaps_left,start_index=0):
            if swaps_left<0:return
            seen.add(''.join(l))
            n=len(l)
            for i in range(start_index,n):
                for j in range(i+1,n):
                    if l[i]==l[j]:continue
                    l[i],l[j]=l[j],l[i]
                    generate_atmost_swaps(l,swaps_left-1,i+1)
                    l[i],l[j]=l[j],l[i] # backtrack

        res=0
        for num in nums:
            num=str(num).zfill(7) # normalise to 7 digits
            res+=freq[num]
            seen=set()
            generate_atmost_swaps(list(num),2)
            for x in seen:freq[x]+=1
        return res
```
