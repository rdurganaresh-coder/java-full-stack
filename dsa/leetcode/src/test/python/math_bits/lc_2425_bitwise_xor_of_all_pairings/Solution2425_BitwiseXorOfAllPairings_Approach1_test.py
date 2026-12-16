import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2425_bitwise_xor_of_all_pairings/python'))

import pytest

from Solution2425_BitwiseXorOfAllPairings_Approach1 import Solution2425_BitwiseXorOfAllPairings_Approach1


def test_example1():
    assert Solution2425_BitwiseXorOfAllPairings_Approach1().xorAllNums([2, 1, 3], [10, 2, 5, 0]) == 13


def test_example2():
    assert Solution2425_BitwiseXorOfAllPairings_Approach1().xorAllNums([1, 2], [3, 4]) == 0
