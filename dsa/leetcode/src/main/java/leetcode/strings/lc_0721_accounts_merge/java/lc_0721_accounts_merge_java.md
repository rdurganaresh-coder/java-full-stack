<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #721 — Accounts Merge

### *Strings · Array, Hash Table, String, Depth-First Search, Breadth-First Search, Union-Find, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#721** | 🟡 Medium | Array, Hash Table, String, Depth-First Search, Breadth-First Search, Union-Find, Sorting | [`Solution0721_AccountsMerge_Approach1.java`](./Solution0721_AccountsMerge_Approach1.java) · [`Solution0721_AccountsMerge_Approach2.java`](./Solution0721_AccountsMerge_Approach2.java) · [`Solution0721_AccountsMerge_Approach3.java`](./Solution0721_AccountsMerge_Approach3.java) | [Open Problem](https://leetcode.com/problems/accounts-merge/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0721_AccountsMerge_Approach1.java`](./Solution0721_AccountsMerge_Approach1.java)

```java
import java.util.*;

public class Solution0721_AccountsMerge_Approach1 {
    HashSet<String> visited = new HashSet<>();
    Map<String, List<String>> adjacent = new HashMap<String, List<String>>();
    
    private void DFS(List<String> mergedAccount, String email) {
        visited.add(email);
        // Add the email vector that contains the current component's emails
        mergedAccount.add(email);
        
        if (!adjacent.containsKey(email)) {
            return;
        }
        
        for (String neighbor : adjacent.get(email)) {
            if (!visited.contains(neighbor)) {
                DFS(mergedAccount, neighbor);
            }
        }
    }
    
    public List<List<String>> accountsMerge(List<List<String>> accountList) {
        int accountListSize = accountList.size();
        
        for (List<String> account : accountList) {
            int accountSize = account.size();
            
            // Building adjacency list
            // Adding edge between first email to all other emails in the account
            String accountFirstEmail = account.get(1);
            for (int j = 2; j < accountSize; j++) {
                String accountEmail = account.get(j);
                
                if (!adjacent.containsKey(accountFirstEmail)) {
                    adjacent.put(accountFirstEmail, new ArrayList<String>());
                }
                adjacent.get(accountFirstEmail).add(accountEmail);
                
                if (!adjacent.containsKey(accountEmail)) {
                    adjacent.put(accountEmail, new ArrayList<String>());
                }
                adjacent.get(accountEmail).add(accountFirstEmail);
            }
        }
        
        // Traverse over all th accounts to store components
        List<List<String>> mergedAccounts = new ArrayList<>();
        for (List<String> account : accountList) {
            String accountName = account.get(0);
            String accountFirstEmail = account.get(1);
            
            // If email is visited, then it's a part of different component
            // Hence perform DFS only if email is not visited yet
            if (!visited.contains(accountFirstEmail)) {
                List<String> mergedAccount = new ArrayList<>();
                // Adding account name at the 0th index
                mergedAccount.add(accountName);
                
                DFS(mergedAccount, accountFirstEmail);
                Collections.sort(mergedAccount.subList(1, mergedAccount.size())); 
                mergedAccounts.add(mergedAccount);
            }
        }
        
        return mergedAccounts;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0721_AccountsMerge_Approach2.java`](./Solution0721_AccountsMerge_Approach2.java)

