[← Back to Backtracking](../../README.md)

# 🧩 #816 — Ambiguous Coordinates (Python)

## 📖 Problem Statement

We had some 2-dimensional coordinates, like `"(1, 3)"` or `"(2, 0.5)"`. Then, we removed all commas, decimal points, and spaces and ended up with the string s.

  * For example, `"(1, 3)"` becomes `s = "(13)"` and `"(2, 0.5)"` becomes `s = "(205)"`.



Return _a list of strings representing all possibilities for what our original coordinates could have been_.

Our original representation never had extraneous zeroes, so we never started with numbers like `"00"`, `"0.0"`, `"0.00"`, `"1.0"`, `"001"`, `"00.01"`, or any other number that can be represented with fewer digits. Also, a decimal point within a number never occurs without at least one digit occurring before it, so we never started with numbers like `".1"`.

The final answer list can be returned in any order. All coordinates in the final answer have exactly one space between them (occurring after the comma.)

**Example 1:**
    
    
    **Input:** s = "(123)"
    **Output:** ["(1, 2.3)","(1, 23)","(1.2, 3)","(12, 3)"]
    

**Example 2:**
    
    
    **Input:** s = "(0123)"
    **Output:** ["(0, 1.23)","(0, 12.3)","(0, 123)","(0.1, 2.3)","(0.1, 23)","(0.12, 3)"]
    **Explanation:** 0.0, 00, 0001 or 00.01 are not allowed.
    

**Example 3:**
    
    
    **Input:** s = "(00011)"
    **Output:** ["(0, 0.011)","(0.001, 1)"]
    

**Constraints:**

  * `4 <= s.length <= 12`
  * `s[0] == '('` and `s[s.length - 1] == ')'`.
  * The rest of `s` are digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0816_AmbiguousCoordinates_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0816_ambiguous_coordinates/Solution0816_AmbiguousCoordinates_Approach1_test.py) · [`Solution0816_AmbiguousCoordinates_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0816_ambiguous_coordinates/Solution0816_AmbiguousCoordinates_Approach2_test.py)

### 🐍 Python 1: Ambiguous Coordinates: A Geometric Projection and Constraint Manifold — [`Solution0816_AmbiguousCoordinates_Approach1.py`](./Solution0816_AmbiguousCoordinates_Approach1.py)

#### 📝 Explanation

In the paper "Del Pezzo surfaces of degree 6 over an arbitrary field," Mark Blunk explores how complex surfaces can be characterized by a pair of separable algebras and their behavior under field extensions. If we view the **Ambiguous Coordinates** problem through a similar lens, we can treat the input string not just as text, but as a **Coordinate Manifold** that we are attempting to project into a valid 2D space.

**Intuition: Projection and Exceptional Curves**

In algebraic geometry, a del Pezzo surface is often understood by blowing up points or projecting onto factor spaces like $\mathbb{P}^1 \times \mathbb{P}^1$. In this problem:
1. **The Split (The Projection)**: We first split the 1D string into two parts, $x$ and $y$. This is our projection from a higher-dimensional string into a 2-dimensional coordinate space.
2. **The Decimal (The Exceptional Lines)**: Placing a decimal point is like identifying the "lines" on the surface. Most positions are "singular" (invalid due to leading/trailing zero rules), but a specific subset of positions creates "rational points" (valid numbers).

**The "Algebraic" Implementation**

By treating the validity of each coordinate as a **Boolean Field**, we can efficiently filter the results. We ensure that our "representation" never contains extraneous zeroes, mirroring Blunk's requirement for "separable" and "well-defined" algebras.

**Deeper dive**

- **Subspace Independence**: Just as Blunk's degree 6 surfaces can be split into properties of independent algebras, we treat the $x$ and $y$ coordinates as independent subspaces. The validity of $x$ does not depend on $y$, allowing us to solve them separately before combining them.
- **Minimal Energy Path**: By filtering for "extraneous zeroes" early, we are essentially looking for the **primitive representation** of the number. We avoid "redundant coordinates" (like `00.1` or `1.0`), which keeps our solution set geometrically clean.
- **Structural Alignment**: This approach avoids a complex "search tree" by recognizing that the problem is a **Cartesian Product of valid states**.

By framing "Ambiguous Coordinates" as a search for valid points in a product space, we transform a simple string manipulation task into a disciplined exercise in **Coordinate Geometry and Constraint Satisfaction**.

_Explanation source: [original post](https://leetcode.com/problems/ambiguous-coordinates/solutions/8041713/)_

```python
class Solution0816_AmbiguousCoordinates_Approach1:
    def ambiguousCoordinates(self, s: str) -> List[str]:
        s = s[1:-1] # Remove parentheses

        def get_valid_numbers(num_str):
            """Returns a list of valid decimal/integer representations."""
            res = []
            for i in range(1, len(num_str) + 1):
                left = num_str[:i]
                right = num_str[i:]

                # Blunk-style Constraint Check:
                # 1. No leading zeros unless it's just "0" or "0.xxx"
                if (len(left) > 1 and left.startswith('0')) or \
                   (right.endswith('0')):
                    continue

                if not right: # It's an integer
                    res.append(left)
                else: # It's a decimal
                    res.append(f"{left}.{right}")
            return res

        final_results = []
        # Split the coordinate 'manifold' into two halves (x, y)
        for i in range(1, len(s)):
            x_options = get_valid_numbers(s[:i])
            y_options = get_valid_numbers(s[i:])

            # Cartesian Product of valid states
            for x in x_options:
                for y in y_options:
                    final_results.append(f"({x}, {y})")

        return final_results
```

### 🐍 Python 2: 2 python approaches: enumeration and backtracking  — [`Solution0816_AmbiguousCoordinates_Approach2.py`](./Solution0816_AmbiguousCoordinates_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ambiguous-coordinates/solutions/8149257/)_

```python
class Solution0816_AmbiguousCoordinates_Approach2:
    def ambiguousCoordinates(self, s: str) -> List[str]:
        content = s[1:-1]  # Remove parentheses
        n = len(content)
        result = []

        for i in range(1, n):  # Split position for comma
            left_part = content[:i]
            right_part = content[i:]

            left_valid = self.generate_valid_decimals(left_part)
            right_valid = self.generate_valid_decimals(right_part)

            for x in left_valid:
                for y in right_valid:
                    result.append(f"({x}, {y})")

        return result

    def generate_valid_decimals(self, s):
        valid_list = []
        # Option 1: No decimal point
        if self.is_valid_format(s):
            valid_list.append(s)

        # Option 2: Try decimal at each position
        for i in range(1, len(s)):
            candidate = s[:i] + "." + s[i:]
            if self.is_valid_format(candidate):
                valid_list.append(candidate)

        return valid_list

    def is_valid_decimal(self, s):
        try:
            float(s)
            return True
        except ValueError:
            return False

    def is_valid_format(self, s):
        # check if substring is valid
        not_starts_with_zero = not s.startswith("0")
        starts_not_ends_with_zero = s.startswith("0") and not s.endswith("0")
        one_digit_long = (len(s) == 1)
        substr_valid = not_starts_with_zero or starts_not_ends_with_zero or one_digit_long
        if not substr_valid:
            return False

        # check if decimal position is valid
        if one_digit_long and s == ".":
            return False

        if s.startswith("0") and len(s) > 1 and s[1] != ".":
            return False

        if s.endswith("0") and "." in s:
            return False

        return self.is_valid_decimal(s)
```
