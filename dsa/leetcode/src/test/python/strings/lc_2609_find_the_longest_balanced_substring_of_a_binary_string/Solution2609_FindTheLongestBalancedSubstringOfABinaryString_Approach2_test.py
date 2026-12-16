import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2609_find_the_longest_balanced_substring_of_a_binary_string/python'))

import pytest

from Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2 import Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2


def test_example1():
    assert Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2().findTheLongestBalancedSubstring('01000111') == 6


def test_example2():
    assert Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2().findTheLongestBalancedSubstring('00111') == 4


def test_example3():
    assert Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2().findTheLongestBalancedSubstring('111') == 0
