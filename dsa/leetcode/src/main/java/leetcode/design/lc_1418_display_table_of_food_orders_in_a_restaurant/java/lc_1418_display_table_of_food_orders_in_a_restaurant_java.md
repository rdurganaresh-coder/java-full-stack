<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #1418 — Display Table of Food Orders in a Restaurant

### *Design & Data Structures · Array, Hash Table, String, Sorting, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1418** | 🟡 Medium | Array, Hash Table, String, Sorting, Ordered Set | [`Solution1418_DisplayTableOfFoodOrdersInARestaurant.java`](./Solution1418_DisplayTableOfFoodOrdersInARestaurant.java) | [Open Problem](https://leetcode.com/problems/display-table-of-food-orders-in-a-restaurant/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `orders`, which represents the orders that customers have done in a restaurant. More specifically `orders[i]=[customerName_i,tableNumber_i,foodItem_i]` where `customerName_i` is the name of the customer, `tableNumber_i` is the table customer sit at, and `foodItem_i` is the item customer orders.

_Return the restaurant's “**display table** ”_. The “**display table** ” is a table whose row entries denote how many of each food item each table ordered. The first column is the table number and the remaining columns correspond to each food item in alphabetical order. The first row should be a header whose first column is “Table”, followed by the names of the food items. Note that the customer names are not part of the table. Additionally, the rows should be sorted in numerically increasing order.

**Example 1:**
    
    
    **Input:** orders = [["David","3","Ceviche"],["Corina","10","Beef Burrito"],["David","3","Fried Chicken"],["Carla","5","Water"],["Carla","5","Ceviche"],["Rous","3","Ceviche"]]
    **Output:** [["Table","Beef Burrito","Ceviche","Fried Chicken","Water"],["3","0","2","1","0"],["5","0","1","0","1"],["10","1","0","0","0"]] 
    **Explanation:** The displaying table looks like:
    **Table,Beef Burrito,Ceviche,Fried Chicken,Water**
    3    ,0           ,2      ,1            ,0
    5    ,0           ,1      ,0            ,1
    10   ,1           ,0      ,0            ,0
    For the table 3: David orders "Ceviche" and "Fried Chicken", and Rous orders "Ceviche".
    For the table 5: Carla orders "Water" and "Ceviche".
    For the table 10: Corina orders "Beef Burrito". 
    

**Example 2:**
    
    
    **Input:** orders = [["James","12","Fried Chicken"],["Ratesh","12","Fried Chicken"],["Amadeus","12","Fried Chicken"],["Adam","1","Canadian Waffles"],["Brianna","1","Canadian Waffles"]]
    **Output:** [["Table","Canadian Waffles","Fried Chicken"],["1","2","0"],["12","0","3"]] 
    **Explanation:** 
    For the table 1: Adam and Brianna order "Canadian Waffles".
    For the table 12: James, Ratesh and Amadeus order "Fried Chicken".
    

**Example 3:**
    
    
    **Input:** orders = [["Laura","2","Bean Burrito"],["Jhon","2","Beef Burrito"],["Melissa","2","Soda"]]
    **Output:** [["Table","Bean Burrito","Beef Burrito","Soda"],["2","1","1","1"]]
    

**Constraints:**

  * `1 <= orders.length <= 5 * 10^4`
  * `orders[i].length == 3`
  * `1 <= customerName_i.length, foodItem_i.length <= 20`
  * `customerName_i` and `foodItem_i` consist of lowercase and uppercase English letters and the space character.
  * `tableNumber_i `is a valid integer between `1` and `500`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Easy 100%  — [`Solution1418_DisplayTableOfFoodOrdersInARestaurant.java`](./Solution1418_DisplayTableOfFoodOrdersInARestaurant.java)

#### 📝 Explanation

**Intuition**

We are asked to build a display table of food orders in a restaurant.

Each order contains customer name, table number, and food item.

We need to show, for each table (in ascending numeric order), how many of each food item was ordered.

The header row should have "Table" followed by all unique food items (sorted alphabetically).

So the task is to aggregate counts of food per table and then format them into a table.

**Approach**

Collect all unique food items

Use a TreeSet<String> (map2) to store food names in lexicographical order.

Map each food to an index

Use a HashMap<String, Integer> (mp) to assign each food a unique index (column position).

Aggregate counts per table

Use a TreeMap<Integer, int[]> (map1) where:

Key = table number (kept sorted by TreeMap).

Value = integer array storing counts of each food item.

For each order, increment the count in the respective table’s array.

Build the final result

First row = "Table" + sorted food items.

Then for each table:

Add table number (as string).

Append counts of each food item in order.

**Complexity**

- Time complexity:
- Collect food items → 𝑂(𝑛log⁡𝑚)
-
- O(nlogm) where,
-

n = number of orders,
m = number of unique foods.

Filling counts → 𝑂(𝑛)O(n).
Constructing final table → 𝑂(𝑇⋅𝑚)

O(T⋅m) where

T = number of tables.
Overall: 𝑂(𝑛log𝑚+𝑇⋅𝑚)
O(nlogm+T⋅m)

- Space complexity:
TreeSet, HashMap, and count arrays store at most

𝑇⋅𝑚T⋅m.

Overall: 𝑂(𝑇⋅𝑚)
O(T⋅m)

_Explanation source: [original post](https://leetcode.com/problems/display-table-of-food-orders-in-a-restaurant/solutions/7189033/)_

```java
import java.util.*;

public class Solution1418_DisplayTableOfFoodOrdersInARestaurant {
    static{
        for(int i=0;i<500;i++){
            List<List<String>> t=new ArrayList<>();
            displayTable(t);
        }
    }
    public static List<List<String>> displayTable(List<List<String>> orders) {
        int n=orders.size();
        TreeMap<Integer,int[]> map1=new TreeMap<>();
        List<List<String>> arr1=new ArrayList<>();
        TreeSet<String> map2=new TreeSet<>();
        HashMap<String,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            map2.add(orders.get(i).get(2));
        }
        int k=0;
        for(String i:map2){
            mp.put(i,k++);
        }
        for(int i=0;i<n;i++){
            int tn = Integer.valueOf(orders.get(i).get(1));
            String f=orders.get(i).get(2);
           if(map1.containsKey(tn)){
             int[] tempr=map1.get(tn);
             tempr[mp.get(f)]+=1;
             map1.put(tn,tempr);
            }
            else{
                int[] te=new int[k];
                te[mp.get(f)]+=1;
                map1.put(tn,te);
            }
        }
        ArrayList<String> ar=new ArrayList<>();
        ar.add("Table");
        for(String i:map2){
            ar.add(i);
        }
        arr1.add(ar);
        for(int i:map1.keySet()){
            ArrayList<String> tab = new ArrayList<>();
            tab.add(String.valueOf(i));
            int[] t=map1.get(i);
            for(int j:t) tab.add(String.valueOf(j));
            arr1.add(tab);
        }
        return arr1;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1418_DisplayTableOfFoodOrdersInARestaurantTest.java`](../../../../../../test/java/leetcode/design/lc_1418_display_table_of_food_orders_in_a_restaurant/java/Solution1418_DisplayTableOfFoodOrdersInARestaurantTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
