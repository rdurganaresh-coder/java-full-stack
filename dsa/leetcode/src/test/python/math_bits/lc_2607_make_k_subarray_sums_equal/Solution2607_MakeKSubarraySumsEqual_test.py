import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2607_make_k_subarray_sums_equal/python'))

import pytest

from Solution2607_MakeKSubarraySumsEqual import Solution2607_MakeKSubarraySumsEqual


def test_example1():
    assert Solution2607_MakeKSubarraySumsEqual().makeSubKSumEqual([1, 4, 1, 3], 2) == 1


def test_example2():
    assert Solution2607_MakeKSubarraySumsEqual().makeSubKSumEqual([2, 5, 5, 7], 3) == 5
