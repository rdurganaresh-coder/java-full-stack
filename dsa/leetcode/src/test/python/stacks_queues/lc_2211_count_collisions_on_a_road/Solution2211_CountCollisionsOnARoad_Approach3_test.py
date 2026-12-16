import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2211_count_collisions_on_a_road/python'))

import pytest

from Solution2211_CountCollisionsOnARoad_Approach3 import Solution2211_CountCollisionsOnARoad_Approach3


def test_example1():
    assert Solution2211_CountCollisionsOnARoad_Approach3().countCollisions('RLRSLL') == 5


def test_example2():
    assert Solution2211_CountCollisionsOnARoad_Approach3().countCollisions('LLRR') == 0
