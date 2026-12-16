import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3138_minimum_length_of_anagram_concatenation/python'))

import pytest

from Solution3138_MinimumLengthOfAnagramConcatenation_Approach2 import Solution3138_MinimumLengthOfAnagramConcatenation_Approach2


def test_example1():
    assert Solution3138_MinimumLengthOfAnagramConcatenation_Approach2().minAnagramLength('abba') == 2


def test_example2():
    assert Solution3138_MinimumLengthOfAnagramConcatenation_Approach2().minAnagramLength('cdef') == 4


def test_example3():
    assert Solution3138_MinimumLengthOfAnagramConcatenation_Approach2().minAnagramLength('abcbcacabbaccba') == 3
