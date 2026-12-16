import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1394_find_lucky_integer_in_an_array/python'))

import pytest

from Solution1394_FindLuckyIntegerInAnArray_Approach2 import Solution1394_FindLuckyIntegerInAnArray_Approach2


def test_example1():
    assert Solution1394_FindLuckyIntegerInAnArray_Approach2().findLucky([2, 2, 3, 4]) == 2


def test_example2():
    assert Solution1394_FindLuckyIntegerInAnArray_Approach2().findLucky([1, 2, 2, 3, 3, 3]) == 3


def test_example3():
    assert Solution1394_FindLuckyIntegerInAnArray_Approach2().findLucky([2, 2, 2, 3, 3]) == -1
