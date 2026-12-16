import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1306_jump_game_iii/python'))

import pytest

from Solution1306_JumpGameIii_Approach3 import Solution1306_JumpGameIii_Approach3


def test_example1():
    assert Solution1306_JumpGameIii_Approach3().canReach([4, 2, 3, 0, 3, 1, 2], 5) == True


def test_example2():
    assert Solution1306_JumpGameIii_Approach3().canReach([4, 2, 3, 0, 3, 1, 2], 0) == True


def test_example3():
    assert Solution1306_JumpGameIii_Approach3().canReach([3, 0, 2, 1, 2], 2) == False
