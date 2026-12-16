import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0761_special_binary_string/python'))

import pytest

from Solution0761_SpecialBinaryString_Approach3 import Solution0761_SpecialBinaryString_Approach3


def test_example1():
    assert Solution0761_SpecialBinaryString_Approach3().makeLargestSpecial('11011000') == '11100100'


def test_example2():
    assert Solution0761_SpecialBinaryString_Approach3().makeLargestSpecial('10') == '10'
