import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2370_longest_ideal_subsequence/python'))

import pytest

from Solution2370_LongestIdealSubsequence_Approach1 import Solution2370_LongestIdealSubsequence_Approach1


def test_example1():
    assert Solution2370_LongestIdealSubsequence_Approach1().longestIdealString('acfgbd', 2) == 4


def test_example2():
    assert Solution2370_LongestIdealSubsequence_Approach1().longestIdealString('abcd', 3) == 4
