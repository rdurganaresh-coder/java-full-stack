import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2598_smallest_missing_non_negative_integer_after_operations/python'))

import pytest

from Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1 import Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1


def test_example1():
    assert Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1().findSmallestInteger([1, -10, 7, 13, 6, 8], 5) == 4


def test_example2():
    assert Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1().findSmallestInteger([1, -10, 7, 13, 6, 8], 7) == 2
