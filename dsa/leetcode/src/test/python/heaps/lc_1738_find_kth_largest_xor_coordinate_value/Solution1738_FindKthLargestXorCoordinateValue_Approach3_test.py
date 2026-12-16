import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1738_find_kth_largest_xor_coordinate_value/python'))

import pytest

from Solution1738_FindKthLargestXorCoordinateValue_Approach3 import Solution1738_FindKthLargestXorCoordinateValue_Approach3


def test_example1():
    assert Solution1738_FindKthLargestXorCoordinateValue_Approach3().kthLargestValue([[5, 2], [1, 6]], 1) == 7


def test_example2():
    assert Solution1738_FindKthLargestXorCoordinateValue_Approach3().kthLargestValue([[5, 2], [1, 6]], 2) == 5


def test_example3():
    assert Solution1738_FindKthLargestXorCoordinateValue_Approach3().kthLargestValue([[5, 2], [1, 6]], 3) == 4
