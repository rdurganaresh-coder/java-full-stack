import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1509_minimum_difference_between_largest_and_smallest_value_in_three/python'))

import pytest

from Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1 import Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1


def test_example1():
    assert Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1().minDifference([5, 3, 2, 4]) == 0


def test_example2():
    assert Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1().minDifference([1, 5, 0, 10, 14]) == 1


def test_example3():
    assert Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1().minDifference([3, 100, 20]) == 0
