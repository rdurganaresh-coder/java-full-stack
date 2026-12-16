import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0393_utf_8_validation/python'))

import pytest

from Solution0393_Utf8Validation_Approach1 import Solution0393_Utf8Validation_Approach1


def test_example1():
    assert Solution0393_Utf8Validation_Approach1().validUtf8([197, 130, 1]) == True


def test_example2():
    assert Solution0393_Utf8Validation_Approach1().validUtf8([235, 140, 4]) == False
