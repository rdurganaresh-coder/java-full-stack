import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3455_shortest_matching_substring/python'))

import pytest

from Solution3455_ShortestMatchingSubstring_Approach2 import Solution3455_ShortestMatchingSubstring_Approach2


def test_example1():
    assert Solution3455_ShortestMatchingSubstring_Approach2().shortestMatchingSubstring('abaacbaecebce', 'ba*c*ce') == 8


def test_example2():
    assert Solution3455_ShortestMatchingSubstring_Approach2().shortestMatchingSubstring('baccbaadbc', 'cc*baa*adb') == -1


def test_example3():
    assert Solution3455_ShortestMatchingSubstring_Approach2().shortestMatchingSubstring('a', '**') == 0


def test_example4():
    assert Solution3455_ShortestMatchingSubstring_Approach2().shortestMatchingSubstring('madlogic', '*adlogi*') == 6