```java
import java.util.*;

class DSU {
    int representative [];
    int size [];
    
    DSU(int sz) {
        representative = new int[sz];
        size = new int[sz];
        
        for (int i = 0; i < sz; ++i) {
            // Initially each group is its own representative
            representative[i] = i;
            // Intialize the size of all groups to 1
            size[i] = 1;
        }
    }
    
    // Finds the representative of group x
    public int findRepresentative(int x) {
        if (x == representative[x]) {
            return x;
        }
        
        // This is path compression
        return representative[x] = findRepresentative(representative[x]);
    }
    
    // Unite the group that contains "a" with the group that contains "b"
    public void unionBySize(int a, int b) {
        int representativeA = findRepresentative(a);
        int representativeB = findRepresentative(b);
        
        // If nodes a and b already belong to the same group, do nothing.
        if (representativeA == representativeB) {
            return;
        }
        
        // Union by size: point the representative of the smaller
        // group to the representative of the larger group.
        if (size[representativeA] >= size[representativeB]) {
            size[representativeA] += size[representativeB];
            representative[representativeB] = representativeA;
        } else {
            size[representativeB] += size[representativeA];
            representative[representativeA] = representativeB;
        }
    }
}

public class Solution0721_AccountsMerge_Approach2 {
    public List<List<String>> accountsMerge(List<List<String>> accountList) {
        int accountListSize = accountList.size();
        DSU dsu = new DSU(accountListSize);
        
        // Maps email to their component index
        Map<String, Integer> emailGroup = new HashMap<>();
        
        for (int i = 0; i < accountListSize; i++) {
            int accountSize = accountList.get(i).size();
            
            for (int j = 1; j < accountSize; j++) {
                String email = accountList.get(i).get(j);
                String accountName = accountList.get(i).get(0);
                
                // If this is the first time seeing this email then
                // assign component group as the account index
                if (!emailGroup.containsKey(email)) {
                    emailGroup.put(email, i);
                } else {
                    // If we have seen this email before then union this
                    // group with the previous group of the email
                    dsu.unionBySize(i, emailGroup.get(email));
                }
            }
        }
        
        // Store emails corresponding to the component's representative
        Map<Integer, List<String>> components = new HashMap<Integer, List<String>>();
        for (String email : emailGroup.keySet()) {
            int group = emailGroup.get(email);
            int groupRep = dsu.findRepresentative(group);
            
            if (!components.containsKey(groupRep)) {
                components.put(groupRep, new ArrayList<String>());
            }
            
            components.get(groupRep).add(email);
        }
        
        // Sort the components and add the account name
        List<List<String>> mergedAccounts = new ArrayList<>();
        for (int group : components.keySet()) {
            List<String> component = components.get(group);
            Collections.sort(component); 
            component.add(0, accountList.get(group).get(0));
            mergedAccounts.add(component);
        }
        
        return mergedAccounts;
    }
}
```

### 💡 Approach 3: [Beats 95%🔥] | DSU made Easy🚀 | Java, C++, Python, JavaScript — [`Solution0721_AccountsMerge_Approach3.java`](./Solution0721_AccountsMerge_Approach3.java)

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

```java
import java.util.*;

public class Solution0721_AccountsMerge_Approach3 {
    class DisjointSet {
        int[] parent, rank;
        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int findUltimateParent(int node) {
            if (parent[node] == node) return node;
            return parent[node] = findUltimateParent(parent[node]); // Path Compression
        }
        void unionByRank(int u, int v) {
            int pu = findUltimateParent(u);
            int pv = findUltimateParent(v);
            if (pu == pv) return;
            if (rank[pu] < rank[pv]) parent[pu] = pv;
            else if (rank[pv] < rank[pu]) parent[pv] = pu;
            else {
                parent[pv] = pu;
                rank[pu]++;
            }
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DisjointSet ds = new DisjointSet(n);
        HashMap<String, Integer> map = new HashMap<>();

        // Map emails to account indices and union connected accounts
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String mail = accounts.get(i).get(j);
                if (map.containsKey(mail)) {
                    ds.unionByRank(i, map.get(mail));
                } else {
                    map.put(mail, i);
                }
            }
        }

        // Group emails by their ultimate parent index
        ArrayList<String>[] mergedMail = new ArrayList[n];
        for (int i = 0; i < n; i++) mergedMail[i] = new ArrayList<>();
        for (Map.Entry<String, Integer> it : map.entrySet()) {
            int node = ds.findUltimateParent(it.getValue());
            mergedMail[node].add(it.getKey());
        }

        // Format the result: Sort emails and add account names
        List<List<String>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (mergedMail[i].isEmpty()) continue;
            Collections.sort(mergedMail[i]);
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0)); // Get name from original account
            temp.addAll(mergedMail[i]);
            result.add(temp);
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0721_AccountsMerge_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0721_accounts_merge/java/Solution0721_AccountsMerge_Approach1Test.java)
- [`Solution0721_AccountsMerge_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0721_accounts_merge/java/Solution0721_AccountsMerge_Approach2Test.java)
- [`Solution0721_AccountsMerge_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0721_accounts_merge/java/Solution0721_AccountsMerge_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
