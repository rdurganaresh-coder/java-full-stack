import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0495_teemo_attacking/python'))

import pytest

from Solution0495_TeemoAttacking_Approach2 import Solution0495_TeemoAttacking_Approach2


def test_example1():
    assert Solution0495_TeemoAttacking_Approach2().findPoisonedDuration([1, 4], 2) == 4


def test_example2():
    assert Solution0495_TeemoAttacking_Approach2().findPoisonedDuration([1, 2], 2) == 3
