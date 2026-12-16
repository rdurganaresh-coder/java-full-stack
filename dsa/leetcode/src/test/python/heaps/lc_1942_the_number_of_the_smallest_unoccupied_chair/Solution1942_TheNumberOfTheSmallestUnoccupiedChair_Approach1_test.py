import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1942_the_number_of_the_smallest_unoccupied_chair/python'))

import pytest

from Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1 import Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1


def test_example1():
    assert Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1().smallestChair([[1, 4], [2, 3], [4, 6]], 1) == 1


def test_example2():
    assert Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1().smallestChair([[3, 10], [1, 5], [2, 6]], 0) == 2
