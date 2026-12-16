[← Back to Matrices & Grids](../../README.md)

# 🧩 #2125 — Number of Laser Beams in a Bank (Python)

## 📖 Problem Statement

Anti-theft security devices are activated inside a bank. You are given a **0-indexed** binary string array `bank` representing the floor plan of the bank, which is an `m x n` 2D matrix. `bank[i]` represents the `i^th` row, consisting of `'0'`s and `'1'`s. `'0'` means the cell is empty, while`'1'` means the cell has a security device.

There is **one** laser beam between any **two** security devices **if both** conditions are met:

  * The two devices are located on two **different rows** : `r_1` and `r_2`, where `r_1 < r_2`.
  * For **each** row `i` where `r_1 < i < r_2`, there are **no security devices** in the `i^th` row.



Laser beams are independent, i.e., one beam does not interfere nor join with another.

Return _the total number of laser beams in the bank_.

**Example 1:**

![](../java/images/lc_2125_number_of_laser_beams_in_a_bank_img1.jpg)
    
    
    **Input:** bank = ["011001","000000","010100","001000"]
    **Output:** 8
    **Explanation:** Between each of the following device pairs, there is one beam. In total, there are 8 beams:
     * bank[0][1] -- bank[2][1]
     * bank[0][1] -- bank[2][3]
     * bank[0][2] -- bank[2][1]
     * bank[0][2] -- bank[2][3]
     * bank[0][5] -- bank[2][1]
     * bank[0][5] -- bank[2][3]
     * bank[2][1] -- bank[3][2]
     * bank[2][3] -- bank[3][2]
    Note that there is no beam between any device on the 0^th row with any on the 3^rd row.
    This is because the 2^nd row contains security devices, which breaks the second condition.
    

**Example 2:**

![](../java/images/lc_2125_number_of_laser_beams_in_a_bank_img2.jpg)
    
    
    **Input:** bank = ["000","111","000"]
    **Output:** 0
    **Explanation:** There does not exist two devices located on two different rows.
    

**Constraints:**

  * `m == bank.length`
  * `n == bank[i].length`
  * `1 <= m, n <= 500`
  * `bank[i][j]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2125_NumberOfLaserBeamsInABank_Approach1_test.py`](../../../../../../test/python/matrix/lc_2125_number_of_laser_beams_in_a_bank/Solution2125_NumberOfLaserBeamsInABank_Approach1_test.py) · [`Solution2125_NumberOfLaserBeamsInABank_Approach2_test.py`](../../../../../../test/python/matrix/lc_2125_number_of_laser_beams_in_a_bank/Solution2125_NumberOfLaserBeamsInABank_Approach2_test.py) · [`Solution2125_NumberOfLaserBeamsInABank_Approach3_test.py`](../../../../../../test/python/matrix/lc_2125_number_of_laser_beams_in_a_bank/Solution2125_NumberOfLaserBeamsInABank_Approach3_test.py)

### 🐍 Python 1: multiplicative principle of counting — [`Solution2125_NumberOfLaserBeamsInABank_Approach1.py`](./Solution2125_NumberOfLaserBeamsInABank_Approach1.py)

#### 📝 Explanation

Done before.
Although it is labeled medium, for those who know the multiplicative principle of counting, the problem is the implementation of the following formula.
$$
sum=\sum_{devices>0}devices*prev
$$
where $prev$ denote the previous devices>0.
**Approach**

<!-- Describe your approach to solving the problem. -->
Implement this formula

[Please turn on English subtitles if necessary]

C++, Python & C codes are implememted.

2nd C++ code, thanks to @wawaroutas pointing out his solution, is using exchange which is more efficient.

2nd Python code is 1-liner.

Add a Java code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nm)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

**Code|C code 0ms beats 100%**

**C++ using exchange**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/number-of-laser-beams-in-a-bank/solutions/7303903/)_

