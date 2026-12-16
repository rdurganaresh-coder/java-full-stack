<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1333 — Filter Restaurants by Vegan-Friendly, Price and Distance

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1333** | 🟡 Medium | Array, Sorting | [`Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1.java`](./Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1.java) · [`Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach2.java`](./Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach2.java) | [Open Problem](https://leetcode.com/problems/filter-restaurants-by-vegan-friendly-price-and-distance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `restaurants` where `restaurants[i] = [id_i, rating_i, veganFriendly_i, price_i, distance_i]`. You have to filter the restaurants using three filters.

The `veganFriendly` filter will be either _true_ (meaning you should only include restaurants with `veganFriendly_i` set to true) or _false_ (meaning you can include any restaurant). In addition, you have the filters `maxPrice` and `maxDistance` which are the maximum value for price and distance of restaurants you should consider respectively.

Return the array of restaurant _**IDs**_ after filtering, ordered by **rating** from highest to lowest. For restaurants with the same rating, order them by _**id**_ from highest to lowest. For simplicity `veganFriendly_i` and `veganFriendly` take value _1_ when it is _true_ , and _0_ when it is _false_.

**Example 1:**
    
    
    **Input:** restaurants = [[1,4,1,40,10],[2,8,0,50,5],[3,8,1,30,4],[4,10,0,10,3],[5,1,1,15,1]], veganFriendly = 1, maxPrice = 50, maxDistance = 10
    **Output:** [3,1,5] 
    **Explanation:** The restaurants are:
    Restaurant 1 [id=1, rating=4, veganFriendly=1, price=40, distance=10]
    Restaurant 2 [id=2, rating=8, veganFriendly=0, price=50, distance=5]
    Restaurant 3 [id=3, rating=8, veganFriendly=1, price=30, distance=4]
    Restaurant 4 [id=4, rating=10, veganFriendly=0, price=10, distance=3]
    Restaurant 5 [id=5, rating=1, veganFriendly=1, price=15, distance=1] 
    After filter restaurants with veganFriendly = 1, maxPrice = 50 and maxDistance = 10 we have restaurant 3, restaurant 1 and restaurant 5 (ordered by rating from highest to lowest). 
    

**Example 2:**
    
    
    **Input:** restaurants = [[1,4,1,40,10],[2,8,0,50,5],[3,8,1,30,4],[4,10,0,10,3],[5,1,1,15,1]], veganFriendly = 0, maxPrice = 50, maxDistance = 10
    **Output:** [4,3,2,1,5]
    **Explanation:** The restaurants are the same as in example 1, but in this case the filter veganFriendly = 0, therefore all restaurants are considered.
    

**Example 3:**
    
    
    **Input:** restaurants = [[1,4,1,40,10],[2,8,0,50,5],[3,8,1,30,4],[4,10,0,10,3],[5,1,1,15,1]], veganFriendly = 0, maxPrice = 30, maxDistance = 3
    **Output:** [4,5]
    

**Constraints:**

  * `1 <= restaurants.length <= 10^4`
  * `restaurants[i].length == 5`
  * `1 <= id_i, rating_i, price_i, distance_i <= 10^5`
  * `1 <= maxPrice, maxDistance <= 10^5`
  * `veganFriendly_i` and `veganFriendly` are 0 or 1.
  * All `id_i` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: simple and Beginner friendly || 7ms || easy understanding || just one map — [`Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1.java`](./Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/filter-restaurants-by-vegan-friendly-price-and-distance/solutions/6204756/)_

```java
import java.util.*;

public class Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1 
{
    public List<Integer> filterRestaurants(int[][] restaurants, int veg, int price, int distance) 
    {
        TreeMap<Integer, TreeSet<Integer>> map = new TreeMap<>(Collections.reverseOrder());
        List<Integer> output = new ArrayList<>();

        if(veg == 1)
        {
            for(int i = 0; i < restaurants.length; i++)
            {
                if(restaurants[i][2] == 1 && restaurants[i][3] <= price && restaurants[i][4] <= distance)
                {
                    TreeSet<Integer> desc = map.getOrDefault(restaurants[i][1], new TreeSet<>(Comparator.reverseOrder()));
                    desc.add(restaurants[i][0]);
                    map.put(restaurants[i][1], desc);
                }
            }
        }
        else
        {
            for(int i = 0; i < restaurants.length; i++)
            {
                if(restaurants[i][3] <= price && restaurants[i][4] <= distance)
                {
                    TreeSet<Integer> desc = map.getOrDefault(restaurants[i][1], new TreeSet<>(Comparator.reverseOrder()));
                    desc.add(restaurants[i][0]);
                    map.put(restaurants[i][1], desc);
                }
            }
        }

        for(Integer el : map.keySet())
        {
            for(Integer e : map.get(el))
            {
                output.add(e);
            }
        }
        return output;
    }  
}
```

### 💡 Approach 2: Sorting | Easy & Simple JAVA Solution — [`Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach2.java`](./Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/filter-restaurants-by-vegan-friendly-price-and-distance/solutions/8544403/)_

```java
import java.util.*;

public class Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach2 {
    public List<Integer> filterRestaurants(int[][] restaurants, int veganFriendly, int maxPrice, int maxDistance) {
        List<int []> list = new ArrayList<>();
        for(int i[] : restaurants){
            int price = i[3];
            int dis = i[4];
            int vegan = i[2];

            if(veganFriendly==1 && vegan!=1)continue;

            if(price<=maxPrice && dis<=maxDistance){
                list.add(i);
            }
        }

        Collections.sort(list, (a,b)->{
            if(a[1]==b[1]){
                return b[0]-a[0];
            }
            return b[1]-a[1];
        });

        List<Integer>ans = new ArrayList<>();

        for(int i[] : list){
            ans.add(i[0]);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1333_filter_restaurants_by_vegan_friendly_price_and_distance/java/Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach1Test.java)
- [`Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1333_filter_restaurants_by_vegan_friendly_price_and_distance/java/Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
