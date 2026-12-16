<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2115 — Find All Possible Recipes from Given Supplies

### *Graphs & Shortest Path · Array, Hash Table, String, Graph Theory, Topological Sort, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2115** | 🟡 Medium | Array, Hash Table, String, Graph Theory, Topological Sort, Directed Acyclic Graph | [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1.java`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1.java) · [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2.java`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2.java) · [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3.java`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have information about `n` different recipes. You are given a string array `recipes` and a 2D string array `ingredients`. The `i^th` recipe has the name `recipes[i]`, and you can **create** it if you have **all** the needed ingredients from `ingredients[i]`. A recipe can also be an ingredient for **other** recipes, i.e., `ingredients[i]` may contain a string that is in `recipes`.

You are also given a string array `supplies` containing all the ingredients that you initially have, and you have an infinite supply of all of them.

Return _a list of all the recipes that you can create._ You may return the answer in **any order**.

Note that two recipes may contain each other in their ingredients.

**Example 1:**
    
    
    **Input:** recipes = ["bread"], ingredients = [["yeast","flour"]], supplies = ["yeast","flour","corn"]
    **Output:** ["bread"]
    **Explanation:**
    We can create "bread" since we have the ingredients "yeast" and "flour".
    

**Example 2:**
    
    
    **Input:** recipes = ["bread","sandwich"], ingredients = [["yeast","flour"],["bread","meat"]], supplies = ["yeast","flour","meat"]
    **Output:** ["bread","sandwich"]
    **Explanation:**
    We can create "bread" since we have the ingredients "yeast" and "flour".
    We can create "sandwich" since we have the ingredient "meat" and can create the ingredient "bread".
    

**Example 3:**
    
    
    **Input:** recipes = ["bread","sandwich","burger"], ingredients = [["yeast","flour"],["bread","meat"],["sandwich","meat","bread"]], supplies = ["yeast","flour","meat"]
    **Output:** ["bread","sandwich","burger"]
    **Explanation:**
    We can create "bread" since we have the ingredients "yeast" and "flour".
    We can create "sandwich" since we have the ingredient "meat" and can create the ingredient "bread".
    We can create "burger" since we have the ingredient "meat" and can create the ingredients "bread" and "sandwich".
    

**Constraints:**

  * `n == recipes.length == ingredients.length`
  * `1 <= n <= 100`
  * `1 <= ingredients[i].length, supplies.length <= 100`
  * `1 <= recipes[i].length, ingredients[i][j].length, supplies[k].length <= 10`
  * `recipes[i], ingredients[i][j]`, and `supplies[k]` consist only of lowercase English letters.
  * All the values of `recipes` and `supplies` combined are unique.
  * Each `ingredients[i]` does not contain any duplicate values.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1.java`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Method 1: Bruteforce**
Repeated BFS till no any more finding

1. Put all supplies into a HashSet, `seen`, for checking the availability in `O(1)` time;
2. Put into a Queue all indexes of the recipes;
3. BFS and put into `seen` all recipes that we currently can create; put back into the Queue if a recipe we currently can not create;
4. After any round of breadth search, if no any more recipe we can create, return the recipes we found so far.

----

**Method 2: Topological sort**
1. For each recipe, count its non-available ingredients as in degree; Store (non-available ingredient, dependent recipes) as HashMap;
2. Store all 0-in-degree recipes into a list as the starting points of topological sort;
3. Use topogical sort to decrease the in degree of recipes, whenever the in-degree reaches `0`, add it to return list.

Simpler version is as follows:

Assumption: `ingredients do not contain any recipe`.
1. For each recipe, count its dependent ingredients as in degree; Store (ingredient, recipes that dependent on it) as HashMap;
2. Use the `supplies` as the starting points of topological sort;
3. Use topogical sort to decrease the in degree of recipes, whenever the in-degree reaches `0`, add it to return list.

We can further simplify a bit the above Python 3 code, if you do NOT mind modifying the input `supplies`: get rid of the deque `available` and use `supplies` instead.

----

**Q & A**
Q1: Please explain the below statement(particularly how these set() funtion here).

A1: `ingredient_to_recipe.pop(ing, set())`: If existing, the dict will remove the  entry (key, value) and return the value corresponding to the key; if not, the dict will return the default value, a empty set.

Therefore, if the key `ing` is in the dict, `ingredient_to_recipe`, the statement will one by one traverse the value, the set corresponding to `ing`; if not, it will NOT iterate into a empty set.

Q2: Can you explain the intuition behind mapping ingredients to recipes instead of recipes to ingredients?
A2: Mapping ingredients to recipes is an iterative way, and from recipes to ingredients is a recursive way. Topological Sort I used is an iterative algorithm to handle the problem.

Since the problem ask us to find all of the possible recipes, and it says that "Ingredients to a recipe may need to be created from other recipes", we build nonavailable ingredient to its dependent recipe mapping to implement the Topological Sort algorithm. You may need to learn the algorithm if you are not familiar with it.

**End of Q & A**

_Explanation source: [original post](https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/solutions/1646584/)_

```java
import java.util.*;

public class Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1 {

