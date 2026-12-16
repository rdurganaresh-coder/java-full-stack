import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2656_maximum_sum_with_exactly_k_elements/python'))

import pytest

from Solution2656_MaximumSumWithExactlyKElements import Solution2656_MaximumSumWithExactlyKElements


def test_example1():
    assert Solution2656_MaximumSumWithExactlyKElements().maximizeSum([1, 2, 3, 4, 5], 3) == 18


def test_example2():
    assert Solution2656_MaximumSumWithExactlyKElements().maximizeSum([5, 5, 5], 2) == 11
