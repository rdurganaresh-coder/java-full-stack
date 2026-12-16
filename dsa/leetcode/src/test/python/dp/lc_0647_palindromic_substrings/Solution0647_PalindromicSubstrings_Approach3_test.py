import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0647_palindromic_substrings/python'))

import pytest

from Solution0647_PalindromicSubstrings_Approach3 import Solution0647_PalindromicSubstrings_Approach3


def test_example1():
    assert Solution0647_PalindromicSubstrings_Approach3().countSubstrings('abc') == 3


def test_example2():
    assert Solution0647_PalindromicSubstrings_Approach3().countSubstrings('aaa') == 6
