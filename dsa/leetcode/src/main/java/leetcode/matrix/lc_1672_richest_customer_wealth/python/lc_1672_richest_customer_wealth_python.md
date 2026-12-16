[← Back to Matrices & Grids](../../README.md)

# 🧩 #1672 — Richest Customer Wealth (Python)

## 📖 Problem Statement

You are given an `m x n` integer grid `accounts` where `accounts[i][j]` is the amount of money the `i​​​​​^​​​​​​th​​​​` customer has in the `j​​​​​^​​​​​​th`​​​​ bank. Return _the**wealth** that the richest customer has._

A customer's **wealth** is the amount of money they have in all their bank accounts. The richest customer is the customer that has the maximum **wealth**.

**Example 1:**
    
    
    **Input:** accounts = [[1,2,3],[3,2,1]]
    **Output:** 6
    **Explanation****:**
    1st customer has wealth = 1 + 2 + 3 = 6
    2nd customer has wealth = 3 + 2 + 1 = 6
    Both customers are considered the richest with a wealth of 6 each, so return 6.
    

**Example 2:**
    
    
    **Input:** accounts = [[1,5],[7,3],[3,5]]
    **Output:** 10
    **Explanation** : 
    1st customer has wealth = 6
    2nd customer has wealth = 10 
    3rd customer has wealth = 8
    The 2nd customer is the richest with a wealth of 10.

**Example 3:**
    
    
    **Input:** accounts = [[2,8,7],[7,1,3],[1,9,5]]
    **Output:** 17
    

**Constraints:**

  * `m == accounts.length`
  * `n == accounts[i].length`
  * `1 <= m, n <= 50`
  * `1 <= accounts[i][j] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1672_RichestCustomerWealth_Approach1_test.py`](../../../../../../test/python/matrix/lc_1672_richest_customer_wealth/Solution1672_RichestCustomerWealth_Approach1_test.py) · [`Solution1672_RichestCustomerWealth_Approach2_test.py`](../../../../../../test/python/matrix/lc_1672_richest_customer_wealth/Solution1672_RichestCustomerWealth_Approach2_test.py)

### 🐍 Python 1: Clean & Simple ✅ | Easy Explanation 🧠 | Beats 100% 🔥 | Efficient ⚡ — [`Solution1672_RichestCustomerWealth_Approach1.py`](./Solution1672_RichestCustomerWealth_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the maximum wealth among all customers, where each customer's wealth is the sum of money across all their bank accounts. We need to calculate the total wealth for each customer and return the highest value found.

**Approach**

We'll use a maximum tracking approach with sum calculation:
1. **Initialize maximum tracker**: Start with 0 as the baseline wealth
2. **Customer iteration**: Process each customer's account array
3. **Wealth calculation**: Sum all accounts for the current customer
4. **Maximum comparison**: Compare current customer's wealth with the tracked maximum
5. **Update tracking**: Keep the higher value between current maximum and new wealth
6. **Return result**: Final maximum represents the richest customer's wealth

This approach efficiently finds the maximum wealth by computing each customer's total and maintaining the running maximum.

**Complexity**

- Time complexity: $$O(m \times n)$$
  Where m is the number of customers and n is the average number of accounts per customer.

- Space complexity: $$O(1)$$
  We only use constant extra space for the maximum wealth tracker.

_Explanation source: [original post](https://leetcode.com/problems/richest-customer-wealth/solutions/7227528/)_

```python
class Solution1672_RichestCustomerWealth_Approach1(object):
    def maximumWealth(self, accounts):
        rich = 0
        for i in accounts:
            rich = max(rich, sum(i))
        return rich
```

### 🐍 Python 2: [Java / Python / C++ / C / JavaScript / C#] 100% easy to understand  — [`Solution1672_RichestCustomerWealth_Approach2.py`](./Solution1672_RichestCustomerWealth_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to determine the maximum wealth among customers, where each customer's wealth is the sum of their account balances. The goal is to identify the customer with the highest total wealth.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Iterate through each customer: For each customer, sum the balances of all their accounts.
2. Track the maximum sum: Keep a running maximum of these sums.
3. Return the maximum: After processing all customers, the maximum sum represents the wealthiest customer.

**Complexity**

- Time complexity:
O(m * n), where m is the number of customers and n is the number of accounts per customer. This is because we examine each account of every customer.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
O(1), as we use a fixed amount of extra space regardless of input size.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If this helped you understand the problem or saved you time, a quick upvote would mean a lot! Thanks for supporting helpful content :)**

_Explanation source: [original post](https://leetcode.com/problems/richest-customer-wealth/solutions/7101899/)_

```python
class Solution1672_RichestCustomerWealth_Approach2:
    def maximumWealth(self, accounts: list[list[int]]) -> int:
        max_wealth = 0
        for customer in accounts:
            max_wealth = max(max_wealth, sum(customer))
        return max_wealth
```
