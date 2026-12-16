import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0724_find_pivot_index/python'))

import pytest

from Solution0724_FindPivotIndex_Approach2 import Solution0724_FindPivotIndex_Approach2


def test_example1():
    assert Solution0724_FindPivotIndex_Approach2().pivotIndex([1, 7, 3, 6, 5, 6]) == 3


def test_example2():
    assert Solution0724_FindPivotIndex_Approach2().pivotIndex([1, 2, 3]) == -1


def test_example3():
    assert Solution0724_FindPivotIndex_Approach2().pivotIndex([2, 1, -1]) == 0
