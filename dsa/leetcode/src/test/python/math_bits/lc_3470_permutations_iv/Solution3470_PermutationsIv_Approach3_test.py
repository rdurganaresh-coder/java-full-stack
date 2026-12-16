import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3470_permutations_iv/python'))

import pytest

from Solution3470_PermutationsIv_Approach3 import Solution3470_PermutationsIv_Approach3


def test_example1():
    assert Solution3470_PermutationsIv_Approach3().permute(4, 6) == [3, 4, 1, 2]


def test_example2():
    assert Solution3470_PermutationsIv_Approach3().permute(3, 2) == [3, 2, 1]


def test_example3():
    assert Solution3470_PermutationsIv_Approach3().permute(2, 3) == []
