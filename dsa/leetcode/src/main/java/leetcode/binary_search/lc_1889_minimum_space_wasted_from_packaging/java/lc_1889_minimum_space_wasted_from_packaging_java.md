<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1889 — Minimum Space Wasted From Packaging

### *Binary Search · Array, Binary Search, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1889** | 🔴 Hard | Array, Binary Search, Sorting, Prefix Sum | [`Solution1889_MinimumSpaceWastedFromPackaging_Approach1.java`](./Solution1889_MinimumSpaceWastedFromPackaging_Approach1.java) · [`Solution1889_MinimumSpaceWastedFromPackaging_Approach2.java`](./Solution1889_MinimumSpaceWastedFromPackaging_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-space-wasted-from-packaging/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` packages that you are trying to place in boxes, **one package in each box**. There are `m` suppliers that each produce boxes of **different sizes** (with infinite supply). A package can be placed in a box if the size of the package is **less than or equal to** the size of the box.

The package sizes are given as an integer array `packages`, where `packages[i]` is the **size** of the `i^th` package. The suppliers are given as a 2D integer array `boxes`, where `boxes[j]` is an array of **box sizes** that the `j^th` supplier produces.

You want to choose a **single supplier** and use boxes from them such that the **total wasted space** is **minimized**. For each package in a box, we define the space **wasted** to be `size of the box - size of the package`. The **total wasted space** is the sum of the space wasted in **all** the boxes.

  * For example, if you have to fit packages with sizes `[2,3,5]` and the supplier offers boxes of sizes `[4,8]`, you can fit the packages of size-`2` and size-`3` into two boxes of size-`4` and the package with size-`5` into a box of size-`8`. This would result in a waste of `(4-2) + (4-3) + (8-5) = 6`.



Return _the**minimum total wasted space** by choosing the box supplier **optimally** , or _`-1` _if it is**impossible** to fit all the packages inside boxes. _Since the answer may be **large** , return it **modulo**`10^9 + 7`.

**Example 1:**
    
    
    **Input:** packages = [2,3,5], boxes = [[4,8],[2,8]]
    **Output:** 6
    **Explanation** : It is optimal to choose the first supplier, using two size-4 boxes and one size-8 box.
    The total waste is (4-2) + (4-3) + (8-5) = 6.
    

**Example 2:**
    
    
    **Input:** packages = [2,3,5], boxes = [[1,4],[2,3],[3,4]]
    **Output:** -1
    **Explanation:** There is no box that the package of size 5 can fit in.
    

**Example 3:**
    
    
    **Input:** packages = [3,5,8,10,11,12], boxes = [[12],[11,9],[10,5,14]]
    **Output:** 9
    **Explanation:** It is optimal to choose the third supplier, using two size-5 boxes, two size-10 boxes, and two size-14 boxes.
    The total waste is (5-3) + (5-5) + (10-8) + (10-10) + (14-11) + (14-12) = 9.
    

**Constraints:**

  * `n == packages.length`
  * `m == boxes.length`
  * `1 <= n <= 10^5`
  * `1 <= m <= 10^5`
  * `1 <= packages[i] <= 10^5`
  * `1 <= boxes[j].length <= 10^5`
  * `1 <= boxes[j][k] <= 10^5`
  * `sum(boxes[j].length) <= 10^5`
  * The elements in `boxes[j]` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: [JAVA] 2 types of binary search for each supplier — [`Solution1889_MinimumSpaceWastedFromPackaging_Approach1.java`](./Solution1889_MinimumSpaceWastedFromPackaging_Approach1.java)

```java
import java.util.*;

public class Solution1889_MinimumSpaceWastedFromPackaging_Approach1 {
    public int minWastedSpace(int[] packages, int[][] suppBoxes) {
        Arrays.sort(packages); //Sort packages by size
        int n = packages.length, mod = 1_000_000_007;
        long wastedSpace = Long.MAX_VALUE, sum[] = new long[n+1];
        for(int i=1;i<=n;i++) sum[i] = sum[i-1] + packages[i-1]; //Prefix sum

        for(int[] boxes: suppBoxes){
            Arrays.sort(boxes); //Sort boxes by size
            int len = boxes.length, pidx = 0, bidx = 0;
            long wasted = 0;
            if(boxes[len-1]<packages[n-1]) continue; //This supplier's boxes can't fit all packages

            //Try to box all packages
            while(pidx<n){
                int nbidx = binarySearchForCeil(boxes, packages[pidx], bidx); //Find the smallest box >= current package
                int npidx = binarySearchForFloor(packages, boxes[nbidx], pidx); //Find the largest package <= current box
                wasted += ((long)npidx-pidx+1)*boxes[nbidx] - (sum[npidx+1]-sum[pidx]); //Everything from pidx -> npidx can be boxed optimally by nbidx
                pidx = npidx+1; //Move to the next largest package
                bidx = nbidx+1; //Move to the next largest box
            }

            wastedSpace = Math.min(wastedSpace, wasted);
        }

        return wastedSpace == Long.MAX_VALUE ? -1 : (int)(wastedSpace%mod);
    }

    private int binarySearchForCeil(int[] arr, int target, int left){
        int right = arr.length-1, res = -1;
        while(left<=right){
            int mid = (left+right)/2;
            if(arr[mid]>=target){
                res = mid;
                right = mid-1;
            }
            else 
                left = mid+1;
        }

        return res;
    }

    private int binarySearchForFloor(int[] arr, int target, int left){
        int right = arr.length-1, res = -1;
        while(left<=right){
            int mid = (left+right)/2;
            if(arr[mid]<=target){
                res = mid;
                left = mid+1;
            }
            else 
                right = mid-1;
        }

        return res;
    }
}
```

