import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2317_maximum_xor_after_operations/python'))

import pytest

from Solution2317_MaximumXorAfterOperations_Approach1 import Solution2317_MaximumXorAfterOperations_Approach1


def test_example1():
    assert Solution2317_MaximumXorAfterOperations_Approach1().maximumXOR([3, 2, 4, 6]) == 7


def test_example2():
    assert Solution2317_MaximumXorAfterOperations_Approach1().maximumXOR([1, 2, 3, 9, 2]) == 11
