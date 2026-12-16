import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2511_maximum_enemy_forts_that_can_be_captured/python'))

import pytest

from Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1 import Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1


def test_example1():
    assert Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1().captureForts([1, 0, 0, -1, 0, 0, 0, 0, 1]) == 4


def test_example2():
    assert Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1().captureForts([0, 0, 1, -1]) == 0
