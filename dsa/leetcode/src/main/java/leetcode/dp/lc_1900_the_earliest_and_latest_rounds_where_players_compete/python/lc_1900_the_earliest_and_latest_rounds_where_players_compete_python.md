[← Back to Dynamic Programming](../../README.md)

# 🧩 #1900 — The Earliest and Latest Rounds Where Players Compete (Python)

## 📖 Problem Statement

There is a tournament where `n` players are participating. The players are standing in a single row and are numbered from `1` to `n` based on their **initial** standing position (player `1` is the first player in the row, player `2` is the second player in the row, etc.).

The tournament consists of multiple rounds (starting from round number `1`). In each round, the `i^th` player from the front of the row competes against the `i^th` player from the end of the row, and the winner advances to the next round. When the number of players is odd for the current round, the player in the middle automatically advances to the next round.

  * For example, if the row consists of players `1, 2, 4, 6, 7`
    * Player `1` competes against player `7`.
    * Player `2` competes against player `6`.
    * Player `4` automatically advances to the next round.



After each round is over, the winners are lined back up in the row based on the **original ordering** assigned to them initially (ascending order).

The players numbered `firstPlayer` and `secondPlayer` are the best in the tournament. They can win against any other player before they compete against each other. If any two other players compete against each other, either of them might win, and thus you may **choose** the outcome of this round.

Given the integers `n`, `firstPlayer`, and `secondPlayer`, return _an integer array containing two values, the**earliest** possible round number and the **latest** possible round number in which these two players will compete against each other, respectively_.

**Example 1:**
    
    
    **Input:** n = 11, firstPlayer = 2, secondPlayer = 4
    **Output:** [3,4]
    **Explanation:**
    One possible scenario which leads to the earliest round number:
    First round: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11
    Second round: 2, 3, 4, 5, 6, 11
    Third round: 2, 3, 4
    One possible scenario which leads to the latest round number:
    First round: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11
    Second round: 1, 2, 3, 4, 5, 6
    Third round: 1, 2, 4
    Fourth round: 2, 4
    

**Example 2:**
    
    
    **Input:** n = 5, firstPlayer = 1, secondPlayer = 5
    **Output:** [1,1]
    **Explanation:** The players numbered 1 and 5 compete in the first round.
    There is no way to make them compete in any other round.
    

