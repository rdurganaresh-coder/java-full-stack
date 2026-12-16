import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2550_count_collisions_of_monkeys_on_a_polygon/python'))

import pytest

from Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1 import Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1


def test_example1():
    assert Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1().monkeyMove(3) == 6


def test_example2():
    assert Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1().monkeyMove(4) == 14
