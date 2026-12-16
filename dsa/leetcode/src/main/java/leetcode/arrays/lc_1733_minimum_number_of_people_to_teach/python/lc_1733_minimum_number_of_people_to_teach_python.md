[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1733 — Minimum Number of People to Teach (Python)

## 📖 Problem Statement

On a social network consisting of `m` users and some friendships between users, two users can communicate with each other if they know a common language.

You are given an integer `n`, an array `languages`, and an array `friendships` where:

  * There are `n` languages numbered `1` through `n`,
  * `languages[i]` is the set of languages the `i^​​​​​​th`​​​​ user knows, and
  * `friendships[i] = [u_​​​​​​i​​​, v_​​​​​​i]` denotes a friendship between the users `u^​​​​​_​​​​​​i`​​​​​ and `v_i`.



You can choose **one** language and teach it to some users so that all friends can communicate with each other. Return _the_ _**minimum** __number of users you need to teach._

Note that friendships are not transitive, meaning if `x` is a friend of `y` and `y` is a friend of `z`, this doesn't guarantee that `x` is a friend of `z`. 

**Example 1:**
    
    
    **Input:** n = 2, languages = [[1],[2],[1,2]], friendships = [[1,2],[1,3],[2,3]]
    **Output:** 1
    **Explanation:** You can either teach user 1 the second language or user 2 the first language.
    

**Example 2:**
    
    
    **Input:** n = 3, languages = [[2],[1,3],[1,2],[3]], friendships = [[1,4],[1,2],[3,4],[2,3]]
    **Output:** 2
    **Explanation:** Teach the third language to users 1 and 3, yielding two users to teach.
    

**Constraints:**

  * `2 <= n <= 500`
  * `languages.length == m`
  * `1 <= m <= 500`
  * `1 <= languages[i].length <= n`
  * `1 <= languages[i][j] <= n`
  * `1 <= u_​​​​​​i < v_​​​​​​i <= languages.length`
  * `1 <= friendships.length <= 500`
  * All tuples `(u_​​​​​i, v_​​​​​​i)` are unique
  * `languages[i]` contains only unique values

---

## 🐍 Python Solutions

**Python tests:** [`Solution1733_MinimumNumberOfPeopleToTeach_Approach1_test.py`](../../../../../../test/python/arrays/lc_1733_minimum_number_of_people_to_teach/Solution1733_MinimumNumberOfPeopleToTeach_Approach1_test.py) · [`Solution1733_MinimumNumberOfPeopleToTeach_Approach2_test.py`](../../../../../../test/python/arrays/lc_1733_minimum_number_of_people_to_teach/Solution1733_MinimumNumberOfPeopleToTeach_Approach2_test.py) · [`Solution1733_MinimumNumberOfPeopleToTeach_Approach3_test.py`](../../../../../../test/python/arrays/lc_1733_minimum_number_of_people_to_teach/Solution1733_MinimumNumberOfPeopleToTeach_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1733_MinimumNumberOfPeopleToTeach_Approach1.py`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach1.py)

```python
class Solution1733_MinimumNumberOfPeopleToTeach_Approach1:
    def minimumTeachings(
        self, n: int, languages: List[List[int]], friendships: List[List[int]]
    ) -> int:
        cncon = set()
        for friendship in friendships:
            mp = {}
            conm = False
            for lan in languages[friendship[0] - 1]:
                mp[lan] = 1
            for lan in languages[friendship[1] - 1]:
                if lan in mp:
                    conm = True
                    break
            if not conm:
                cncon.add(friendship[0] - 1)
                cncon.add(friendship[1] - 1)

        max_cnt = 0
        cnt = [0] * (n + 1)
        for friendship in cncon:
            for lan in languages[friendship]:
                cnt[lan] += 1
                max_cnt = max(max_cnt, cnt[lan])

        return len(cncon) - max_cnt
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution1733_MinimumNumberOfPeopleToTeach_Approach2.py`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach2.py)

#### 📝 Explanation

----
-----

---

**Intuition**

The problem is about ensuring that all friendships can communicate in at least one common language. If two friends cannot communicate, at least one of them must learn a new language. We need to find the minimum number of users that must be taught to achieve this.

---

**Approach**

1. Iterate through all friendships.
2. For each friendship, check if the two users already share a language.
3. If not, mark both users as candidates for learning.
4. For each possible language:

   * Count how many of the candidate users don’t already know it.
   * This gives the number of users we’d need to teach if we chose that language.
5. Return the minimum count across all languages.

---

**Complexity**

* **Time Complexity:**
  For each friendship, we compare languages → worst case **O(F × L²)** where `F = number of friendships`, `L = average number of languages per user`.
  Checking each language across all users → **O(U × L × T)** where `U = number of users`, `T = totalLanguages`.
  Overall, it stays efficient for typical constraints.

* **Space Complexity:**
  We mainly use a set of candidate users → **O(U)**.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-people-to-teach/solutions/7174307/)_

```python
class Solution1733_MinimumNumberOfPeopleToTeach_Approach2:
    def minimumTeachings(self, totalLanguages, userLanguages, friendships):
        users_to_teach = set()

        # Step 1: Identify users who can't communicate
        for user1, user2 in friendships:
            user1 -= 1  # Convert to 0-based index
            user2 -= 1
            can_communicate = False

            for lang1 in userLanguages[user1]:
                if lang1 in userLanguages[user2]:
                    can_communicate = True
                    break

            if not can_communicate:
                users_to_teach.add(user1)
                users_to_teach.add(user2)

        # Step 2: Try teaching each language
        min_users_to_teach = len(userLanguages) + 1

        for language in range(1, totalLanguages + 1):
            count = 0
            for user in users_to_teach:
                if language not in userLanguages[user]:
                    count += 1
            min_users_to_teach = min(min_users_to_teach, count)

        return min_users_to_teach
```

### 🐍 Python 3: Bitset is good||0ms Beats 100% — [`Solution1733_MinimumNumberOfPeopleToTeach_Approach3.py`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use bitset to replace hashset; the code will be speeded up very significantly.
For comparison, a version using unordered_set is also made which runs in 227ms.

[This film shows how to convert a version using hashset into a version using bitset. Please turn on the English subtitles if necessary]
Add C code which uses bitmask for bitset.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `m=|languages|`
2. declare `vector<bitset<501>> know(m)` as known languages for each person, 1 `bitset<501>` for 1 person
3. Use a double loop to assign `know[i][l]` for l in `languages[i]` for i
4. declare `bitset<501> need=0` which denotes who need be taught a language eventually
5. Use a loop to find out who `need` as follows

6. Let `ans=IT_MAX` be given initially
7. Proceed the loop to find out the min:

8. return `ans`
9. Add  hashset versions. **C++ is much slower than Python**; Python's set is much faster than C++'s unordered_set. What a sadnees for C++!
10. Add C code which is more complicated than C++.
11. Thanks to comments by @Sergei, add a variant with an extra bitset `lang` to represent the language who can. It takes more space but can simply the last loop.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(mn+|friendship|n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(501m)$
**Code|C++ 0ms**

**Hashset version|C++ unordered_set 227ms|Py3 55ms**

**C code|0ms beats 100%**

**C++ using biset know & lang||0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-people-to-teach/solutions/7173816/)_

```python
class Solution1733_MinimumNumberOfPeopleToTeach_Approach3:
    def minimumTeachings(self, n: int, languages: List[List[int]], friendships: List[List[int]]) -> int:
        know=[]
        for L in languages:
            know.append(set(L))

        need=set()
        for a1, b1 in friendships:
            a, b=a1-1, b1-1
            if know[a] & know[b]: continue
            need.add(a)
            need.add(b)

        if not need: return 0

        ans=float('inf')
        for lang in range(1, n+1):
            cnt=0
            for i in need:
                if lang not in know[i]: cnt+=1
            ans=min(ans, cnt)
        return ans
```