**Constraints:**

  * `2 <= n <= 28`
  * `1 <= firstPlayer < secondPlayer <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1_test.py`](../../../../../../test/python/dp/lc_1900_the_earliest_and_latest_rounds_where_players_compete/Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1_test.py) · [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2_test.py`](../../../../../../test/python/dp/lc_1900_the_earliest_and_latest_rounds_where_players_compete/Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2_test.py) · [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3_test.py`](../../../../../../test/python/dp/lc_1900_the_earliest_and_latest_rounds_where_players_compete/Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1.py`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1.py)

```python
class Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1:
    def earliestAndLatest(
        self, n: int, firstPlayer: int, secondPlayer: int
    ) -> List[int]:
        @cache
        def dp(n: int, f: int, s: int) -> (int, int):
            if f + s == n + 1:
                return (1, 1)

            # F(n,f,s)=F(n,n+1-s,n+1-f)
            if f + s > n + 1:
                return dp(n, n + 1 - s, n + 1 - f)

            earliest, latest = float("inf"), float("-inf")
            n_half = (n + 1) // 2

            if s <= n_half:
                # s On the left or in the middle
                for i in range(f):
                    for j in range(s - f):
                        x, y = dp(n_half, i + 1, i + j + 2)
                        earliest = min(earliest, x)
                        latest = max(latest, y)
            else:
                # s on the right
                # s'
                s_prime = n + 1 - s
                mid = (n - 2 * s_prime + 1) // 2
                for i in range(f):
                    for j in range(s_prime - f):
                        x, y = dp(n_half, i + 1, i + j + mid + 2)
                        earliest = min(earliest, x)
                        latest = max(latest, y)

            return (earliest + 1, latest + 1)

        # F(n,f,s) = F(n,s,f)
        if firstPlayer > secondPlayer:
            firstPlayer, secondPlayer = secondPlayer, firstPlayer

        earliest, latest = dp(n, firstPlayer, secondPlayer)
        dp.cache_clear()
        return [earliest, latest]
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 100% + 0 MS 🔥 | 🌟 O(1) 🌟 | 🔥 DP + Math 🔥 — [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2.py`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2.py)

#### 📝 Explanation

---

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

Imagine there's a **single-elimination tournament where players face off in pairs from opposite ends**: `first` vs `last`, `second` vs `second-last`, etc. The **winners move to the next round**, and this continues until **there's one winner**. Among all these players, `firstPlayer` and `secondPlayer` are the strongest — they **can beat everyone else**. The only uncertainty in **this setup comes from how other weaker players play — since they can win or lose arbitrarily, we must consider all possible match outcomes for them**. Our goal is to find out the `earliest` and `latest` round where `firstPlayer` and `secondPlayer` can potentially face each other. To solve this, we use recursive simulation: **we simulate all the ways the two players can progress through rounds** **given they never lose**, and for each configuration, we update the `earliest` and `latest` possible round when **they might meet. We reduce the problem to smaller tournaments each time by calculating new positions in the next round, depending on how many matches happened before**. This continues until the two players are scheduled to meet, at which point we **return that round**. We also exploit **symmetry to reduce unnecessary work — always keeping the smaller-numbered player on the** `left` side.

**📜🔢 Approach**

`Step 1` **Understand the Game Format**

- This is a **single-elimination tournament**.
- In **each round**
    -  The `first` **player competes** with `last`, `second` with `second-last`
- If there's an **odd number of players**
    -  The `middle` **player automatically advances**.
- The players `firstPlayer` and `secondPlayer` are the **strongest**
    - They never **lose unless they face each other**.

`Step 2` **Handle Base Case — Do They Meet in This Round?**

- In **every round**
    -  check if `firstPlayer` and `secondPlayer` are **facing each other**.
- They face each other if `firstPlayer + secondPlayer == n + 1`
- They're **paired from opposite ends**.
- If yes:
    - return `{1, 1}`
    - They meet in **round 1** — both `earliest` and `latest`.

`Step 3` **Normalize the Players’ Position**

- To **make things easier**, always keep **smaller-numbered player** on `left`.
- So set
    - `p1 = min(firstPlayer, secondPlayer)`
    - `p2 = max(firstPlayer, secondPlayer)`.

`Step 4` **Divide Players into Zones**

- Now, **imagine the current lineup of players**:
   -  `a` = **number of players before** `p1`
   -  `b` = **number of players between** `p1 & p2`
   -  `c` = **number of players after** `p2`

`Step 5` **Simulate All Valid Matchups**

- Since all players,
    - except `p1` and `p2` can `win` or `lose` arbitrarily, you simulate **all combinations of players who can advance from zones** `a, b, c`.
- For each **configuration of survivors from current, recursively calculate**:
    -  What round `p1` and `p2` will **meet in the next reduced round**
    - tournament size becomes `(n + 1) / 2`.
- You map `p1` and `p2`'s new **positions in the next round based on how many other matches happen before them**.

`Step 6` **Track the Minimum and Maximum Rounds**

- In **each recursive simulation**:
   -  Keep track of the **minimum round**, `earliest` time they **could meet**.
   -  Also track **maximum round**, `latest` time they could **possibly meet**.
 - Add `+1` to each recursive `result`, since you **move one round deeper**.

`Step 7` **Return the Final Answer**

- After **exploring all combinations**
    - Return `{minRound, maxRound}`
    - the `earliest` & `latest` round **two strong players could face off**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Socho ek **single-elimination tournament hai jahan players pair bana ke khelte hain opposite ends se**: `first` vs `last`, `second` vs `second-last`, etc. **Jo jeetta hai, wo next round mein chala jaata hai**, aur yeh tab tak chalta hai jab tak **sirf ek winner nahi bachta**. In sab players mein `firstPlayer` aur `secondPlayer` sabse strong hain — ye **har kisi ko hara sakte hain**. Jo bhi uncertainty hai **wo bas un weak players ki wajah se hai — kyunki wo jeet bhi sakte hain ya haar bhi, humein unke saare possible outcomes consider karne padte hain**. Hamara goal hai ki pata karein `earliest` aur `latest` round kaun sa ho sakta hai jisme `firstPlayer` aur `secondPlayer` aamne-saamne aayenge. Is problem ko solve karne ke liye hum recursive simulation use karte hain: **hum simulate karte hain ki kaise yeh dono players rounds ke through aage badh sakte hain**, **maan ke chalte hain ki yeh kabhi nahi haarte**, aur har configuration ke liye hum update karte hain `earliest` aur `latest` possible round jab **yeh mil sakte hain**. Hum problem ko har baar **chhoti tournaments mein tod dete hain by calculating ki agle round mein unki nayi position kya hogi, yeh depend karta hai ki us round mein kitne matches unse pehle ho chuke**. Yeh tab tak chalta hai jab tak yeh dono players finally aamne-saamne aa jaate hain, tab hum **us round ko return kar dete hain**. Hum yeh bhi exploit karte hain ki **problem symmetric hai — to hum unnecessary kaam avoid karne ke liye hamesha chhoti number wale player ko** `left` side pe rakhte hain.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Game Format Samjho**

- Yeh ek **single-elimination tournament** hai.
- Har **round mein**:
    - `first` player ka match `last` se hota hai, `second` ka `second-last` se.
- Agar players ka count **odd** ho:
    - To beech waala **player directly next round mein chala jaata hai**.
- `firstPlayer` aur `secondPlayer` sabse **strong** hain:
    - Yeh **kabhi nahi haarten** jab tak yeh ek dusre se nahi takraate.

`Step 2` **Base Case Check Karo — Kya Woh Iss Round Mein Mil Rahe Hain?**

- Har **round mein** yeh check karo:
    - Kya `firstPlayer` aur `secondPlayer` **ek dusre ke opposite hain**?
- Agar `firstPlayer + secondPlayer == n + 1` ho:
    - To iska matlab hai woh **aapas mein takra rahe hain**.
    - Return karo `{1, 1}` — iska matlab **pehle round mein hi mil jaayenge**.

`Step 3` **Player Positions Normalize Karo**

- Comparison ko **simple banane ke liye**:
    - Hamesha chhoti value waale player ko `left` pe rakho.
    - Set karo:
        - `p1 = min(firstPlayer, secondPlayer)`
        - `p2 = max(firstPlayer, secondPlayer)`

`Step 4` **Players Ko Zones Mein Divide Karo**

- Lineup ko imagine karo:
    - `a` = **p1 ke pehle kitne players hain**
    - `b` = **p1 aur p2 ke beech ke players**
    - `c` = **p2 ke baad ke players**

`Step 5` **Har Valid Matchup Simulate Karo**

- Sirf `p1` aur `p2` fixed hain, baaki sab **jeet ya haar sakte hain**.
- Har **possible combination of survivors ke liye**:
    - Recursive call karo to find:
        - `next round` mein `p1` aur `p2` ka position kya hoga
    - **Tournament ka size** ab `(n + 1) / 2` hoga
    - Dekho `p1` aur `p2` kaunse position **pe jaayenge based on unse pehle kitne players jeete**.

`Step 6` **Minimum aur Maximum Round Track Karo**

- Har recursive simulation mein:
    - `earliest` round **track karo jab woh mil sakte hain**.
    - `latest` round **bhi note karo**.
- Har bar result mein `+1` add karo kyunki **ek level deep ja rahe ho**.

`Step 7` **Final Answer Return Karo**

- **Jab sab combinations try ho jaayein**:
    - Return `{minRound, maxRound}`
    - Yeh batata hai ki `firstPlayer` aur `secondPlayer` **sabse jaldi aur sabse der se** kab takra sakte hain.

**⏳📊 Complexity**

- **Time Complexity** : $$O(1)$$
- **Space Complexity** : $$O(Log N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/solutions/6948274/)_

```python
class Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2:
    def earliestAndLatest(self, n: int, firstPlayer: int, secondPlayer: int) -> list[int]:
        def dfs(n, p1, p2):
            # Step 1: Normalize
            if p1 + p2 == n + 1:
                return (1, 1)
            if p1 > p2:
                p1, p2 = p2, p1
            if n <= 4:
                return (2, 2)

            m = (n + 1) // 2
            minR, maxR = float('inf'), float('-inf')

            # Step 2: Use symmetry
            if p1 - 1 > n - p2:
                t = n + 1 - p1
                p1 = n + 1 - p2
                p2 = t

            # Step 3: Simulate possibilities
            if p2 * 2 <= n + 1:
                a = p1 - 1
                b = p2 - p1 - 1

                for i in range(a + 1):
                    for j in range(b + 1):
                        r1, r2 = dfs(m, i + 1, i + j + 2)
                        minR = min(minR, r1 + 1)
                        maxR = max(maxR, r2 + 1)
            else:
                p4 = n + 1 - p2
                a = p1 - 1
                b = p4 - p1 - 1
                c = p2 - p4 - 1

                for i in range(a + 1):
                    for j in range(b + 1):
                        offset = i + j + 1 + (c + 1) // 2 + 1
                        r1, r2 = dfs(m, i + 1, offset)
                        minR = min(minR, r1 + 1)
                        maxR = max(maxR, r2 + 1)

            # Step 4: Return earliest and latest round
            return (minR, maxR)

        return list(dfs(n, firstPlayer, secondPlayer))
```

### 🐍 Python 3: Python3 || O(1) ...kinda  || T/S: 99% / 98% — [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3.py`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3.py)

#### 📝 Explanation

Here's the intuition:

We are given three integers that uniquely and completely determine the integer solution. Thus in theory, there's a closed-form, multivariable, algebraic function *f* such that *f*( *n, firstPlayer, secondPlayer*) = *solution*. The best I could do is reduce it to five cases, in which for each, we determine a solution. It's not elegant.

The claim that time complexity is *O*(1) does depend on a fixed size for *n* (say, 32 or 64 bits), due to *bit_length()*, but in theory, Python has no constraint on integer bit-size, so for very large *n*, we could say TC is *O*(log *N*). (The artificial constraint in the problem description is five bits.)

[https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/submissions/1695557324/](https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/submissions/1695557324/)

I could be wrong, but I think that time complexity is *O*(1) and space complexity is *O*(1).

_Explanation source: [original post](https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/solutions/6950744/)_

```python
class Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3:
    def earliestAndLatest(self, n: int, firstPlayer: int, 
                          secondPlayer: int) -> list[int]:

        bitsLeft = lambda x: n - x.bit_length()
        bitsRght = lambda x: (x & -x).bit_length() - 1

        sumTwo = firstPlayer + secondPlayer
        difTwo = secondPlayer - firstPlayer

                    # We reset best to more optimal positions if needed
        if sumTwo > n + 1: 
            firstPlayer, secondPlayer = -secondPlayer %(n+1), -firstPlayer %(n+1)
            sumTwo = -sumTwo %(n+1)

                   # We determine the the first element of the solution
                   # based on five possibilities
        if sumTwo == n + 1:             # <-- 1)
            return [1, 1]

        elif sumTwo == n:               # <-- 2)
            if firstPlayer % 2 == 0:
                if  difTwo > 2: early = 2
                else: early = bitsRght(firstPlayer) + 1
            else: early = 1    

        elif difTwo == 1:               # <-- 3)
            early = n - bitsLeft((n - 1) // (sumTwo - 1))
            early += bitsRght((n - 1) >> early)

        elif sumTwo <= (n + 1) // 2:    # <-- 4)  
            early = n - bitsLeft((n - 1) // (sumTwo - 1))

        else: early = 1                 # <-- 5)

                    # We determine the the second element of the solution
        later = n - max(bitsLeft(n - 1), secondPlayer - 1)

        return [early + 1, later]
```
