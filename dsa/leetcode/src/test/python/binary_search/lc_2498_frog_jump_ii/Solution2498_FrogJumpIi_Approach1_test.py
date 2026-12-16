import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2498_frog_jump_ii/python'))

import pytest

from Solution2498_FrogJumpIi_Approach1 import Solution2498_FrogJumpIi_Approach1


def test_example1():
    assert Solution2498_FrogJumpIi_Approach1().maxJump([0, 2, 5, 6, 7]) == 5


def test_example2():
    assert Solution2498_FrogJumpIi_Approach1().maxJump([0, 3, 9]) == 9
