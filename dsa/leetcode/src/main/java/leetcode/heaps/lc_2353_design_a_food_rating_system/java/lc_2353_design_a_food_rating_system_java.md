<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2353 — Design a Food Rating System

### *Heaps & Priority Queues · Array, Hash Table, String, Design, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2353** | 🟡 Medium | Array, Hash Table, String, Design, Heap (Priority Queue), Ordered Set | [`Solution2353_DesignAFoodRatingSystem_Approach1.java`](./Solution2353_DesignAFoodRatingSystem_Approach1.java) · [`Solution2353_DesignAFoodRatingSystem_Approach2.java`](./Solution2353_DesignAFoodRatingSystem_Approach2.java) · [`Solution2353_DesignAFoodRatingSystem_Approach3.java`](./Solution2353_DesignAFoodRatingSystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-a-food-rating-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a food rating system that can do the following:

  * **Modify** the rating of a food item listed in the system.
  * Return the highest-rated food item for a type of cuisine in the system.



Implement the `FoodRatings` class:

  * `FoodRatings(String[] foods, String[] cuisines, int[] ratings)` Initializes the system. The food items are described by `foods`, `cuisines` and `ratings`, all of which have a length of `n`. 
    * `foods[i]` is the name of the `i^th` food,
    * `cuisines[i]` is the type of cuisine of the `i^th` food, and
    * `ratings[i]` is the initial rating of the `i^th` food.
  * `void changeRating(String food, int newRating)` Changes the rating of the food item with the name `food`.
  * `String highestRated(String cuisine)` Returns the name of the food item that has the highest rating for the given type of `cuisine`. If there is a tie, return the item with the **lexicographically smaller** name.



Note that a string `x` is lexicographically smaller than string `y` if `x` comes before `y` in dictionary order, that is, either `x` is a prefix of `y`, or if `i` is the first position such that `x[i] != y[i]`, then `x[i]` comes before `y[i]` in alphabetic order.

**Example 1:**
    
    
    **Input**
    ["FoodRatings", "highestRated", "highestRated", "changeRating", "highestRated", "changeRating", "highestRated"]
    [[["kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"], ["korean", "japanese", "japanese", "greek", "japanese", "korean"], [9, 12, 8, 15, 14, 7]], ["korean"], ["japanese"], ["sushi", 16], ["japanese"], ["ramen", 16], ["japanese"]]
    **Output**
    [null, "kimchi", "ramen", null, "sushi", null, "ramen"]
    
    **Explanation**
    FoodRatings foodRatings = new FoodRatings(["kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"], ["korean", "japanese", "japanese", "greek", "japanese", "korean"], [9, 12, 8, 15, 14, 7]);
    foodRatings.highestRated("korean"); // return "kimchi"
                                        // "kimchi" is the highest rated korean food with a rating of 9.
    foodRatings.highestRated("japanese"); // return "ramen"
                                          // "ramen" is the highest rated japanese food with a rating of 14.
    foodRatings.changeRating("sushi", 16); // "sushi" now has a rating of 16.
    foodRatings.highestRated("japanese"); // return "sushi"
                                          // "sushi" is the highest rated japanese food with a rating of 16.
    foodRatings.changeRating("ramen", 16); // "ramen" now has a rating of 16.
    foodRatings.highestRated("japanese"); // return "ramen"
                                          // Both "sushi" and "ramen" have a rating of 16.
                                          // However, "ramen" is lexicographically smaller than "sushi".
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `n == foods.length == cuisines.length == ratings.length`
  * `1 <= foods[i].length, cuisines[i].length <= 10`
  * `foods[i]`, `cuisines[i]` consist of lowercase English letters.
  * `1 <= ratings[i] <= 10^8`
  * All the strings in `foods` are **distinct**.
  * `food` will be the name of a food item in the system across all calls to `changeRating`.
  * `cuisine` will be a type of cuisine of **at least one** food item in the system across all calls to `highestRated`.
  * At most `2 * 10^4` calls **in total** will be made to `changeRating` and `highestRated`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2353_DesignAFoodRatingSystem_Approach1.java`](./Solution2353_DesignAFoodRatingSystem_Approach1.java)

```java
import java.util.*;

public class Solution2353_DesignAFoodRatingSystem_Approach1 {
    class Food implements Comparable<Food> {
        // Store the food's rating.
        public int foodRating;
        // Store the food's name.
        public String foodName;
    
