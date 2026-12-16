import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0415_add_strings/python'))

import pytest

from Solution0415_AddStrings_Approach2 import Solution0415_AddStrings_Approach2


def test_example1():
    assert Solution0415_AddStrings_Approach2().addStrings('11', '123') == '134'


def test_example2():
    assert Solution0415_AddStrings_Approach2().addStrings('456', '77') == '533'


def test_example3():
    assert Solution0415_AddStrings_Approach2().addStrings('0', '0') == '0'
