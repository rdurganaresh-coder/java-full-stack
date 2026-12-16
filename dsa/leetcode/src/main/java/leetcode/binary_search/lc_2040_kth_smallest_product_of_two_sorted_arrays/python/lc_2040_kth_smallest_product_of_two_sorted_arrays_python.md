[← Back to Binary Search](../../README.md)

# 🧩 #2040 — Kth Smallest Product of Two Sorted Arrays (Python)

## 📖 Problem Statement

Given two **sorted 0-indexed** integer arrays `nums1` and `nums2` as well as an integer `k`, return _the_`k^th` _(**1-based**) smallest product of _`nums1[i] * nums2[j]`_where_`0 <= i < nums1.length` _and_`0 <= j < nums2.length`. 

**Example 1:**
    
    
    **Input:** nums1 = [2,5], nums2 = [3,4], k = 2
    **Output:** 8
    **Explanation:** The 2 smallest products are:
    - nums1[0] * nums2[0] = 2 * 3 = 6
    - nums1[0] * nums2[1] = 2 * 4 = 8
    The 2^nd smallest product is 8.
    

**Example 2:**
    
    
    **Input:** nums1 = [-4,-2,0,3], nums2 = [2,4], k = 6
    **Output:** 0
    **Explanation:** The 6 smallest products are:
    - nums1[0] * nums2[1] = (-4) * 4 = -16
    - nums1[0] * nums2[0] = (-4) * 2 = -8
    - nums1[1] * nums2[1] = (-2) * 4 = -8
    - nums1[1] * nums2[0] = (-2) * 2 = -4
    - nums1[2] * nums2[0] = 0 * 2 = 0
    - nums1[2] * nums2[1] = 0 * 4 = 0
    The 6^th smallest product is 0.
    

**Example 3:**
    
    
    **Input:** nums1 = [-2,-1,0,1,2], nums2 = [-3,-1,2,4,5], k = 3
    **Output:** -6
    **Explanation:** The 3 smallest products are:
    - nums1[0] * nums2[4] = (-2) * 5 = -10
    - nums1[0] * nums2[3] = (-2) * 4 = -8
    - nums1[4] * nums2[0] = 2 * (-3) = -6
    The 3^rd smallest product is -6.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 5 * 10^4`
  * `-10^5 <= nums1[i], nums2[j] <= 10^5`
  * `1 <= k <= nums1.length * nums2.length`
  * `nums1` and `nums2` are sorted.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2040_kth_smallest_product_of_two_sorted_arrays/Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1_test.py) · [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2040_kth_smallest_product_of_two_sorted_arrays/Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2_test.py) · [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2040_kth_smallest_product_of_two_sorted_arrays/Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1.py`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1.py)

```python
class Solution2040_KthSmallestProductOfTwoSortedArrays_Approach1:
    def f(self, nums2: List[int], x1: int, v: int) -> int:
        if x1 > 0:
            return bisect_right(nums2, v // x1)
        elif x1 < 0:
            return len(nums2) - bisect_left(nums2, -(-v // x1))
        else:
            return len(nums2) if v >= 0 else 0

    def kthSmallestProduct(
        self, nums1: List[int], nums2: List[int], k: int
    ) -> int:
        n1 = len(nums1)
        left, right = -(10**10), 10**10
        while left <= right:
            mid = (left + right) // 2
            count = 0
            for i in range(n1):
                count += self.f(nums2, nums1[i], mid)
            if count < k:
                left = mid + 1
            else:
                right = mid - 1
        return left
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2.py`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2.py)

```python
class Solution2040_KthSmallestProductOfTwoSortedArrays_Approach2:
    def kthSmallestProduct(
        self, nums1: List[int], nums2: List[int], k: int
    ) -> int:
        n1, n2 = len(nums1), len(nums2)
        pos1, pos2 = 0, 0
        while pos1 < n1 and nums1[pos1] < 0:
            pos1 += 1
        while pos2 < n2 and nums2[pos2] < 0:
            pos2 += 1
        left, right = int(-1e10), int(1e10)
        while left <= right:
            mid = (left + right) // 2
            count = 0
            i1, i2 = 0, pos2 - 1
            while i1 < pos1 and i2 >= 0:
                if nums1[i1] * nums2[i2] > mid:
                    i1 += 1
                else:
                    count += pos1 - i1
                    i2 -= 1
            i1, i2 = pos1, n2 - 1
            while i1 < n1 and i2 >= pos2:
                if nums1[i1] * nums2[i2] > mid:
                    i2 -= 1
                else:
                    count += i2 - pos2 + 1
                    i1 += 1
            i1, i2 = 0, pos2
            while i1 < pos1 and i2 < n2:
                if nums1[i1] * nums2[i2] > mid:
                    i2 += 1
                else:
                    count += n2 - i2
                    i1 += 1
            i1, i2 = pos1, 0
            while i1 < n1 and i2 < pos2:
                if nums1[i1] * nums2[i2] > mid:
                    i1 += 1
                else:
                    count += n1 - i1
                    i2 += 1
            if count < k:
                left = mid + 1
            else:
                right = mid - 1
        return left
```

