import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0525_contiguous_array/python'))

import pytest

from Solution0525_ContiguousArray_Approach1 import Solution0525_ContiguousArray_Approach1


def test_example1():
    assert Solution0525_ContiguousArray_Approach1().findMaxLength([0, 1]) == 2


def test_example2():
    assert Solution0525_ContiguousArray_Approach1().findMaxLength([0, 1, 0]) == 2


def test_example3():
    assert Solution0525_ContiguousArray_Approach1().findMaxLength([0, 1, 1, 1, 1, 1, 0, 0, 0]) == 6
