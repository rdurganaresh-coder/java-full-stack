import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1911_maximum_alternating_subsequence_sum/python'))

import pytest

from Solution1911_MaximumAlternatingSubsequenceSum import Solution1911_MaximumAlternatingSubsequenceSum


def test_example1():
    assert Solution1911_MaximumAlternatingSubsequenceSum().maxAlternatingSum([4, 2, 5, 3]) == 7


def test_example2():
    assert Solution1911_MaximumAlternatingSubsequenceSum().maxAlternatingSum([5, 6, 7, 8]) == 8


def test_example3():
    assert Solution1911_MaximumAlternatingSubsequenceSum().maxAlternatingSum([6, 2, 1, 2, 4, 5]) == 10
