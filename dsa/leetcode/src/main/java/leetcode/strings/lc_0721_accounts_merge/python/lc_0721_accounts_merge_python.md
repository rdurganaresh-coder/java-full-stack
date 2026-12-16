[← Back to Strings](../../README.md)

# 🧩 #721 — Accounts Merge (Python)

## 📖 Problem Statement

You are given a list of `accounts` where each element `accounts[i]` is a list of strings, where the first element `accounts[i][0]` is a name, and the rest of the elements are **emails** representing emails of the account.

Now, we would like to merge these accounts. Two accounts definitely belong to the same person if there is some common email to both accounts. Note that even if two accounts have the same name, they may belong to different people as people could have the same name. A person can have any number of accounts initially, but all of their accounts definitely have the same name.

After merging the accounts, return the accounts in the following format: the first element of each account is the name, and the rest of the elements are emails **in sorted order**. The accounts themselves can be returned in **any order**.

**Example 1:**
    
    
    **Input:** accounts = [["John","johnsmith@mail.com","john_newyork@mail.com"],["John","johnsmith@mail.com","john00@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
    **Output:** [["John","john00@mail.com","john_newyork@mail.com","johnsmith@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
    **Explanation:**
    The first and second John's are the same person as they have the common email "johnsmith@mail.com".
    The third John and Mary are different people as none of their email addresses are used by other accounts.
    We could return these lists in any order, for example the answer [['Mary', 'mary@mail.com'], ['John', 'johnnybravo@mail.com'], 
    ['John', 'john00@mail.com', 'john_newyork@mail.com', 'johnsmith@mail.com']] would still be accepted.
    

**Example 2:**
    
    
    **Input:** accounts = [["Gabe","Gabe0@m.co","Gabe3@m.co","Gabe1@m.co"],["Kevin","Kevin3@m.co","Kevin5@m.co","Kevin0@m.co"],["Ethan","Ethan5@m.co","Ethan4@m.co","Ethan0@m.co"],["Hanzo","Hanzo3@m.co","Hanzo1@m.co","Hanzo0@m.co"],["Fern","Fern5@m.co","Fern1@m.co","Fern0@m.co"]]
    **Output:** [["Ethan","Ethan0@m.co","Ethan4@m.co","Ethan5@m.co"],["Gabe","Gabe0@m.co","Gabe1@m.co","Gabe3@m.co"],["Hanzo","Hanzo0@m.co","Hanzo1@m.co","Hanzo3@m.co"],["Kevin","Kevin0@m.co","Kevin3@m.co","Kevin5@m.co"],["Fern","Fern0@m.co","Fern1@m.co","Fern5@m.co"]]
    

**Constraints:**

  * `1 <= accounts.length <= 1000`
  * `2 <= accounts[i].length <= 10`
  * `1 <= accounts[i][j].length <= 30`
  * `accounts[i][0]` consists of English letters.
  * `accounts[i][j] (for j > 0)` is a valid email.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0721_AccountsMerge_Approach1_test.py`](../../../../../../test/python/strings/lc_0721_accounts_merge/Solution0721_AccountsMerge_Approach1_test.py) · [`Solution0721_AccountsMerge_Approach2_test.py`](../../../../../../test/python/strings/lc_0721_accounts_merge/Solution0721_AccountsMerge_Approach2_test.py)

### 🐍 Python 1: [Beats 95%🔥] | DSU made Easy🚀 | Java, C++, Python, JavaScript — [`Solution0721_AccountsMerge_Approach1.py`](./Solution0721_AccountsMerge_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks to merge user accounts that belong to the same person. Two accounts belong to the same person if they share at least one common email address. This is a classic **Connected Components** problem.

Think of each account index as a **node** in a graph. If two accounts share an email, we draw an **edge** between them. By the end, all connected accounts form a single "province" or component. Using **Disjoint Set Union (DSU)** is highly efficient here because it allows us to group these accounts dynamically as we process the emails.

---

**🚀 Approach**

1. **Email Mapping:** Use a **HashMap** to store `email -> accountIndex`.
2. **Building Connections (DSU):**
* Iterate through each account. For every email in the account:
* If the email was already seen in a previous account, use `unionByRank` to connect the current account index with the previous one.
* If not, record the email and its current account index in the map.

3. **Grouping Emails:**
* Create an array of lists `mergedMail` where the index represents the "Ultimate Parent" of a group of accounts.
* Iterate through the email map. For each email, find the `ultimateParent` of its associated account index and add the email to that parent's list.

4. **Final Formatting:**
* For each non-empty list in `mergedMail`:
* Sort the emails alphabetically.
* Prepend the account name (retrieved using the parent index).
* Add the combined list to the final result.

**⚙️ Dry Run**

**Input:** `accounts = [["John", "a", "b"], ["John", "b", "c"], ["Mary", "d"]]`

* Account 0 ("John"): Map `a -> 0`, `b -> 0`.
* Account 1 ("John"): Email `b` is in Map (index 0). `union(1, 0)`. Parent of 1 is now 0. Map `c -> 1`.
* Account 2 ("Mary"): Map `d -> 2`.
* **Merged Groups:** * Ultimate Parent 0: contains emails from map (`a`, `b`, `c`).
* Ultimate Parent 2: contains email `d`.
**Result:** `[["John", "a", "b", "c"], ["Mary", "d"]]`

---

**📈 Complexity**

* **Time complexity:** *`O(N * M * α(N) + N * M * log(M))`* — Where  is the number of accounts and  is the max emails per account.  is the inverse Ackermann function. The log factor comes from sorting the emails at the end.
* **Space complexity:** *`O(N * M)`* — To store the DSU structure, the HashMap, and the intermediate `mergedMail` lists.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/accounts-merge/solutions/7530265/)_

```python
class DisjointSet:
    def __init__(self, n):
        self.parent = list(range(n))
        self.rank = [0] * n
    def find(self, i):
        if self.parent[i] == i: return i
        self.parent[i] = self.find(self.parent[i])
        return self.parent[i]
    def union(self, i, j):
        root_i, root_j = self.find(i), self.find(j)
        if root_i != root_j:
            if self.rank[root_i] < self.rank[root_j]: self.parent[root_i] = root_j
            elif self.rank[root_i] > self.rank[root_j]: self.parent[root_j] = root_i
            else:
                self.parent[root_i] = root_j
                self.rank[root_j] += 1

class Solution0721_AccountsMerge_Approach1:
    def accountsMerge(self, accounts: List[List[str]]) -> List[List[str]]:
        n = len(accounts)
        ds = DisjointSet(n)
        email_map = {} # email -> account_index

        for i, acc in enumerate(accounts):
            for email in acc[1:]:
                if email in email_map:
                    ds.union(i, email_map[email])
                else:
                    email_map[email] = i

        merged = collections.defaultdict(list)
        for email, index in email_map.items():
            root = ds.find(index)
            merged[root].append(email)

        ans = []
        for root, emails in merged.items():
            ans.append([accounts[root][0]] + sorted(emails))
        return ans
```

### 🐍 Python 2: NeetCode Python — [`Solution0721_AccountsMerge_Approach2.py`](./Solution0721_AccountsMerge_Approach2.py)

```python
class UnionFind:
    def __init__(self, n):
        self.par = [i for i in range(n)]
        self.rank = [1] * n
    
    def find(self, x):
        while x != self.par[x]:
            self.par[x] = self.par[self.par[x]]
            x = self.par[x]
        return x
    
    def union(self, x1, x2):
        p1, p2 = self.find(x1), self.find(x2)
        if p1 == p2:
            return False
        if self.rank[p1] > self.rank[p2]:
            self.par[p2] = p1
            self.rank[p1] += self.rank[p2]
        else:
            self.par[p1] = p2
            self.rank[p2] += self.rank[p1]
        return True

class Solution0721_AccountsMerge_Approach2:
    def accountsMerge(self, accounts: List[List[str]]) -> List[List[str]]:
        uf = UnionFind(len(accounts))
        emailToAcc = {} # email -> index of acc

        for i, a in enumerate(accounts):
            for e in a[1:]:
                if e in emailToAcc:
                    uf.union(i, emailToAcc[e])
                else:
                    emailToAcc[e] = i

        emailGroup = defaultdict(list) # index of acc -> list of emails
        for e, i in emailToAcc.items():
            leader = uf.find(i)
            emailGroup[leader].append(e)

        res = []
        for i, emails in emailGroup.items():
            name = accounts[i][0]
            res.append([name] + sorted(emailGroup[i])) # array concat
        return res
```
