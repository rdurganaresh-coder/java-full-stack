import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1754_largest_merge_of_two_strings/python'))

import pytest

from Solution1754_LargestMergeOfTwoStrings_Approach2 import Solution1754_LargestMergeOfTwoStrings_Approach2


def test_example1():
    assert Solution1754_LargestMergeOfTwoStrings_Approach2().largestMerge('cabaa', 'bcaaa') == 'cbcabaaaaa'


def test_example2():
    assert Solution1754_LargestMergeOfTwoStrings_Approach2().largestMerge('abcabc', 'abdcaba') == 'abdcabcabcaba'
