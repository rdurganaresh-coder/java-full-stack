import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1234_replace_the_substring_for_balanced_string/python'))

import pytest

from Solution1234_ReplaceTheSubstringForBalancedString_Approach1 import Solution1234_ReplaceTheSubstringForBalancedString_Approach1


def test_example1():
    assert Solution1234_ReplaceTheSubstringForBalancedString_Approach1().balancedString('QWER') == 0


def test_example2():
    assert Solution1234_ReplaceTheSubstringForBalancedString_Approach1().balancedString('QQWE') == 1


def test_example3():
    assert Solution1234_ReplaceTheSubstringForBalancedString_Approach1().balancedString('QQQW') == 2
