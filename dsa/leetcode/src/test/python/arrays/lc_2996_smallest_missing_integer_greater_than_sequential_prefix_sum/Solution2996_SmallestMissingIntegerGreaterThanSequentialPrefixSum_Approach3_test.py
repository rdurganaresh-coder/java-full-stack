import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum/python'))

import pytest

from Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3 import Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3


def test_example1():
    assert Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3().missingInteger([1, 2, 3, 2, 5]) == 6


def test_example2():
    assert Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3().missingInteger([3, 4, 5, 1, 12, 14, 13]) == 15
