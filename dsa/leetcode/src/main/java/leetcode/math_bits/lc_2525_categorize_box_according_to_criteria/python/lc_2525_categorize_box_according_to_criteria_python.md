[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2525 — Categorize Box According to Criteria (Python)

## 📖 Problem Statement

Given four integers `length`, `width`, `height`, and `mass`, representing the dimensions and mass of a box, respectively, return _a string representing the**category** of the box_.

  * The box is `"Bulky"` if: 
    * **Any** of the dimensions of the box is greater or equal to `10^4`.
    * Or, the **volume** of the box is greater or equal to `10^9`.
  * If the mass of the box is greater or equal to `100`, it is `"Heavy".`
  * If the box is both `"Bulky"` and `"Heavy"`, then its category is `"Both"`.
  * If the box is neither `"Bulky"` nor `"Heavy"`, then its category is `"Neither"`.
  * If the box is `"Bulky"` but not `"Heavy"`, then its category is `"Bulky"`.
  * If the box is `"Heavy"` but not `"Bulky"`, then its category is `"Heavy"`.



**Note** that the volume of the box is the product of its length, width and height.

**Example 1:**
    
    
    **Input:** length = 1000, width = 35, height = 700, mass = 300
    **Output:** "Heavy"
    **Explanation:** 
    None of the dimensions of the box is greater or equal to 10^4. 
    Its volume = 24500000 <= 10^9. So it cannot be categorized as "Bulky".
    However mass >= 100, so the box is "Heavy".
    Since the box is not "Bulky" but "Heavy", we return "Heavy".

**Example 2:**
    
    
    **Input:** length = 200, width = 50, height = 800, mass = 50
    **Output:** "Neither"
    **Explanation:** 
    None of the dimensions of the box is greater or equal to 10^4.
    Its volume = 8 * 10^6 <= 10^9. So it cannot be categorized as "Bulky".
    Its mass is also less than 100, so it cannot be categorized as "Heavy" either. 
    Since its neither of the two above categories, we return "Neither".

**Constraints:**

  * `1 <= length, width, height <= 10^5`
  * `1 <= mass <= 10^3`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2525_CategorizeBoxAccordingToCriteria_test.py`](../../../../../../test/python/math_bits/lc_2525_categorize_box_according_to_criteria/Solution2525_CategorizeBoxAccordingToCriteria_test.py)

### 🐍 Python 1: Bulky and Heavy Flags | C++ Java Python JS — [`Solution2525_CategorizeBoxAccordingToCriteria.py`](./Solution2525_CategorizeBoxAccordingToCriteria.py)

#### 📝 Explanation

**Intuition**

**The four categories are just two yes/no questions.** Is the box bulky, and is it heavy? Answer each one on its own, then the pair of answers picks exactly one of "Both", "Bulky", "Heavy" or "Neither".

**Approach**

Start a `long long x` at `l` and multiply in `h` and `w` to get the volume. Set `isb` if any side is at least 10,000 or `x` is at least $10^9$, and `ish` if `m` is at least 100. Then:

- both flags: "Both"
- neither flag: "Neither"
- only `isb`: "Bulky"
- only `ish`: "Heavy"

For `length = 1000, width = 35, height = 700, mass = 300`, no side reaches 10,000 and the volume is 24,500,000, under $10^9$, so the box is not bulky. The mass 300 is at least 100, so the answer is **"Heavy"**.

*Why start `x` as a `long long`?* The sides go up to $10^5$, so the volume can reach $10^{15}$. Two sides alone can reach $10^{10}$, which already overflows a 32-bit `int`. Because `x` is 64-bit before the first multiplication, every product is computed in 64 bits.

*Why is the side check needed when the volume check exists?* A box of `10000 x 1 x 1` has volume 10,000, far below $10^9$, yet it is bulky because one side reaches $10^4$.

**Complexity**

- Time complexity: $O(1)$
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/categorize-box-according-to-criteria/solutions/8602079/)_

```python
class Solution2525_CategorizeBoxAccordingToCriteria:
    def categorizeBox(self, length: int, width: int, height: int, mass: int) -> str:
        isb, ish = False, False
        x = length
        x *= height
        x *= width
        if length >= 10000 or width >= 10000 or height >= 10000 or x >= 1000000000:
            isb = True
        if mass >= 100:
            ish = True
        if isb and ish:
            return "Both"
        if not isb and not ish:
            return "Neither"
        if isb:
            return "Bulky"
        return "Heavy"
```
