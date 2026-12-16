import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1122_relative_sort_array/python'))

import pytest

from Solution1122_RelativeSortArray_Approach3 import Solution1122_RelativeSortArray_Approach3


def test_example1():
    assert Solution1122_RelativeSortArray_Approach3().relativeSortArray([2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19], [2, 1, 4, 3, 9, 6]) == [2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19]


def test_example2():
    assert Solution1122_RelativeSortArray_Approach3().relativeSortArray([28, 6, 22, 8, 44, 17], [22, 28, 8, 6]) == [22, 28, 8, 6, 17, 44]
