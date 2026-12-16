import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3136_valid_word/python'))

import pytest

from Solution3136_ValidWord_Approach3 import Solution3136_ValidWord_Approach3


def test_example1():
    assert Solution3136_ValidWord_Approach3().isValid('234Adas') == True


def test_example2():
    assert Solution3136_ValidWord_Approach3().isValid('b3') == False


def test_example3():
    assert Solution3136_ValidWord_Approach3().isValid('a3$e') == False
