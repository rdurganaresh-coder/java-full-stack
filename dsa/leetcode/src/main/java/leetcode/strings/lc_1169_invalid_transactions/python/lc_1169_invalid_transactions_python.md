[← Back to Strings](../../README.md)

# 🧩 #1169 — Invalid Transactions (Python)

## 📖 Problem Statement

A transaction is possibly invalid if:

  * the amount exceeds `$1000`, or;
  * if it occurs within (and including) `60` minutes of another transaction with the **same name** in a **different city**.



You are given an array of strings `transaction` where `transactions[i]` consists of comma-separated values representing the name, time (in minutes), amount, and city of the transaction.

Return a list of `transactions` that are possibly invalid. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** transactions = ["alice,20,800,mtv","alice,50,100,beijing"]
    **Output:** ["alice,20,800,mtv","alice,50,100,beijing"]
    **Explanation:** The first transaction is invalid because the second transaction occurs within a difference of 60 minutes, have the same name and is in a different city. Similarly the second one is invalid too.

**Example 2:**
    
    
    **Input:** transactions = ["alice,20,800,mtv","alice,50,1200,mtv"]
    **Output:** ["alice,50,1200,mtv"]
    

**Example 3:**
    
    
    **Input:** transactions = ["alice,20,800,mtv","bob,50,1200,mtv"]
    **Output:** ["bob,50,1200,mtv"]
    

**Constraints:**

  * `transactions.length <= 1000`
  * Each `transactions[i]` takes the form `"{name},{time},{amount},{city}"`
  * Each `{name}` and `{city}` consist of lowercase English letters, and have lengths between `1` and `10`.
  * Each `{time}` consist of digits, and represent an integer between `0` and `1000`.
  * Each `{amount}` consist of digits, and represent an integer between `0` and `2000`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1169_InvalidTransactions_test.py`](../../../../../../test/python/strings/lc_1169_invalid_transactions/Solution1169_InvalidTransactions_test.py)

### 🐍 Python 1: Intuitive to understand. — [`Solution1169_InvalidTransactions.py`](./Solution1169_InvalidTransactions.py)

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

_Explanation source: [original post](https://leetcode.com/problems/invalid-transactions/solutions/6318435/)_

```python
class Solution1169_InvalidTransactions:
    def invalidTransactions(self, transactions: List[str]) -> List[str]:
        d = defaultdict(list)  # Mapping of names to their transaction details.
        idx = set()  # Set of indices of possibly invalid transactions.

        for i, x in enumerate(transactions):
            name, time, amount, city = x.split(",")
            time, amount = int(time), int(amount)
            d[name].append((time, city, i))

            # Check if the transaction amount exceeds $1000.
            if amount > 1000:
                idx.add(i)

            # Check for transactions with the same name in different cities within 60 minutes.
            for t, c, j in d[name]:
                if c != city and abs(time - t) <= 60:
                    idx.add(i)
                    idx.add(j)

        # Generate a list of transactions that are possibly invalid.
        return [transactions[i] for i in idx]
```
