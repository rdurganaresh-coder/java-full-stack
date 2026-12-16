[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2469 — Convert the Temperature (Python)

## 📖 Problem Statement

You are given a non-negative floating point number rounded to two decimal places `celsius`, that denotes the **temperature in Celsius**.

You should convert Celsius into **Kelvin** and **Fahrenheit** and return it as an array `ans = [kelvin, fahrenheit]`.

Return _the array`ans`. _Answers within `10^-5` of the actual answer will be accepted.

**Note that:**

  * `Kelvin = Celsius + 273.15`
  * `Fahrenheit = Celsius * 1.80 + 32.00`



**Example 1:**
    
    
    **Input:** celsius = 36.50
    **Output:** [309.65000,97.70000]
    **Explanation:** Temperature at 36.50 Celsius converted in Kelvin is 309.65 and converted in Fahrenheit is 97.70.
    

**Example 2:**
    
    
    **Input:** celsius = 122.11
    **Output:** [395.26000,251.79800]
    **Explanation:** Temperature at 122.11 Celsius converted in Kelvin is 395.26 and converted in Fahrenheit is 251.798.
    

**Constraints:**

  * `0 <= celsius <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2469_ConvertTheTemperature_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2469_convert_the_temperature/Solution2469_ConvertTheTemperature_Approach1_test.py) · [`Solution2469_ConvertTheTemperature_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2469_convert_the_temperature/Solution2469_ConvertTheTemperature_Approach2_test.py) · [`Solution2469_ConvertTheTemperature_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2469_convert_the_temperature/Solution2469_ConvertTheTemperature_Approach3_test.py)

### 🐍 Python 1: Beats 100% 💯 | Clean & Simple ✨ | Easy Explanation 🧠 | Efficient ⚡ — [`Solution2469_ConvertTheTemperature_Approach1.py`](./Solution2469_ConvertTheTemperature_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to convert a temperature from Celsius to both Kelvin and Fahrenheit scales. We need to apply the standard temperature conversion formulas and return both results in an array. The conversions are straightforward mathematical transformations using well-established constants.

**Approach**

We'll use direct formula application:
1. **Kelvin conversion**: Add 273.15 to Celsius (K = C + 273.15)
2. **Fahrenheit conversion**: Apply the formula F = C × 1.8 + 32
3. **Dual calculation**: Perform both conversions independently
4. **Array packaging**: Return results as [Kelvin, Fahrenheit] in the specified order
5. **Precision handling**: Use floating-point arithmetic to maintain decimal precision

This approach applies the standard physics formulas for temperature scale conversion.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time arithmetic operations regardless of input value.

- Space complexity: $$O(1)$$
  We use only constant space for the calculations and result array.

_Explanation source: [original post](https://leetcode.com/problems/convert-the-temperature/solutions/7224601/)_

```python
class Solution2469_ConvertTheTemperature_Approach1(object):
    def convertTemperature(self, celsius):
        Kelvin = celsius + 273.15
        Fahrenheit = celsius * 1.80 + 32.00
        return [Kelvin, Fahrenheit]
```

### 🐍 Python 2: 2469. Convert the Temperature, Time complexity: O(1), Space complexity: O(1) — [`Solution2469_ConvertTheTemperature_Approach2.py`](./Solution2469_ConvertTheTemperature_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/convert-the-temperature/solutions/6172384/)_

```python
class Solution2469_ConvertTheTemperature_Approach2:
    def convertTemperature(self, celsius):
        return [celsius + 273.15, celsius * 1.80 + 32.00]
```

### 🐍 Python 3: Beginner Friendly 📚|| Concise Code💡|| O(1) || 2 liner + 1 liner — [`Solution2469_ConvertTheTemperature_Approach3.py`](./Solution2469_ConvertTheTemperature_Approach3.py)

#### 📝 Explanation

**Intuition**

We’re given a temperature in **Celsius** and asked to convert it into two widely used temperature scales: **Kelvin** and **Fahrenheit**. Both conversions are direct mathematical transformations using well-known formulas, so no loops or extra data structures are required.

- **Kelvin** is an absolute temperature scale, so converting from Celsius simply requires adding a constant offset.

- **Fahrenheit** uses a different scale size and zero point, requiring both a multiplication and an addition.

Since the input is a single number and the formulas are constant-time operations, the solution is straightforward and efficient.

**Approach**

- Create a `Solution` class to hold the conversion logic.
- Create a method `convertTemperature(celsius)` to:
    1. Convert *Celsius* to *Kelvin* by celsius  $$+ 273.15$$
    2. Convert *Celsius* to *Fahrenheit* by celsius $$× 1.8 + 32$$
- Return both results together.
**Step By Step**

**Kelvin Conversion**

$$$K = C + 273.15$$$

This moves the Celsius scale to the Kelvin scale, with absolute zero at 0K.

**Fahrenheit Conversion**

$$$𝐹 = 𝐶 × 1.8 + 32$$$

This takes into account the difference in scales and the offset between the two scales.

**Return Value**

Return the results as a tuple (or list, depending on preference) containing:
- Temperature in Kelvin
- Temperature in Fahrenheit

**Complexity**

| Aspect           | Complexity |
| ---------------- | ---------- |
| Time Complexity  | **O(1)**   |
| Space Complexity | **O(1)**   |

After solving this **problem**, a *good* next step is this problem:
- [Calulate Money In Leetcode Bank](https://leetcode.com/problems/calculate-money-in-leetcode-bank/description/)

If you are ready for a more **harder** problem, try this:
- [Pow(x, n)](https://leetcode.com/problems/powx-n/description/)
**Please Upvote; if found helpful**

--- Version three solution **UPDATED** from **Pascal** ---

_Explanation source: [original post](https://leetcode.com/problems/convert-the-temperature/solutions/6299664/)_

```python
class Solution2469_ConvertTheTemperature_Approach3:
    def convertTemperature(self, celsius):
        kelvin, fahrenheit = celsius + 273.15, celsius * 1.80 + 32.00 
        return kelvin, fahrenheit
```
