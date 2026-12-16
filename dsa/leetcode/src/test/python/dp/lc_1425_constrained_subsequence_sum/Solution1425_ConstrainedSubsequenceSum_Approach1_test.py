import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1425_constrained_subsequence_sum/python'))

import pytest

from Solution1425_ConstrainedSubsequenceSum_Approach1 import Solution1425_ConstrainedSubsequenceSum_Approach1


def test_example1():
    assert Solution1425_ConstrainedSubsequenceSum_Approach1().constrainedSubsetSum([10, 2, -10, 5, 20], 2) == 37


def test_example2():
    assert Solution1425_ConstrainedSubsequenceSum_Approach1().constrainedSubsetSum([-1, -2, -3], 1) == -1


def test_example3():
    assert Solution1425_ConstrainedSubsequenceSum_Approach1().constrainedSubsetSum([10, -2, -10, -5, 20], 2) == 23
