import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1829_maximum_xor_for_each_query/python'))

import pytest

from Solution1829_MaximumXorForEachQuery_Approach2 import Solution1829_MaximumXorForEachQuery_Approach2


def test_example1():
    assert Solution1829_MaximumXorForEachQuery_Approach2().getMaximumXor([0, 1, 1, 3], 2) == [0, 3, 2, 3]


def test_example2():
    assert Solution1829_MaximumXorForEachQuery_Approach2().getMaximumXor([2, 3, 4, 7], 3) == [5, 2, 6, 5]


def test_example3():
    assert Solution1829_MaximumXorForEachQuery_Approach2().getMaximumXor([0, 1, 2, 2, 5, 7], 3) == [4, 3, 6, 4, 6, 7]
