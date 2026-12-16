[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3021 — Alice and Bob Playing Flower Game (Python)

## 📖 Problem Statement

Alice and Bob are playing a turn-based game on a field, with two lanes of flowers between them. There are `x` flowers in the first lane between Alice and Bob, and `y` flowers in the second lane between them.

![](../java/images/lc_3021_alice_and_bob_playing_flower_game_img1.png)

The game proceeds as follows:

  1. Alice takes the first turn.
  2. In each turn, a player must choose either one of the lane and pick one flower from that side.
  3. At the end of the turn, if there are no flowers left at all in either lane, the **current** player captures their opponent and wins the game.



Given two integers, `n` and `m`, the task is to compute the number of possible pairs `(x, y)` that satisfy the conditions:

  * Alice must win the game according to the described rules.
  * The number of flowers `x` in the first lane must be in the range `[1,n]`.
  * The number of flowers `y` in the second lane must be in the range `[1,m]`.



Return _the number of possible pairs_ `(x, y)` _that satisfy the conditions mentioned in the statement_.

**Example 1:**
    
    
    **Input:** n = 3, m = 2
    **Output:** 3
    **Explanation:** The following pairs satisfy conditions described in the statement: (1,2), (3,2), (2,1).
    

**Example 2:**
    
    
    **Input:** n = 1, m = 1
    **Output:** 0
    **Explanation:** No pairs satisfy the conditions described in the statement.
    

**Constraints:**

  * `1 <= n, m <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3021_AliceAndBobPlayingFlowerGame_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3021_alice_and_bob_playing_flower_game/Solution3021_AliceAndBobPlayingFlowerGame_Approach1_test.py) · [`Solution3021_AliceAndBobPlayingFlowerGame_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3021_alice_and_bob_playing_flower_game/Solution3021_AliceAndBobPlayingFlowerGame_Approach2_test.py) · [`Solution3021_AliceAndBobPlayingFlowerGame_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3021_alice_and_bob_playing_flower_game/Solution3021_AliceAndBobPlayingFlowerGame_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3021_AliceAndBobPlayingFlowerGame_Approach1.py`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach1.py)

```python
class Solution3021_AliceAndBobPlayingFlowerGame_Approach1:
    def flowerGame(self, n: int, m: int) -> int:
        return (m * n) // 2
```

### 🐍 Python 2: number of x+y=odd||beats 100% — [`Solution3021_AliceAndBobPlayingFlowerGame_Approach2.py`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The answer is `(n*m)//2` Why? Consider the set
$U=\{ (x, y)|x\in [1, n]\cap Z, y\in[1, m]\cap Z\}$
The set Alice can win is in fact $A=\{ (x,y)\in U|x+y\equiv 1\pmod{2}\}$, the answer is the cardinality of $A.$ Think of the chessboard.

**Approach**

<!-- Describe your approach to solving the problem. -->
 `(n*m)//2` in different languages
Add Rust solution `(n as i64)*(m as i64)>>1 `
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(1)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/alice-and-bob-playing-flower-game/solutions/7132997/)_

```python
class Solution3021_AliceAndBobPlayingFlowerGame_Approach2:
    def flowerGame(self, n: int, m: int) -> int:
        return n*m//2
```

### 🐍 Python 3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥PARITY 🔥 | 🌟 0 MS & O(1) 🌟 | 🔥 4 LINER 🔥 — [`Solution3021_AliceAndBobPlayingFlowerGame_Approach3.py`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach3.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

The **key intuition is that the winner is determined solely by the parity of the total flowers** `x + y`, since each player can only remove **exactly one flower per turn**; if the `sum` is `odd`, Alice wins because she starts **first and will always make the final move**, while if the `sum` is `even`, Bob wins since Alice’s first move leaves an `odd` total and Bob will then get the **last flower**. Thus, Alice’s winning positions correspond exactly to those pairs `x, y` where `x + y` is `odd`, which happens when **one lane has an** `odd` `count` and the other has an `even count`. Therefore, the problem reduces to **counting all such pairs: the number of ways to pick** odd `x` with even `y` plus the number of ways to **pick even** `x` with odd `y`, which can be directly **calculated using integer division formulas for counting odd and even numbers** in `[1, n]` and `[1, m]`