### 🐍 Python 3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 97.67% 🔥 | 🌟 O(M + N) 🌟 | 🔥 BS + 2P 🔥 — [`Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3.py`](./Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

We are given **two sorted arrays** and a number `k`. Our goal is to **find the** `k-th` smallest **product that can be formed by multiplying an element from the first array with an element from the second**. If we try **to generate all possible products** which can be up to **2.5 billion !**, it would be **too slow**. But here's the trick: **although the** `arrays` are big, **they're sorted**, so we can **binary search for the answer**. Instead of **generating all products**, we can **guess a product** `value` and check whether there are at least `k <= value`. If so, **maybe it's our answer** or something **smaller**; if not, we need to guess a **higher number**. By repeating this process, we **zoom in** on the `k-th` smallest product efficiently. **To do this correctly, we need a fast way** to `count` how many `products <= guess` — and that's **where a helper function comes in, using binary search or two pointers depending on the sign of elements**.

**📜🔢 Approach**

`Step 1` **Prepare for Binary Search**

- Why **binary search ?**
    - Because we are not **searching** in the `arrays` themselves, but in the `value space` | possible `product` values.
- The smallest possible product is `-1e10`, and the largest is `+1e10` **based on constraints**.
- So set:
    - `lo = -1e10`
    - `hi = 1e10`

`Step 2` **Binary Search on Product Value**

- `While lo < hi`
    - Compute mid `= (lo + hi) / 2`
    - Count how many `products ≤ mid` using a **helper function** `countLE(mid)`
    - If the `count < k`
        - it means `mid` is too **small**
        - move right: `lo = mid + 1`
    - Otherwise
        - `mid` could be the `answer` or **too big**
        - move left: `hi = mid`

`Step 3` **How to Count Products ≤ x (Helper Function countLE(x))**

- For every element `a` in `nums1`
    - figure out how **many elements in** `nums2` when multiplied with `a` give a `product ≤ x`.
- **Handle separately**
    - `a > 0`
        - **Binary search** for largest `b` such that `a * b <= x`
    - `a == 0`
        - All **products** are `0`
        - count all if `x >= 0`
    - `a < 0`
        - **Binary search** for smallest `b` such that `a * b <= x`
- Do this for each `a` in `nums1`, and **accumulate the counts**.

`Step 4` **After Binary Search Ends**

- `lo` now holds the **smallest** `product` such that
- at least `k` `products ≤ it`.
- That's our **answer**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Humein diye gaye hain **do sorted arrays** aur ek number `k`. Humaara goal hai ki `k-th` **smallest product dhoondhna hai** jo hum pehle `array` ka ek element aur dusre `array` ka ek element multiply karke bana sakte hain. Agar hum **saare possible products generate karne lagen**, toh wo up to **2.5 billion tak jaa sakte hain!**, jo ki **bahut slow hoga**. Lekin yahan ek trick hai: **chahe arrays bade ho**, lekin kyunki **wo sorted hain**, hum **binary search ka use karke answer find kar sakte hain**. Instead of **har product banane ke**, hum ek **product value guess karenge** aur check karenge ki kya `k` ya usse kam products hain jo `<= value` ho. Agar haan, toh **shayad wahi answer ho** ya fir **kuch aur chhota ho sakta hai**; agar nahi, toh humein **aur bada number guess karna padega**. Yeh process baar-baar repeat karke, hum **efficiently zoom in karte hain** apne `k-th` smallest product pe. **Isko sahi se karne ke liye**, humein ek fast tareeka chahiye hota hai `count` karne ka ki kitne `products <= guess` hain — aur wahi kaam ek **helper function karta hai**, jo **binary search ya two pointers ka use karta hai depending on elements ka sign (positive/negative)**.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Binary Search ke liye tayyari karo**

