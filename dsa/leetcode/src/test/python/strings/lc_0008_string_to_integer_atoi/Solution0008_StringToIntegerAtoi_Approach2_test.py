import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0008_string_to_integer_atoi/python'))

import pytest

from Solution0008_StringToIntegerAtoi_Approach2 import Solution0008_StringToIntegerAtoi_Approach2


def test_example1():
    assert Solution0008_StringToIntegerAtoi_Approach2().myAtoi('42') == 42


def test_example2():
    assert Solution0008_StringToIntegerAtoi_Approach2().myAtoi(' -042') == -42


def test_example3():
    assert Solution0008_StringToIntegerAtoi_Approach2().myAtoi('1337c0d3') == 1337


def test_example4():
    assert Solution0008_StringToIntegerAtoi_Approach2().myAtoi('0-1') == 0


def test_example5():
    assert Solution0008_StringToIntegerAtoi_Approach2().myAtoi('words and 987') == 0
