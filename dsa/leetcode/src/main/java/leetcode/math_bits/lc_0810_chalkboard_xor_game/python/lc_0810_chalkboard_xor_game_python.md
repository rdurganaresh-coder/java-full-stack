[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #810 — Chalkboard XOR Game (Python)

## 📖 Problem Statement

You are given an array of integers `nums` represents the numbers written on a chalkboard.

Alice and Bob take turns erasing exactly one number from the chalkboard, with Alice starting first. If erasing a number causes the bitwise XOR of all the elements of the chalkboard to become `0`, then that player loses. The bitwise XOR of one element is that element itself, and the bitwise XOR of no elements is `0`.

Also, if any player starts their turn with the bitwise XOR of all the elements of the chalkboard equal to `0`, then that player wins.

Return `true` _if and only if Alice wins the game, assuming both players play optimally_.

**Example 1:**
    
    
    **Input:** nums = [1,1,2]
    **Output:** false
    **Explanation:** 
    Alice has two choices: erase 1 or erase 2. 
    If she erases 1, the nums array becomes [1, 2]. The bitwise XOR of all the elements of the chalkboard is 1 XOR 2 = 3. Now Bob can remove any element he wants, because Alice will be the one to erase the last element and she will lose. 
    If Alice erases 2 first, now nums become [1, 1]. The bitwise XOR of all the elements of the chalkboard is 1 XOR 1 = 0. Alice will lose.
    

**Example 2:**
    
    
    **Input:** nums = [0,1]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** true
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] < 2^16`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0810_ChalkboardXorGame_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0810_chalkboard_xor_game/Solution0810_ChalkboardXorGame_Approach1_test.py) · [`Solution0810_ChalkboardXorGame_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0810_chalkboard_xor_game/Solution0810_ChalkboardXorGame_Approach2_test.py) · [`Solution0810_ChalkboardXorGame_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0810_chalkboard_xor_game/Solution0810_ChalkboardXorGame_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0810_ChalkboardXorGame_Approach1.py`](./Solution0810_ChalkboardXorGame_Approach1.py)

```python
class Solution0810_ChalkboardXorGame_Approach1(object):
    def xorGame(self, nums):
        return reduce(operator.xor, nums) == 0 or len(nums) % 2 == 0
```

### 🐍 Python 2: simple explanation — [`Solution0810_ChalkboardXorGame_Approach2.py`](./Solution0810_ChalkboardXorGame_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Alice and Bob take turns erasing exactly one number from the chalkboard, with Alice starting first. If erasing a number causes the bitwise XOR of all the elements of the chalkboard to become 0, then that player loses. The bitwise XOR of one element is that element itself, and the bitwise XOR of no elements is 0.

Also, if any player starts their turn with the bitwise XOR of all the elements of the chalkboard equal to 0, then that player wins.

**Approach**

<!-- Describe your approach to solving the problem. -->
Imagine Alice and Bob are playing a game with a list of numbers.

How the game works:

On your turn, you have to erase exactly one number from the list.

After you erase that number, if the XOR of all the numbers left is zero, you lose.

If when you start your turn, the XOR of all the numbers is already zero, you win already and return true.

First, look at all the numbers together and calculate their XOR.

If the XOR is already zero before Alice starts, then Alice wins immediately and we return true.

If the XOR is not zero at the start, then:

If the list has an even number of numbers, Alice can still win by carefully picking which number to erase. as alice will play optimally and the first chance is hers so she will pick up very carefully which makes her to win.

But if the list has an odd number of numbers and the XOR isn’t zero, then Alice will lose. as we assume both players play optimally means both are intelligent.

---

**IN MORE SIMPLER WORDS TO SAY**

we have three possible ways which are:-

-> if the number of numbers are even then alice wins.
-> if xor of the numbers is 0 then alice wins
-> if any else happens then loses and we have to return false.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/chalkboard-xor-game/solutions/6909829/)_

```python
class Solution0810_ChalkboardXorGame_Approach2:
    def xorGame(self, nums: List[int]) -> bool:
        totalXor = 0
        for value in nums:
            totalXor ^= value

        isXorZero = (totalXor == 0)
        hasEvenLength = (len(nums) % 2 == 0)

        return isXorZero or hasEvenLength
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution0810_ChalkboardXorGame_Approach3.py`](./Solution0810_ChalkboardXorGame_Approach3.py)

```python
class Solution0810_ChalkboardXorGame_Approach3:
    def xorGame(self, nums: list[int]) -> bool:
        xor = 0
        for num in nums:
            xor ^= num
        return xor == 0 or len(nums) % 2 == 0
```
