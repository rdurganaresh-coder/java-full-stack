import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1991_find_the_middle_index_in_array/python'))

import pytest

from Solution1991_FindTheMiddleIndexInArray import Solution1991_FindTheMiddleIndexInArray


def test_example1():
    assert Solution1991_FindTheMiddleIndexInArray().findMiddleIndex([2, 3, -1, 8, 4]) == 3


def test_example2():
    assert Solution1991_FindTheMiddleIndexInArray().findMiddleIndex([1, -1, 4]) == 2


def test_example3():
    assert Solution1991_FindTheMiddleIndexInArray().findMiddleIndex([2, 5]) == -1
