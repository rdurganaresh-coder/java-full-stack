import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2904_shortest_and_lexicographically_smallest_beautiful_string/python'))

import pytest

from Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3 import Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3


def test_example1():
    assert Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3().shortestBeautifulSubstring('100011001', 3) == '11001'


def test_example2():
    assert Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3().shortestBeautifulSubstring('1011', 2) == '11'


def test_example3():
    assert Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3().shortestBeautifulSubstring('000', 1) == ''
