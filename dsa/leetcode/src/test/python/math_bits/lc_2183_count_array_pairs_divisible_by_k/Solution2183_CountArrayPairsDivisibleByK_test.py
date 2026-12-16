import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2183_count_array_pairs_divisible_by_k/python'))

import pytest

from Solution2183_CountArrayPairsDivisibleByK import Solution2183_CountArrayPairsDivisibleByK


def test_example1():
    assert Solution2183_CountArrayPairsDivisibleByK().countPairs([1, 2, 3, 4, 5], 2) == 7


def test_example2():
    assert Solution2183_CountArrayPairsDivisibleByK().countPairs([1, 2, 3, 4], 5) == 0