        public Food(int foodRating, String foodName) {
            this.foodRating = foodRating;
            this.foodName = foodName;
        }
    
        // Implement the compareTo method for comparison
        @Override
        public int compareTo(Food other) {
            // If food ratings are the same, sort based on their names (lexicographically smaller name food will be on top)
            if (foodRating == other.foodRating) {
                return foodName.compareTo(other.foodName);
            }
            // Sort based on food rating (bigger rating food will be on top)
            return -1 * Integer.compare(foodRating, other.foodRating);
        }
    }
    
    class FoodRatings {
        // Map food with its rating.
        private Map<String, Integer> foodRatingMap;
        // Map food with the cuisine it belongs to.
        private Map<String, String> foodCuisineMap;
    
        // Store all food of a cuisine in a priority queue (to sort them on ratings/name)
        // Priority queue element -> Food: (foodRating, foodName)
        private Map<String, PriorityQueue<Food>> cuisineFoodMap;
    
        public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
            foodRatingMap = new HashMap<>();
            foodCuisineMap = new HashMap<>();
            cuisineFoodMap = new HashMap<>();
    
            for (int i = 0; i < foods.length; ++i) {
                // Store 'rating' and 'cuisine' of the current 'food' in 'foodRatingMap' and 'foodCuisineMap' maps.
                foodRatingMap.put(foods[i], ratings[i]);
                foodCuisineMap.put(foods[i], cuisines[i]);
                // Insert the '(rating, name)' element into the current cuisine's priority queue.
                cuisineFoodMap.computeIfAbsent(cuisines[i], k -> new PriorityQueue<>()).add(new Food(ratings[i], foods[i]));
            }
        }
    
        public void changeRating(String food, int newRating) {
            // Update food's rating in the 'foodRating' map.
            foodRatingMap.put(food, newRating);
            // Insert the '(new food rating, food name)' element into the respective cuisine's priority queue.
            String cuisineName = foodCuisineMap.get(food);
            cuisineFoodMap.get(cuisineName).add(new Food(newRating, food));
        }
    