```python
class Solution2125_NumberOfLaserBeamsInABank_Approach1:
    def numberOfBeams(self, bank: List[str]) -> int:
        ans=0
        prev=0
        for row in bank:
            dev=row.count('1')
            if dev>0:
                ans+=dev*prev
                prev=dev
        return ans
```

### 🐍 Python 2: Beats 100% | Explained — [`Solution2125_NumberOfLaserBeamsInABank_Approach2.py`](./Solution2125_NumberOfLaserBeamsInABank_Approach2.py)

#### 📝 Explanation

**Explanation**

The problem is about counting laser beams between security devices in a bank. A beam is formed between two devices in different rows if all rows in between are empty.

The code counts the total beams efficiently by keeping track of devices in the last non-empty row and multiplying with the current row's devices.

**Line 1:** Defines a class named Solution to contain the method for counting laser beams.

        class Solution:

**Line 2:** Defines the method numberOfBeams which takes a list of strings bank and returns an integer.

        def numberOfBeams(self, bank: List[str]) -> int:

**Line 3:** Initializes beams to store the total number of laser beams and prev to store the count of devices in the last non-empty row.

        beams, prev = 0, 0

**Line 4:** Starts looping through each row in the bank.

        for row in bank:

**Line 5:** Counts how many devices ("1") are in the current row.

        devices = row.count("1")

**Line 6:** Checks if the current row has any devices. If not, it skips the row.

        if devices:

**Line 7:** Adds the beams formed between the current row and the last non-empty row. Each device in the previous row can form a beam with every device in the current row.

        beams += prev * devices

**Line 8:** Updates prev to the current row's device count, so it can be used for the next non-empty row.

        prev = devices

**Line 9:** Returns the total number of beams.

        return beams

___

**Complexity**

- **Time complexity:** O(m × n) - m = number of rows, n = number of columns. Each row is scanned to count devices.

- **Space complexity:** O(1) - Only a few variables are used (beams, prev, devices), no extra data structures.

_Explanation source: [original post](https://leetcode.com/problems/number-of-laser-beams-in-a-bank/solutions/7303945/)_

```python
class Solution2125_NumberOfLaserBeamsInABank_Approach2:
    def numberOfBeams(self, bank: List[str]) -> int:
        beams, prev = 0, 0
        for row in bank:
            devices = row.count("1")
            if devices:
                beams += prev * devices
                prev = devices
        return beams
```

### 🐍 Python 3: 🔥 String.count() + Consecutive Row Multiplication | Laser Beams Explained in Python 💥 — [`Solution2125_NumberOfLaserBeamsInABank_Approach3.py`](./Solution2125_NumberOfLaserBeamsInABank_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

The main idea is to count the **number of security devices ('1's)** in each row that actually contains devices.
A **laser beam** can only exist between two consecutive rows that have devices — empty rows break the connection.
So, if row `i` has `a` devices and the next non-empty row has `b` devices, then there are `a * b` beams between them.

---

**🧩 Approach**

1. Traverse through each row of the bank and count the number of `'1'`s.
2. Ignore rows that have zero devices.
3. Store the counts of each non-empty row in a list `interList`.
4. For every **pair of consecutive non-empty rows**, multiply their device counts and add the result to the total beam count.
5. Return the total number of beams.

---

**⏱️ Complexity**

- **Time Complexity:** `O(m * n)` — where `m` is the number of rows and `n` is the number of columns (since we count '1's in each row).
- **Space Complexity:** `O(m)` — for storing the counts of non-empty rows.

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-laser-beams-in-a-bank/solutions/7304241/)_

```python
class Solution2125_NumberOfLaserBeamsInABank_Approach3:
    def numberOfBeams(self, bank: List[str]) -> int:

        interList = []

        for element in bank:

            if (element.count('1') != 0):
                interList.append(element.count('1'))

        beamCount = 0

        if (len(interList) == 1):
            return beamCount
        else:

            i = 0
            while (i < len(interList) - 1):

                beamCount += interList[i] * interList[i + 1]
                i += 1

        return beamCount
```
