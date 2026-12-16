import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3459_length_of_longest_v_shaped_diagonal_segment/python'))

import pytest

from Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2 import Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2


def test_example1():
    assert Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2().lenOfVDiagonal([[2, 2, 1, 2, 2], [2, 0, 2, 2, 0], [2, 0, 1, 1, 0], [1, 0, 2, 2, 2], [2, 0, 0, 2, 2]]) == 5


def test_example2():
    assert Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2().lenOfVDiagonal([[2, 2, 2, 2, 2], [2, 0, 2, 2, 0], [2, 0, 1, 1, 0], [1, 0, 2, 2, 2], [2, 0, 0, 2, 2]]) == 4


def test_example3():
    assert Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2().lenOfVDiagonal([[1, 2, 2, 2, 2], [2, 2, 2, 2, 0], [2, 0, 0, 0, 0], [0, 0, 2, 2, 2], [2, 0, 0, 2, 0]]) == 5


def test_example4():
    assert Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2().lenOfVDiagonal([[1]]) == 1
