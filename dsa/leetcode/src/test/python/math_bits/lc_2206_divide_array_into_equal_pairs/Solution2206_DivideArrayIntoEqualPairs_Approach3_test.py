import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2206_divide_array_into_equal_pairs/python'))

import pytest

from Solution2206_DivideArrayIntoEqualPairs_Approach3 import Solution2206_DivideArrayIntoEqualPairs_Approach3


def test_example1():
    assert Solution2206_DivideArrayIntoEqualPairs_Approach3().divideArray([3, 2, 3, 2, 2, 2]) == True


def test_example2():
    assert Solution2206_DivideArrayIntoEqualPairs_Approach3().divideArray([1, 2, 3, 4]) == False
