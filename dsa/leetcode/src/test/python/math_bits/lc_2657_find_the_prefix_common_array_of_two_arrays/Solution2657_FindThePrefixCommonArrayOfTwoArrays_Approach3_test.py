import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2657_find_the_prefix_common_array_of_two_arrays/python'))

import pytest

from Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3 import Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3


def test_example1():
    assert Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3().findThePrefixCommonArray([1, 3, 2, 4], [3, 1, 2, 4]) == [0, 2, 3, 4]


def test_example2():
    assert Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach3().findThePrefixCommonArray([2, 3, 1], [3, 1, 2]) == [0, 1, 3]
