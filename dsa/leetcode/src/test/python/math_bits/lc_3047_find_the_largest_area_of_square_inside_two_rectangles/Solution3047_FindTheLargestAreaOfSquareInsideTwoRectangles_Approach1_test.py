import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3047_find_the_largest_area_of_square_inside_two_rectangles/python'))

import pytest

from Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1 import Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1


def test_example1():
    assert Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1().largestSquareArea([[1, 1], [2, 2], [3, 1]], [[3, 3], [4, 4], [6, 6]]) == 1


def test_example2():
    assert Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1().largestSquareArea([[1, 1], [1, 3], [1, 5]], [[5, 5], [5, 7], [5, 9]]) == 4


def test_example3():
    assert Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1().largestSquareArea([[1, 1], [2, 2], [1, 2]], [[3, 3], [4, 4], [3, 4]]) == 1


def test_example4():
    assert Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1().largestSquareArea([[1, 1], [3, 3], [3, 1]], [[2, 2], [4, 4], [4, 2]]) == 0
