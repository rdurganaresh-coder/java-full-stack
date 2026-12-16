import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3471_find_the_largest_almost_missing_integer/python'))

import pytest

from Solution3471_FindTheLargestAlmostMissingInteger_Approach3 import Solution3471_FindTheLargestAlmostMissingInteger_Approach3


def test_example1():
    assert Solution3471_FindTheLargestAlmostMissingInteger_Approach3().largestInteger([3, 9, 2, 1, 7], 3) == 7


def test_example2():
    assert Solution3471_FindTheLargestAlmostMissingInteger_Approach3().largestInteger([3, 9, 7, 2, 1, 7], 4) == 3


def test_example3():
    assert Solution3471_FindTheLargestAlmostMissingInteger_Approach3().largestInteger([0, 0], 1) == -1
