import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2730_find_the_longest_semi_repetitive_substring/python'))

import pytest

from Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2 import Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2


def test_example1():
    assert Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2().longestSemiRepetitiveSubstring('52233') == 4


def test_example2():
    assert Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2().longestSemiRepetitiveSubstring('5494') == 4


def test_example3():
    assert Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach2().longestSemiRepetitiveSubstring('1111111') == 2
