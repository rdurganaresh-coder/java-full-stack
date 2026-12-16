import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1725_number_of_rectangles_that_can_form_the_largest_square/python'))

import pytest

from Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare import Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare


def test_example1():
    assert Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare().countGoodRectangles([[5, 8], [3, 9], [5, 12], [16, 5]]) == 3


def test_example2():
    assert Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare().countGoodRectangles([[2, 3], [3, 7], [4, 3], [3, 7]]) == 3
