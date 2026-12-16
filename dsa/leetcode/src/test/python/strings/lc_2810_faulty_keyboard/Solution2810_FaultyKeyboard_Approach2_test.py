import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2810_faulty_keyboard/python'))

import pytest

from Solution2810_FaultyKeyboard_Approach2 import Solution2810_FaultyKeyboard_Approach2


def test_example1():
    assert Solution2810_FaultyKeyboard_Approach2().finalString('string') == 'rtsng'


def test_example2():
    assert Solution2810_FaultyKeyboard_Approach2().finalString('poiinter') == 'ponter'
