import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2859_sum_of_values_at_indices_with_k_set_bits/python'))

import pytest

from Solution2859_SumOfValuesAtIndicesWithKSetBits import Solution2859_SumOfValuesAtIndicesWithKSetBits


def test_example1():
    assert Solution2859_SumOfValuesAtIndicesWithKSetBits().sumIndicesWithKSetBits([5, 10, 1, 5, 2], 1) == 13


def test_example2():
    assert Solution2859_SumOfValuesAtIndicesWithKSetBits().sumIndicesWithKSetBits([4, 3, 2, 1], 2) == 1
