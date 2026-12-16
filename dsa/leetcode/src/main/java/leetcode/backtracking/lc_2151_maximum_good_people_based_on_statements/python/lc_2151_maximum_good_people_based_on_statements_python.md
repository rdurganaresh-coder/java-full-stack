[← Back to Backtracking](../../README.md)

# 🧩 #2151 — Maximum Good People Based on Statements (Python)

## 📖 Problem Statement

There are two types of persons:

  * The **good person** : The person who always tells the truth.
  * The **bad person** : The person who might tell the truth and might lie.



You are given a **0-indexed** 2D integer array `statements` of size `n x n` that represents the statements made by `n` people about each other. More specifically, `statements[i][j]` could be one of the following:

  * `0` which represents a statement made by person `i` that person `j` is a **bad** person.
  * `1` which represents a statement made by person `i` that person `j` is a **good** person.
  * `2` represents that **no statement** is made by person `i` about person `j`.



Additionally, no person ever makes a statement about themselves. Formally, we have that `statements[i][i] = 2` for all `0 <= i < n`.

Return _the**maximum** number of people who can be **good** based on the statements made by the _`n` _people_.

**Example 1:**

![](../java/images/lc_2151_maximum_good_people_based_on_statements_img1.jpg)
    
    
    **Input:** statements = [[2,1,2],[1,2,2],[2,0,2]]
    **Output:** 2
    **Explanation:** Each person makes a single statement.
    - Person 0 states that person 1 is good.
    - Person 1 states that person 0 is good.
    - Person 2 states that person 1 is bad.
    Let's take person 2 as the key.
    - Assuming that person 2 is a good person:
        - Based on the statement made by person 2, person 1 is a bad person.
        - Now we know for sure that person 1 is bad and person 2 is good.
        - Based on the statement made by person 1, and since person 1 is bad, they could be:
            - telling the truth. There will be a contradiction in this case and this assumption is invalid.
            - lying. In this case, person 0 is also a bad person and lied in their statement.
        - **Following that person 2 is a good person, there will be only one good person in the group**.
    - Assuming that person 2 is a bad person:
        - Based on the statement made by person 2, and since person 2 is bad, they could be:
            - telling the truth. Following this scenario, person 0 and 1 are both bad as explained before.
                - **Following that person 2 is bad but told the truth, there will be no good persons in the group**.
            - lying. In this case person 1 is a good person.
                - Since person 1 is a good person, person 0 is also a good person.
                - **Following that person 2 is bad and lied, there will be two good persons in the group**.
    We can see that at most 2 persons are good in the best case, so we return 2.
    Note that there is more than one way to arrive at this conclusion.
    

**Example 2:**

![](../java/images/lc_2151_maximum_good_people_based_on_statements_img2.jpg)
    
    
    **Input:** statements = [[2,0],[0,2]]
    **Output:** 1
    **Explanation:** Each person makes a single statement.
    - Person 0 states that person 1 is bad.
    - Person 1 states that person 0 is bad.
    Let's take person 0 as the key.
    - Assuming that person 0 is a good person:
        - Based on the statement made by person 0, person 1 is a bad person and was lying.
        - **Following that person 0 is a good person, there will be only one good person in the group**.
    - Assuming that person 0 is a bad person:
        - Based on the statement made by person 0, and since person 0 is bad, they could be:
            - telling the truth. Following this scenario, person 0 and 1 are both bad.
                - **Following that person 0 is bad but told the truth, there will be no good persons in the group**.
            - lying. In this case person 1 is a good person.
                - **Following that person 0 is bad and lied, there will be only one good person in the group**.
    We can see that at most, one person is good in the best case, so we return 1.
    Note that there is more than one way to arrive at this conclusion.
    

**Constraints:**

  * `n == statements.length == statements[i].length`
  * `2 <= n <= 15`
  * `statements[i][j]` is either `0`, `1`, or `2`.
  * `statements[i][i] == 2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2151_MaximumGoodPeopleBasedOnStatements_test.py`](../../../../../../test/python/backtracking/lc_2151_maximum_good_people_based_on_statements/Solution2151_MaximumGoodPeopleBasedOnStatements_test.py)

### 🐍 Python 1: python bitmasking enumerating all possible assignments — [`Solution2151_MaximumGoodPeopleBasedOnStatements.py`](./Solution2151_MaximumGoodPeopleBasedOnStatements.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-good-people-based-on-statements/solutions/8289600/)_

```python
class Solution2151_MaximumGoodPeopleBasedOnStatements:
    def maximumGood(self, statements: List[List[int]]) -> int:
        n = len(statements)

        # bitmask represents 1 assignment
        # bit i = 1 -> person i is good
        # bit i = 0 -> person i is bad

        max_good = 0
        for assignment in range(1 << n):
            valid_assignment = True 

            # check all good people in this assignment
            for person in range(n):
                person_good = (assignment >> person) & 1
                if person_good:
                    statement = statements[person]

                    for other_person in range(n):
                        if statement[other_person] != 2:
                            other_good = (assignment >> other_person) & 1
                            if statement[other_person] != other_good:
                                valid_assignment = False
                                break
                    if not valid_assignment:
                        break

            # after checking everyone
            if valid_assignment:
                # count how many people are good in this assignment
                # and update max
                count = bin(assignment).count('1')
                max_good = max(max_good, count)

        return max_good
```
