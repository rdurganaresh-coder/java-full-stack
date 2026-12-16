import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr/python'))

import pytest

from Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2 import Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2


def test_example1():
    assert Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2().maxAdjacentDistance([1, 2, 4]) == 3


def test_example2():
    assert Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2().maxAdjacentDistance([-5, -10, -5]) == 5
