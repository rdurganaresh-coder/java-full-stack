import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0065_valid_number/python'))

import pytest

from Solution0065_ValidNumber_Approach2 import Solution0065_ValidNumber_Approach2


def test_example1():
    assert Solution0065_ValidNumber_Approach2().isNumber('0') == True


def test_example2():
    assert Solution0065_ValidNumber_Approach2().isNumber('e') == False


def test_example3():
    assert Solution0065_ValidNumber_Approach2().isNumber('.') == False
