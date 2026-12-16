[← Back to Strings](../../README.md)

# 🧩 #1694 — Reformat Phone Number (Python)

## 📖 Problem Statement

You are given a phone number as a string `number`. `number` consists of digits, spaces `' '`, and/or dashes `'-'`.

You would like to reformat the phone number in a certain manner. Firstly, **remove** all spaces and dashes. Then, **group** the digits from left to right into blocks of length 3 **until** there are 4 or fewer digits. The final digits are then grouped as follows:

  * 2 digits: A single block of length 2.
  * 3 digits: A single block of length 3.
  * 4 digits: Two blocks of length 2 each.



The blocks are then joined by dashes. Notice that the reformatting process should **never** produce any blocks of length 1 and produce **at most** two blocks of length 2.

Return _the phone number after formatting._

**Example 1:**
    
    
    **Input:** number = "1-23-45 6"
    **Output:** "123-456"
    **Explanation:** The digits are "123456".
    Step 1: There are more than 4 digits, so group the next 3 digits. The 1st block is "123".
    Step 2: There are 3 digits remaining, so put them in a single block of length 3. The 2nd block is "456".
    Joining the blocks gives "123-456".
    

**Example 2:**
    
    
    **Input:** number = "123 4-567"
    **Output:** "123-45-67"
    **Explanation:** The digits are "1234567".
    Step 1: There are more than 4 digits, so group the next 3 digits. The 1st block is "123".
    Step 2: There are 4 digits left, so split them into two blocks of length 2. The blocks are "45" and "67".
    Joining the blocks gives "123-45-67".
    

**Example 3:**
    
    
    **Input:** number = "123 4-5678"
    **Output:** "123-456-78"
    **Explanation:** The digits are "12345678".
    Step 1: The 1st block is "123".
    Step 2: The 2nd block is "456".
    Step 3: There are 2 digits left, so put them in a single block of length 2. The 3rd block is "78".
    Joining the blocks gives "123-456-78".
    

**Constraints:**

  * `2 <= number.length <= 100`
  * `number` consists of digits and the characters `'-'` and `' '`.
  * There are at least **two** digits in `number`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1694_ReformatPhoneNumber_Approach1_test.py`](../../../../../../test/python/strings/lc_1694_reformat_phone_number/Solution1694_ReformatPhoneNumber_Approach1_test.py) · [`Solution1694_ReformatPhoneNumber_Approach2_test.py`](../../../../../../test/python/strings/lc_1694_reformat_phone_number/Solution1694_ReformatPhoneNumber_Approach2_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution1694_ReformatPhoneNumber_Approach1.py`](./Solution1694_ReformatPhoneNumber_Approach1.py)

#### 📝 Explanation

**Code #1**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #2**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

[Ref](https://leetcode.com/problems/reformat-phone-number/solutions/979806/1-liner-python-java-c-by-stefanpochmann)

_Explanation source: [original post](https://leetcode.com/problems/reformat-phone-number/solutions/8531272/)_

```python
class Solution1694_ReformatPhoneNumber_Approach1:
    def reformatNumber(self, s: str) -> str:
        return '-'.join(findall(r'...(?=..+|$)|..',re.sub(r'\D','',s)))
```

### 🐍 Python 2: 🌟 Simplest Solution Python3 💯🔥 — [`Solution1694_ReformatPhoneNumber_Approach2.py`](./Solution1694_ReformatPhoneNumber_Approach2.py)

```python
class Solution1694_ReformatPhoneNumber_Approach2:
    def reformatNumber(self, number: str) -> str:
        s = [i for i in number if i.isdigit()]
        res = [s[i: i + 3] for i in range(0, len(s), 3)]
        if len(res[-1]) == 1:
            c = res[-2].pop()
            res[-1].insert(0, c)
        return "-".join("".join(i) for i in res)
```
