import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0594_longest_harmonious_subsequence/python'))

import pytest

from Solution0594_LongestHarmoniousSubsequence_Approach1 import Solution0594_LongestHarmoniousSubsequence_Approach1


def test_example1():
    assert Solution0594_LongestHarmoniousSubsequence_Approach1().findLHS([1, 3, 2, 2, 5, 2, 3, 7]) == 5


def test_example2():
    assert Solution0594_LongestHarmoniousSubsequence_Approach1().findLHS([1, 2, 3, 4]) == 2


def test_example3():
    assert Solution0594_LongestHarmoniousSubsequence_Approach1().findLHS([1, 1, 1, 1]) == 0
