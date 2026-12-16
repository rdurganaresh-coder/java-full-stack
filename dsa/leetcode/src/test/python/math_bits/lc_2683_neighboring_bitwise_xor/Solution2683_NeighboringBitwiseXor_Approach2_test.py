import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2683_neighboring_bitwise_xor/python'))

import pytest

from Solution2683_NeighboringBitwiseXor_Approach2 import Solution2683_NeighboringBitwiseXor_Approach2


def test_example1():
    assert Solution2683_NeighboringBitwiseXor_Approach2().doesValidArrayExist([1, 1, 0]) == True


def test_example2():
    assert Solution2683_NeighboringBitwiseXor_Approach2().doesValidArrayExist([1, 1]) == True


def test_example3():
    assert Solution2683_NeighboringBitwiseXor_Approach2().doesValidArrayExist([1, 0]) == False
