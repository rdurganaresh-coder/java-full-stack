import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0906_super_palindromes/python'))

import pytest

from Solution0906_SuperPalindromes_Approach3 import Solution0906_SuperPalindromes_Approach3


def test_example1():
    assert Solution0906_SuperPalindromes_Approach3().superpalindromesInRange('4', '1000') == 4


def test_example2():
    assert Solution0906_SuperPalindromes_Approach3().superpalindromesInRange('1', '2') == 1
