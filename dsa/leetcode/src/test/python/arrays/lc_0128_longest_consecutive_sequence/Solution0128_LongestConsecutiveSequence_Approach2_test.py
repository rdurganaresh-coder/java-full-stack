import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0128_longest_consecutive_sequence/python'))

import pytest

from Solution0128_LongestConsecutiveSequence_Approach2 import Solution0128_LongestConsecutiveSequence_Approach2


def test_example1():
    assert Solution0128_LongestConsecutiveSequence_Approach2().longestConsecutive([100, 4, 200, 1, 3, 2]) == 4


def test_example2():
    assert Solution0128_LongestConsecutiveSequence_Approach2().longestConsecutive([0, 3, 7, 2, 5, 8, 4, 6, 0, 1]) == 9


def test_example3():
    assert Solution0128_LongestConsecutiveSequence_Approach2().longestConsecutive([1, 0, 1, 2]) == 3
