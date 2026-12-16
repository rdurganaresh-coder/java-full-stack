import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2001_number_of_pairs_of_interchangeable_rectangles/python'))

import pytest

from Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2 import Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2


def test_example1():
    assert Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2().interchangeableRectangles([[4, 8], [3, 6], [10, 20], [15, 30]]) == 6


def test_example2():
    assert Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2().interchangeableRectangles([[4, 5], [7, 8]]) == 0
