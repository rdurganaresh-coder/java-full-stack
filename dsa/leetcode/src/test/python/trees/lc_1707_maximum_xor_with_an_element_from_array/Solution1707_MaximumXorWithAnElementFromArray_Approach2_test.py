import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1707_maximum_xor_with_an_element_from_array/python'))

import pytest

from Solution1707_MaximumXorWithAnElementFromArray_Approach2 import Solution1707_MaximumXorWithAnElementFromArray_Approach2


def test_example1():
    assert Solution1707_MaximumXorWithAnElementFromArray_Approach2().maximizeXor([0, 1, 2, 3, 4], [[3, 1], [1, 3], [5, 6]]) == [3, 3, 7]


def test_example2():
    assert Solution1707_MaximumXorWithAnElementFromArray_Approach2().maximizeXor([5, 2, 4, 6, 6, 3], [[12, 4], [8, 1], [6, 3]]) == [15, -1, 5]
