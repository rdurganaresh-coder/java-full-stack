import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0693_binary_number_with_alternating_bits/python'))

import pytest

from Solution0693_BinaryNumberWithAlternatingBits_Approach3 import Solution0693_BinaryNumberWithAlternatingBits_Approach3


def test_example1():
    assert Solution0693_BinaryNumberWithAlternatingBits_Approach3().hasAlternatingBits(5) == True


def test_example2():
    assert Solution0693_BinaryNumberWithAlternatingBits_Approach3().hasAlternatingBits(7) == False


def test_example3():
    assert Solution0693_BinaryNumberWithAlternatingBits_Approach3().hasAlternatingBits(11) == False
