import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences/python'))

import pytest

from Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3 import Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3


def test_example1():
    assert Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3().minMaxSums([1, 2, 3], 2) == 24


def test_example2():
    assert Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3().minMaxSums([5, 0, 6], 1) == 22


def test_example3():
    assert Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3().minMaxSums([1, 1, 1], 2) == 12
