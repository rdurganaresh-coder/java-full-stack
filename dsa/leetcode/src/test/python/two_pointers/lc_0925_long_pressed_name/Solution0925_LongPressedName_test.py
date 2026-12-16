import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0925_long_pressed_name/python'))

import pytest

from Solution0925_LongPressedName import Solution0925_LongPressedName


def test_example1():
    assert Solution0925_LongPressedName().isLongPressedName('alex', 'aaleex') == True


def test_example2():
    assert Solution0925_LongPressedName().isLongPressedName('saeed', 'ssaaedd') == False
