import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3315_construct_the_minimum_bitwise_array_ii/python'))

import pytest

from Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3 import Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3


def test_example1():
    assert Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3().minBitwiseArray([2, 3, 5, 7]) == [-1, 1, 4, 3]


def test_example2():
    assert Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3().minBitwiseArray([11, 13, 31]) == [9, 12, 15]