    public List<String> findAllRecipes(
        String[] recipes,
        List<List<String>> ingredients,
        String[] supplies
    ) {
        // Track available ingredients and recipes
        Set<String> available = new HashSet<>();
        for (String supply : supplies) {
            available.add(supply);
        }

        // Queue to process recipe indices
        Queue<Integer> recipeQueue = new LinkedList<>();
        for (int idx = 0; idx < recipes.length; ++idx) {
            recipeQueue.offer(idx);
        }

        List<String> createdRecipes = new ArrayList<>();
        int lastSize = -1;

        // Continue while we keep finding new recipes
        while (available.size() > lastSize) {
            lastSize = available.size();
            int queueSize = recipeQueue.size();

            // Process all recipes in current queue
            while (queueSize-- > 0) {
                int recipeIdx = recipeQueue.poll();
                boolean canCreate = true;

                // Check if all ingredients are available
                for (String ingredient : ingredients.get(recipeIdx)) {
                    if (!available.contains(ingredient)) {
                        canCreate = false;
                        break;
                    }
                }

                if (!canCreate) {
                    recipeQueue.offer(recipeIdx);
                } else {
                    // Recipe can be created - add to available items
                    available.add(recipes[recipeIdx]);
                    createdRecipes.add(recipes[recipeIdx]);
                }
            }
        }

        return createdRecipes;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2.java`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2.java)

```java
import java.util.*;

public class Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2 {

    public List<String> findAllRecipes(
        String[] recipes,
        List<List<String>> ingredients,
        String[] supplies
    ) {
        List<String> possibleRecipes = new ArrayList<>();
        // Track if ingredient/recipe can be made
        Map<String, Boolean> canMake = new HashMap<>();
        // Map recipe name to its index in ingredients list
        Map<String, Integer> recipeToIndex = new HashMap<>();

        // Mark all initial supplies as available
        for (String supply : supplies) {
            canMake.put(supply, true);
        }

        // Create recipe to index mapping
        for (int idx = 0; idx < recipes.length; idx++) {
            recipeToIndex.put(recipes[idx], idx);
        }

        // Try to make each recipe using DFS
        for (String recipe : recipes) {
            checkRecipe(
                recipe,
                ingredients,
                new HashSet<String>(),
                canMake,
                recipeToIndex
            );
            if (canMake.get(recipe)) {
                possibleRecipes.add(recipe);
            }
        }

        return possibleRecipes;
    }

    private void checkRecipe(
        String recipe,
        List<List<String>> ingredients,
        Set<String> visited,
        Map<String, Boolean> canMake,
        Map<String, Integer> recipeToIndex
    ) {
        // Return if we already know if recipe can be made
        if (canMake.containsKey(recipe) && canMake.get(recipe)) {
            return;
        }

        // Not a valid recipe or cycle detected
        if (!recipeToIndex.containsKey(recipe) || visited.contains(recipe)) {
            canMake.put(recipe, false);
            return;
        }

        visited.add(recipe);

        // Check if we can make all required ingredients
        List<String> neededIngredients = ingredients.get(
            recipeToIndex.get(recipe)
        );
        for (String ingredient : neededIngredients) {
            checkRecipe(
                ingredient,
                ingredients,
                visited,
                canMake,
                recipeToIndex
            );
            if (!canMake.get(ingredient)) {
                canMake.put(recipe, false);
                return;
            }
        }

        // All ingredients can be made
        canMake.put(recipe, true);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3.java`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3.java)

```java
import java.util.*;

public class Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3 {

    public List<String> findAllRecipes(
        String[] recipes,
        List<List<String>> ingredients,
        String[] supplies
    ) {
        // Store available supplies
        Set<String> availableSupplies = new HashSet<>();
        // Map recipe to its index
        Map<String, Integer> recipeToIndex = new HashMap<>();
        // Map ingredient to recipes that need it
        Map<String, List<String>> dependencyGraph = new HashMap<>();

        // Initialize available supplies
        for (String supply : supplies) {
            availableSupplies.add(supply);
        }

        // Create recipe to index mapping
        for (int idx = 0; idx < recipes.length; idx++) {
            recipeToIndex.put(recipes[idx], idx);
        }

        // Count of non-supply ingredients needed for each recipe
        int[] inDegree = new int[recipes.length];

        // Build dependency graph
        for (int recipeIdx = 0; recipeIdx < recipes.length; recipeIdx++) {
            for (String ingredient : ingredients.get(recipeIdx)) {
                if (!availableSupplies.contains(ingredient)) {
                    // Add edge: ingredient -> recipe
                    dependencyGraph.putIfAbsent(
                        ingredient,
                        new ArrayList<String>()
                    );
                    dependencyGraph.get(ingredient).add(recipes[recipeIdx]);
                    inDegree[recipeIdx]++;
                }
            }
        }

        // Start with recipes that only need supplies
        Queue<Integer> queue = new LinkedList<>();
        for (int recipeIdx = 0; recipeIdx < recipes.length; recipeIdx++) {
            if (inDegree[recipeIdx] == 0) {
                queue.add(recipeIdx);
            }
        }

        // Process recipes in topological order
        List<String> createdRecipes = new ArrayList<>();
        while (!queue.isEmpty()) {
            int recipeIdx = queue.poll();
            String recipe = recipes[recipeIdx];
            createdRecipes.add(recipe);

            // Skip if no recipes depend on this one
            if (!dependencyGraph.containsKey(recipe)) continue;

            // Update recipes that depend on current recipe
            for (String dependentRecipe : dependencyGraph.get(recipe)) {
                if (--inDegree[recipeToIndex.get(dependentRecipe)] == 0) {
                    queue.add(recipeToIndex.get(dependentRecipe));
                }
            }
        }

        return createdRecipes;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2115_find_all_possible_recipes_from_given_supplies/java/Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1Test.java)
- [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2115_find_all_possible_recipes_from_given_supplies/java/Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2Test.java)
- [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2115_find_all_possible_recipes_from_given_supplies/java/Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
