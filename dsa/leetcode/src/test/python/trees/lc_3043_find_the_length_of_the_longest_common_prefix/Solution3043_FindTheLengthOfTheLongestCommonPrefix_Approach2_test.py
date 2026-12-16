import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3043_find_the_length_of_the_longest_common_prefix/python'))

import pytest

from Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2 import Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2


def test_example1():
    assert Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2().longestCommonPrefix([1, 10, 100], [1000]) == 3


def test_example2():
    assert Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2().longestCommonPrefix([1, 2, 3], [4, 4, 4]) == 0
