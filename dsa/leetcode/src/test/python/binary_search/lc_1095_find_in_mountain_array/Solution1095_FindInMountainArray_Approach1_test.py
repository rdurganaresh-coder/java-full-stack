import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1095_find_in_mountain_array/python'))

import pytest

from Solution1095_FindInMountainArray_Approach1 import Solution1095_FindInMountainArray_Approach1


def test_example1():
    assert Solution1095_FindInMountainArray_Approach1().findInMountainArray([1, 2, 3, 4, 5, 3, 1], 3) == 2


def test_example2():
    assert Solution1095_FindInMountainArray_Approach1().findInMountainArray([0, 1, 2, 4, 2, 1], 3) == -1
