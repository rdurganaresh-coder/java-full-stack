import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3517_smallest_palindromic_rearrangement_i/python'))

import pytest

from Solution3517_SmallestPalindromicRearrangementI_Approach3 import Solution3517_SmallestPalindromicRearrangementI_Approach3


def test_example1():
    assert Solution3517_SmallestPalindromicRearrangementI_Approach3().smallestPalindrome('z') == 'z'


def test_example2():
    assert Solution3517_SmallestPalindromicRearrangementI_Approach3().smallestPalindrome('babab') == 'abbba'


def test_example3():
    assert Solution3517_SmallestPalindromicRearrangementI_Approach3().smallestPalindrome('daccad') == 'acddca'
