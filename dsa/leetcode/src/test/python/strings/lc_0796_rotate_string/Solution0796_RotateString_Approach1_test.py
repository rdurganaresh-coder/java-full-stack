import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0796_rotate_string/python'))

import pytest

from Solution0796_RotateString_Approach1 import Solution0796_RotateString_Approach1


def test_example1():
    assert Solution0796_RotateString_Approach1().rotateString('abcde', 'cdeab') == True


def test_example2():
    assert Solution0796_RotateString_Approach1().rotateString('abcde', 'abced') == False
