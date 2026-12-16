import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1980_find_unique_binary_string/python'))

import pytest

from Solution1980_FindUniqueBinaryString_Approach3 import Solution1980_FindUniqueBinaryString_Approach3


def test_example1():
    assert Solution1980_FindUniqueBinaryString_Approach3().findDifferentBinaryString(['01', '10']) == '11'


def test_example2():
    assert Solution1980_FindUniqueBinaryString_Approach3().findDifferentBinaryString(['00', '01']) == '11'


def test_example3():
    assert Solution1980_FindUniqueBinaryString_Approach3().findDifferentBinaryString(['111', '011', '001']) == '101'
