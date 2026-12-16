import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1405_longest_happy_string/python'))

import pytest

from Solution1405_LongestHappyString_Approach2 import Solution1405_LongestHappyString_Approach2


def test_example1():
    assert Solution1405_LongestHappyString_Approach2().longestDiverseString(1, 1, 7) == 'ccaccbcc'


def test_example2():
    assert Solution1405_LongestHappyString_Approach2().longestDiverseString(7, 1, 0) == 'aabaa'
