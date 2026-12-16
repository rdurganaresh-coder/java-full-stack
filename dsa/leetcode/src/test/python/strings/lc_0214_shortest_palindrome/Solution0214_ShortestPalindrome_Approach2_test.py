import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0214_shortest_palindrome/python'))

import pytest

from Solution0214_ShortestPalindrome_Approach2 import Solution0214_ShortestPalindrome_Approach2


def test_example1():
    assert Solution0214_ShortestPalindrome_Approach2().shortestPalindrome('aacecaaa') == 'aaacecaaa'


def test_example2():
    assert Solution0214_ShortestPalindrome_Approach2().shortestPalindrome('abcd') == 'dcbabcd'
