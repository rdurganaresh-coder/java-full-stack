import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0376_wiggle_subsequence/python'))

import pytest

from Solution0376_WiggleSubsequence_Approach1 import Solution0376_WiggleSubsequence_Approach1


def test_example1():
    assert Solution0376_WiggleSubsequence_Approach1().wiggleMaxLength([1, 7, 4, 9, 2, 5]) == 6


def test_example2():
    assert Solution0376_WiggleSubsequence_Approach1().wiggleMaxLength([1, 17, 5, 10, 13, 15, 10, 5, 16, 8]) == 7


def test_example3():
    assert Solution0376_WiggleSubsequence_Approach1().wiggleMaxLength([1, 2, 3, 4, 5, 6, 7, 8, 9]) == 2