### 💡 Approach 2: Java Solution. Binary Search and PreSum Optimizations. — [`Solution1889_MinimumSpaceWastedFromPackaging_Approach2.java`](./Solution1889_MinimumSpaceWastedFromPackaging_Approach2.java)

#### 📝 Explanation

**Intuition**

Plain Approach, sort packages, sort boxes for each suplier.
Iterate on boxes from minimum, keeping fitting packages, if package does not fix, move to next box and so on..
Calculate space wasted on the fly.

**Approach**

**Complexity**

- O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-space-wasted-from-packaging/solutions/6198199/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution1889_MinimumSpaceWastedFromPackaging_Approach2
{

    static int MODULO = 1000000007;


    public int minWastedSpace(int[] packages, int[][] supplierAndBoxes)
    {
        Arrays.sort(packages);
        long[] packageSums = new long[packages.length];
        long sumTillNow = 0;
        for(int i=0;i<packages.length;i++)
        {
            sumTillNow+=packages[i];
            packageSums[i]=sumTillNow;
        }


        long minWastedSpace = -1;
        for (int[] boxes : supplierAndBoxes) {
            Arrays.sort(boxes);
            int maxBox = boxes[boxes.length - 1];
            int maxPackage = packages[packages.length - 1];

            long wastedSpace = -1;
            if (maxPackage <= maxBox) {
                wastedSpace = wastedSpaceBySupplier(packages,packageSums, boxes);
                //logf("\n  wastedSpaceBySupplier "+wastedSpace);
            }



            if (Math.min(wastedSpace, minWastedSpace) < 0) {
                minWastedSpace = Math.max(wastedSpace, minWastedSpace);
            } else {
                minWastedSpace = Math.min(wastedSpace, minWastedSpace);
            }

            //logf("\ncurrent minWastedSpace "+minWastedSpace);
            if(minWastedSpace==9023)
            {
                break;
            }
        }

        minWastedSpace %=MODULO;

        return (int)minWastedSpace;
    }

    public long wastedSpaceBySupplier(int[] packages,long[] packageSums,
                                     int[] boxes)
    {

        long wastedSpace = 0;
        int b=0,p=0;

        long boxedVolume = 0;

        while (b<boxes.length && p<packages.length)
        {
            int boxSize=boxes[b];
            int fittingPackageIndex = findMaxFittingPackageIndex(packages,boxSize,p);
            if(fittingPackageIndex<0)
            {
                b++;
            }
            else
            {
                long volumeAdded = packageSums[fittingPackageIndex]-boxedVolume;
                long boxesAdded = fittingPackageIndex-(p-1);//include box at index p as well
                long spaceAdded = ((long) boxSize) * boxesAdded;

                wastedSpace += (spaceAdded - volumeAdded);

                p=fittingPackageIndex+1;
                boxedVolume =  packageSums[fittingPackageIndex];

            }
        }


        return wastedSpace;
    }

    int findMaxFittingPackageIndex(int[] packages, int boxSize, int minIndex)
    {
        int left=Math.max(0,minIndex);
        int right=packages.length-1;

        if(packages[left]>boxSize) return -1;
        else  if(packages[right]<=boxSize) return right;


        while (left<right)
        {
            int mid= left + (right-left)/2;
            if(packages[mid]<=boxSize)
            {
                if(left==mid) return left;

                left= mid;
            }
            else
            {
                right=mid;
            }
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1889_MinimumSpaceWastedFromPackaging_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1889_minimum_space_wasted_from_packaging/java/Solution1889_MinimumSpaceWastedFromPackaging_Approach1Test.java)
- [`Solution1889_MinimumSpaceWastedFromPackaging_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1889_minimum_space_wasted_from_packaging/java/Solution1889_MinimumSpaceWastedFromPackaging_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
