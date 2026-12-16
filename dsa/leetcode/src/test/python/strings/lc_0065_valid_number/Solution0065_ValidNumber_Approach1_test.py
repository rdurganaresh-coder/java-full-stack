import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0065_valid_number/python'))

import pytest

from Solution0065_ValidNumber_Approach1 import Solution0065_ValidNumber_Approach1


def test_example1():
    assert Solution0065_ValidNumber_Approach1().isNumber('0') == True


def test_example2():
    assert Solution0065_ValidNumber_Approach1().isNumber('e') == False


def test_example3():
    assert Solution0065_ValidNumber_Approach1().isNumber('.') == False