- Kyun **binary search ?**
    - Kyunki hum `arrays` mein **search nahi kar rahe,** balki `value space` mein kar rahe hain | possible `product` values ke andar.
    - Sabse chhota possible **product** hai `-1e10`, aur sabse bada `+1e10` — yeh constraints ke base pe hai.
- Toh hum set karte hain
    - `lo = -1e10`
    - `hi = 1e10`

`Step 2` **Binary Search lagao Product Value pe**

- `Jab tak lo < hi ho`
    - Mid nikaalo: `mid = (lo + hi) / 2`
    - Count karo kitne `products ≤ mid` hain using ek **helper function** `countLE(mid)`
    - Agar `count < k` hai
        - iska matlab `mid` abhi bhi **chhota** hai
        - right jao: `lo = mid + 1`
    - Warna
        - `mid` answer ho sakta hai ya fir **zyada bada**
        - left jao: `hi = mid`

`Step 3` **Kaise count karein Products ≤ x (Helper Function countLE(x))**

- Har element `a` ke liye in `nums1`
    - check karo kitne `nums2` ke elements ke saath `a` ka product `≤ x` ban raha hai
* **Alag alag cases handle karo**:
    - `a > 0`
        - **Binary search** karo largest `b` ke liye jisme `a * b <= x`
    - `a == 0`
        - Saare products `0` honge
        - Agar `x >= 0` hai, toh count mein sabko le lo
    - `a < 0`
        - **Binary search** karo smallest `b` ke liye jisme `a * b <= x`
- Ye process har `a` ke liye repeat karo in `nums1`, aur **counts ko accumulate** kar lo

`Step 4` **Jab Binary Search Khatam ho jaaye**

-   `lo` ke paas ab woh **smallest** product hoga jiske
  `≤` hone wale products ki count at least `k` hai
-   Wahi hai humara **final answer**

**⏳📊 Complexity**

- **Time Complexity** : $$O(N + M)$$
- **Space Complexity** : $$O(1)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-product-of-two-sorted-arrays/solutions/6882686/)_

```python
class Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3:
    def kthSmallestProduct(self, nums1: List[int], nums2: List[int], k: int) -> int:
        # Step 1: Ensure nums1 is the smaller array to optimize performance
        if len(nums1) > len(nums2):
            return self.kthSmallestProduct(nums2, nums1, k)

        # Step 2: Define the binary search range for possible product values
        lo, hi = -10**10, 10**10  # large enough to cover all product cases

        # Step 3: Perform binary search to find the kth smallest product
        while lo < hi:
            mid = (lo + hi) // 2

            # Step 4: Count number of products <= mid using helper function
            count = self.countLE(mid, nums1, nums2)

            # Step 5: Adjust search bounds based on count
            if count < k:
                lo = mid + 1  # we need a larger product
            else:
                hi = mid      # try a smaller or same product

        # Step 6: Return the kth smallest product
        return lo

    def countLE(self, x: int, A: List[int], B: List[int]) -> int:
        # Step 1: Initialize counter
        count = 0
        n = len(B)

        # Step 2: Handle the case when x >= 0
        if x >= 0:
            jPos = n - 1
            jNeg = n - 1

            for a in A:
                if a > 0:
                    # Count B[j] such that a * B[j] <= x
                    while jPos >= 0 and a * B[jPos] > x:
                        jPos -= 1
                    count += jPos + 1
                elif a == 0:
                    # All products with 0 are 0 <= x
                    count += n
                else:
                    # a < 0 and x >= 0
                    while jNeg >= 0 and a * B[jNeg] <= x:
                        jNeg -= 1
                    count += n - 1 - jNeg

        # Step 3: Handle the case when x < 0
        else:
            jPos = 0
            jNeg = 0

            for a in A:
                if a > 0:
                    while jPos < n and a * B[jPos] <= x:
                        jPos += 1
                    count += jPos
                elif a == 0:
                    # 0 * B[j] > x (since x is negative), so count += 0
                    continue
                else:
                    while jNeg < n and a * B[jNeg] > x:
                        jNeg += 1
                    count += n - jNeg

        # Step 4: Return total number of products <= x
        return count
```
