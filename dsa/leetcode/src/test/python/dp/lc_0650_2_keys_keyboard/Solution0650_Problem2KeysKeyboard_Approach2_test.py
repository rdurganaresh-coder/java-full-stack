import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0650_2_keys_keyboard/python'))

import pytest

from Solution0650_Problem2KeysKeyboard_Approach2 import Solution0650_Problem2KeysKeyboard_Approach2


def test_example1():
    assert Solution0650_Problem2KeysKeyboard_Approach2().minSteps(3) == 3


def test_example2():
    assert Solution0650_Problem2KeysKeyboard_Approach2().minSteps(1) == 0
