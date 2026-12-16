[← Back to Matrices & Grids](../../README.md)

# 🧩 #661 — Image Smoother (Python)

## 📖 Problem Statement

An **image smoother** is a filter of the size `3 x 3` that can be applied to each cell of an image by rounding down the average of the cell and the eight surrounding cells (i.e., the average of the nine cells in the blue smoother). If one or more of the surrounding cells of a cell is not present, we do not consider it in the average (i.e., the average of the four cells in the red smoother).

![](../java/images/lc_0661_image_smoother_img1.jpg)

Given an `m x n` integer matrix `img` representing the grayscale of an image, return _the image after applying the smoother on each cell of it_.

**Example 1:**

![](../java/images/lc_0661_image_smoother_img2.jpg)
    
    
    **Input:** img = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** [[0,0,0],[0,0,0],[0,0,0]]
    **Explanation:**
    For the points (0,0), (0,2), (2,0), (2,2): floor(3/4) = floor(0.75) = 0
    For the points (0,1), (1,0), (1,2), (2,1): floor(5/6) = floor(0.83333333) = 0
    For the point (1,1): floor(8/9) = floor(0.88888889) = 0
    

**Example 2:**

![](../java/images/lc_0661_image_smoother_img3.jpg)
    
    
    **Input:** img = [[100,200,100],[200,50,200],[100,200,100]]
    **Output:** [[137,141,137],[141,138,141],[137,141,137]]
    **Explanation:**
    For the points (0,0), (0,2), (2,0), (2,2): floor((100+200+200+50)/4) = floor(137.5) = 137
    For the points (0,1), (1,0), (1,2), (2,1): floor((200+200+50+200+100+100)/6) = floor(141.666667) = 141
    For the point (1,1): floor((50+200+200+200+200+100+100+100+100)/9) = floor(138.888889) = 138
    

**Constraints:**

  * `m == img.length`
  * `n == img[i].length`
  * `1 <= m, n <= 200`
  * `0 <= img[i][j] <= 255`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0661_ImageSmoother_Approach1_test.py`](../../../../../../test/python/matrix/lc_0661_image_smoother/Solution0661_ImageSmoother_Approach1_test.py) · [`Solution0661_ImageSmoother_Approach2_test.py`](../../../../../../test/python/matrix/lc_0661_image_smoother/Solution0661_ImageSmoother_Approach2_test.py) · [`Solution0661_ImageSmoother_Approach3_test.py`](../../../../../../test/python/matrix/lc_0661_image_smoother/Solution0661_ImageSmoother_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0661_ImageSmoother_Approach1.py`](./Solution0661_ImageSmoother_Approach1.py)

```python
class Solution0661_ImageSmoother_Approach1:
    def imageSmoother(self, img: List[List[int]]) -> List[List[int]]:
        # Save the dimensions of the image.
        m = len(img)
        n = len(img[0])

        # Create a new image of the same dimension as the input image.
        smooth_img = [[0] * n for _ in range(m)]

        # Iterate over the cells of the image.
        for i in range(m):
            for j in range(n):
                # Initialize the sum and count
                sum = 0
                count = 0

                # Iterate over all plausible nine indices.
                for x in (i - 1, i, i + 1):
                    for y in (j - 1, j, j + 1):
                        # If the indices form valid neighbor
                        if 0 <= x < m and 0 <= y < n:
                            sum += img[x][y]
                            count += 1

                # Store the rounded down value in smooth_img[i][j].
                smooth_img[i][j] = sum // count

        # Return the smooth image.
        return smooth_img
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0661_ImageSmoother_Approach2.py`](./Solution0661_ImageSmoother_Approach2.py)

```python
class Solution0661_ImageSmoother_Approach2:
    def imageSmoother(self, img: List[List[int]]) -> List[List[int]]:
        # Save the dimensions of the image.
        m = len(img)
        n = len(img[0])

        # Create a temp array of size n.
        temp = [0] * n

        prev_val = 0

        # Iterate over the cells of the image.
        for i in range(m):
            for j in range(n):
                # Initialize the sum and count
                sum = 0
                count = 0

                # Bottom neighbors
                if i + 1 < m:
                    if j - 1 >= 0:
                        sum += img[i + 1][j - 1]
                        count += 1
                    sum += img[i + 1][j]
                    count += 1
                    if j + 1 < n:
                        sum += img[i + 1][j + 1]
                        count += 1

                # Next neighbor
                if j + 1 < n:
                    sum += img[i][j + 1]
                    count += 1

                # This cell
                sum += img[i][j]
                count += 1

                # Previous neighbor
                if j - 1 >= 0:
                    sum += temp[j - 1]
                    count += 1

                # Top neighbors
                if i - 1 >= 0:
                    # Left-top corner-sharing neighbor.
                    if j - 1 >=  0:
                        sum += prev_val
                        count += 1

                    # Top edge-sharing neighbor.
                    sum += temp[j]
                    count += 1

                    # Right-top corner-sharing neighbor.
                    if j + 1 < n:
                        sum += temp[j + 1]
                        count += 1

                # Store the original value of temp[j], which represents
                # original value of img[i - 1][j].
                if i - 1 >= 0:
                    prev_val = temp[j]

                # Save current value of img[i][j] in temp[j].
                temp[j] = img[i][j]

                # Overwrite with smoothed value.
                img[i][j] = sum // count

        # Return the smooth image.
        return img
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0661_ImageSmoother_Approach3.py`](./Solution0661_ImageSmoother_Approach3.py)

```python
class Solution0661_ImageSmoother_Approach3:
    def imageSmoother(self, img: List[List[int]]) -> List[List[int]]:
        # Save the dimensions of the image.
        m = len(img)
        n = len(img[0])

        # Iterate over the cells of the image.
        for i in range(m):
            for j in range(n):
                # Initialize the sum and count
                sum = 0
                count = 0

                # Iterate over all plausible nine indices.
                for x in (i - 1, i, i + 1):
                    for y in (j - 1, j, j + 1):
                        # If the indices form valid neighbor
                        if 0 <= x < m and 0 <= y < n:
                            # Extract the original value of img[x][y].
                            sum += img[x][y] % 256
                            count += 1

                # Encode the smoothed value in img[i][j].
                img[i][j] += (sum // count) * 256

        # Extract the smoothed value from encoded img[i][j].
        for i in range(m):
            for j in range(n):
                img[i][j] //= 256

        # Return the smooth image.
        return img
```
