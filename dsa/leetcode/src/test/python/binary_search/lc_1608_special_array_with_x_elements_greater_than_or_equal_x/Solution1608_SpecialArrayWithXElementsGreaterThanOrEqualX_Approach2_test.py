import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1608_special_array_with_x_elements_greater_than_or_equal_x/python'))

import pytest

from Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2 import Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2


def test_example1():
    assert Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2().specialArray([3, 5]) == 2


def test_example2():
    assert Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2().specialArray([0, 0]) == -1


def test_example3():
    assert Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2().specialArray([0, 4, 3, 0, 4]) == 3
