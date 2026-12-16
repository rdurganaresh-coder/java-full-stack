import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3533_concatenated_divisibility/python'))

import pytest

from Solution3533_ConcatenatedDivisibility_Approach1 import Solution3533_ConcatenatedDivisibility_Approach1


def test_example1():
    assert Solution3533_ConcatenatedDivisibility_Approach1().concatenatedDivisibility([3, 12, 45], 5) == [3, 12, 45]


def test_example2():
    assert Solution3533_ConcatenatedDivisibility_Approach1().concatenatedDivisibility([10, 5], 10) == [5, 10]


def test_example3():
    assert Solution3533_ConcatenatedDivisibility_Approach1().concatenatedDivisibility([1, 2, 3], 5) == []
