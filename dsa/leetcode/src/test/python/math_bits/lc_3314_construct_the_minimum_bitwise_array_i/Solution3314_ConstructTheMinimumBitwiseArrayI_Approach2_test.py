import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3314_construct_the_minimum_bitwise_array_i/python'))

import pytest

from Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2 import Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2


def test_example1():
    assert Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2().minBitwiseArray([2, 3, 5, 7]) == [-1, 1, 4, 3]


def test_example2():
    assert Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2().minBitwiseArray([11, 13, 31]) == [9, 12, 15]
