import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0014_longest_common_prefix/python'))

import pytest

from Solution0014_LongestCommonPrefix_Approach1 import Solution0014_LongestCommonPrefix_Approach1


def test_example1():
    assert Solution0014_LongestCommonPrefix_Approach1().longestCommonPrefix(['flower', 'flow', 'flight']) == 'fl'


def test_example2():
    assert Solution0014_LongestCommonPrefix_Approach1().longestCommonPrefix(['dog', 'racecar', 'car']) == ''
