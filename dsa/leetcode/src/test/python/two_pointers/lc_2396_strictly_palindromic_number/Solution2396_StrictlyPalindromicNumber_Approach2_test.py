import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2396_strictly_palindromic_number/python'))

import pytest

from Solution2396_StrictlyPalindromicNumber_Approach2 import Solution2396_StrictlyPalindromicNumber_Approach2


def test_example1():
    assert Solution2396_StrictlyPalindromicNumber_Approach2().isStrictlyPalindromic(9) == False


def test_example2():
    assert Solution2396_StrictlyPalindromicNumber_Approach2().isStrictlyPalindromic(4) == False