        public String highestRated(String cuisine) {
            // Get the highest rated 'food' of 'cuisine'.
            Food highestRated = cuisineFoodMap.get(cuisine).peek();
    
            // If the latest rating of 'food' doesn't match the 'rating' on which it was sorted in the priority queue,
            // then we discard this element from the priority queue.
            while (foodRatingMap.get(highestRated.foodName) != highestRated.foodRating) {
                cuisineFoodMap.get(cuisine).poll();
                highestRated = cuisineFoodMap.get(cuisine).peek();
            }
    
            // Return the name of the highest-rated 'food' of 'cuisine'.
            return highestRated.foodName;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2353_DesignAFoodRatingSystem_Approach2.java`](./Solution2353_DesignAFoodRatingSystem_Approach2.java)

```java
import java.util.*;

public class Solution2353_DesignAFoodRatingSystem_Approach2 {
    class FoodRatings {
        // Map food with its rating.
        private Map<String, Integer> foodRatingMap = new HashMap<>();
        // Map food with cuisine it belongs to.
        private Map<String, String> foodCuisineMap = new HashMap<>();
    
        // Store all food of cuisine in set (to sort them on ratings/name)
        // Set element -> Pair: (-1 * foodRating, foodName)
        private Map<String, TreeSet<Pair<Integer, String>>> cuisineFoodMap = new HashMap<>();
    
        public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
            for (int i = 0; i < foods.length; ++i) {
                // Store 'rating' and 'cuisine' of current 'food' in 'foodRatingMap' and 'foodCuisineMap' maps.
                foodRatingMap.put(foods[i], ratings[i]);
                foodCuisineMap.put(foods[i], cuisines[i]);
    
                // Insert the '(-1 * rating, name)' element in the current cuisine's set.
                cuisineFoodMap
                    .computeIfAbsent(cuisines[i], k -> new TreeSet<>((a, b) -> {
                        int compareByRating = Integer.compare(a.getKey(), b.getKey());
                        if (compareByRating == 0) {
                            // If ratings are equal, compare by food name (in ascending order).
                            return a.getValue().compareTo(b.getValue());
                        }
                        return compareByRating;
                    }))
                    .add(new Pair(-ratings[i], foods[i]));
            }
        }
    
        public void changeRating(String food, int newRating) {
            // Fetch cuisine name for food.
            String cuisineName = foodCuisineMap.get(food);
    
            // Find and delete the element from the respective cuisine's set.
            TreeSet<Pair<Integer, String>> cuisineSet = cuisineFoodMap.get(cuisineName);
            Pair<Integer, String> oldElement = new Pair<>(-foodRatingMap.get(food), food);
            cuisineSet.remove(oldElement);
    
            // Update food's rating in 'foodRating' map.
            foodRatingMap.put(food, newRating);
            // Insert the '(-1 * new rating, name)' element in the respective cuisine's set.
            cuisineSet.add(new Pair<>(-newRating, food));
        }
    
        public String highestRated(String cuisine) {
            Pair<Integer, String> highestRated = cuisineFoodMap.get(cuisine).first();
            // Return name of the highest rated 'food' of 'cuisine'.
            return highestRated.getValue();
        }
    }
}
```

### 💡 Approach 3: 🔥 Beats 100% in C | ✅ Very Easy | ⚡ Efficient | 🧑‍🎓 Beginner-Friendly | 📝 Simple Explanation — [`Solution2353_DesignAFoodRatingSystem_Approach3.java`](./Solution2353_DesignAFoodRatingSystem_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to support two main operations efficiently:

1. **Change the rating** of a given food.
2. **Query the highest-rated food** of a given cuisine.

To do this, we need to store:

* Food details (cuisine and rating) for easy updates.
* A way to get the highest-rated food per cuisine, which can be efficiently managed with heaps.

**Approach**

* Use a dictionary `food_info` to map each food to its `(cuisine, rating)` for constant-time updates and lookups.
* Use a dictionary `cuisine_heaps`, where each cuisine has a **max-heap** (simulated via `heapq` with negated ratings) containing `(rating, food)` tuples.
* On `changeRating`, update `food_info` and **add the new rating to the heap**. We do not remove the old one immediately (lazy deletion).
* On `highestRated`, **peek the heap's top**. If it's outdated (rating doesn’t match `food_info`), pop and check again — this keeps the heap clean over time.

**Complexity**

* **Time complexity**:

  * `__init__`: O(n log n), where n is the number of foods (each insert in heap is log n).
  * `changeRating`: O(log n) per rating change (heap push).
  * `highestRated`: Amortized O(log n) per call due to lazy deletion.

* **Space complexity**: O(n), storing food info and heaps.

_Explanation source: [original post](https://leetcode.com/problems/design-a-food-rating-system/solutions/7197758/)_

```java
public class Solution2353_DesignAFoodRatingSystem_Approach3 {
    import java.util.*;
    
    class Food {
        String name;
        String cuisine;
        int rating;
        Food(String n, String c, int r) {
            name = n;
            cuisine = c;
            rating = r;
        }
    }
    
    class FoodRatings {
        private Map<String, Food> foodToFood;
        private Map<String, TreeSet<Food>> cuisineToFoods;
    
        public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
            foodToFood = new HashMap<>();
            cuisineToFoods = new HashMap<>();
            for (int i = 0; i < foods.length; i++) {
                Food f = new Food(foods[i], cuisines[i], ratings[i]);
                foodToFood.put(foods[i], f);
                cuisineToFoods
                    .computeIfAbsent(cuisines[i], k -> new TreeSet<>( (a, b) -> {
                        if (a.rating != b.rating) return Integer.compare(b.rating, a.rating);
                        return a.name.compareTo(b.name);
                    }))
                    .add(f);
            }
        }
        
        public void changeRating(String food, int newRating) {
            Food f = foodToFood.get(food);
            TreeSet<Food> set = cuisineToFoods.get(f.cuisine);
            set.remove(f);
            f.rating = newRating;
            set.add(f);
        }
        
        public String highestRated(String cuisine) {
            return cuisineToFoods.get(cuisine).first().name;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2353_DesignAFoodRatingSystem_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2353_design_a_food_rating_system/java/Solution2353_DesignAFoodRatingSystem_Approach1Test.java)
- [`Solution2353_DesignAFoodRatingSystem_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2353_design_a_food_rating_system/java/Solution2353_DesignAFoodRatingSystem_Approach2Test.java)
- [`Solution2353_DesignAFoodRatingSystem_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2353_design_a_food_rating_system/java/Solution2353_DesignAFoodRatingSystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