**📜🔢 Approach**

`Step 1` **Count odds and evens in x**
- Compute `odd` numbers and `even` numbers **are in the range** `[1, n]`.
    - `oddX = (n + 1) // 2`
	- `evenX = n // 2`

`Step 2` **Count odds and evens in y**
- Compute `odd` numbers and `even` numbers **are in the range** `[1, m]`.
	- `oddY = (m + 1) // 2`
	- `evenY = m // 2`

`Step 3` **Identify winning condition**
- **Alice wins if and only if** `x + y` is `odd`, which happens when
	- `x` is `odd` and `y` is `even`, OR
	- `x` is `even` and `y` is `odd`.

`Step 4` **Count winning pairs**
- **Calculate the number of such pairs**
    - `ans = (oddX * evenY) + (evenX * oddY)`

`Step 5` **Return result**
- Return `ans` as the final `count` of pairs **where Alice wins**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

The **key intuition yeh hai ki winner sirf total flowers** `x + y` ki **parity pe depend karta hai**, kyunki har player har turn me **exactly ek flower hi hata sakta hai**; agar `sum` `odd` hai, to Alice jeetegi kyunki woh **pehle start karti hai aur hamesha last move uska hoga**, jabki agar `sum` `even` hai, to Bob jeetega kyunki Alice ka pehla move total ko `odd` bana dega aur phir Bob ko **last flower milega**. Isiliye, Alice ke winning positions wahi pairs `x, y` honge jahan `x + y` `odd` hai, jo tab hota hai jab **ek lane me** `odd` `count` ho aur dusre me `even count`. Is tarah problem reduce ho jata hai **sabhi aise pairs count karne pe: jitne tareeke se odd `x` ke saath even `y` choose kiya jaa sake + jitne tareeke se even** `x` ke saath odd `y` choose kiya jaa sake, jisko directly **integer division formulas use karke calculate kiya jaa sakta hai jo odd aur even numbers count karte hain** `[1, n]` aur `[1, m]` me.

**🚀🛠️ Takneeki Rasta**

`Step 1` **x me odds aur evens gino**
- Compute karo `odd` numbers aur `even` numbers **range** `[1, n]` me hain.
    - `oddX = (n + 1) // 2`
    - `evenX = n // 2`

`Step 2` **y me odds aur evens gino**
- Compute karo `odd` numbers aur `even` numbers **range** `[1, m]` me hain.
    - `oddY = (m + 1) // 2`
    - `evenY = m // 2`

`Step 3` **Winning condition identify karo**
- **Alice tabhi jeetegi jab** `x + y` `odd` ho, jo tab hota hai jab
    - `x` `odd` ho aur `y` `even` ho, YA
    - `x` `even` ho aur `y` `odd` ho.

`Step 4` **Winning pairs count karo**
- **In pairs ki ginti nikalo**
    - `ans = (oddX * evenY) + (evenX * oddY)`

`Step 5` **Result return karo**
- `ans` return karo jo final `count` hai un **pairs ka jahan Alice jeetegi**.

**⏳📊 Complexity**

- **Time Complexity** : $$O(1)$$
- **Space Complexity** : $$O(1)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/alice-and-bob-playing-flower-game/solutions/7133127/)_

```python
class Solution3021_AliceAndBobPlayingFlowerGame_Approach3:
    def flowerGame(self, n: int, m: int) -> int:
        # Step 1: Count odds and evens in range [1, n]
        oddX = (n + 1) // 2
        evenX = n // 2

        # Step 2: Count odds and evens in range [1, m]
        oddY = (m + 1) // 2
        evenY = m // 2

        # Step 3: Alice wins when x+y is odd
        # Case 1: x odd & y even
        # Case 2: x even & y odd

        # Step 4: Count total winning pairs
        return oddX * evenY + evenX * oddY
```
