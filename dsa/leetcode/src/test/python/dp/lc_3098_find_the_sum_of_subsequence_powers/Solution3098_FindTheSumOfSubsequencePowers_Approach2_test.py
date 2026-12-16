import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3098_find_the_sum_of_subsequence_powers/python'))

import pytest

from Solution3098_FindTheSumOfSubsequencePowers_Approach2 import Solution3098_FindTheSumOfSubsequencePowers_Approach2


def test_example1():
    assert Solution3098_FindTheSumOfSubsequencePowers_Approach2().sumOfPowers([1, 2, 3, 4], 3) == 4


def test_example2():
    assert Solution3098_FindTheSumOfSubsequencePowers_Approach2().sumOfPowers([2, 2], 2) == 0


def test_example3():
    assert Solution3098_FindTheSumOfSubsequencePowers_Approach2().sumOfPowers([4, 3, -1], 2) == 10
