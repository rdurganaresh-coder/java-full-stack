import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3273_minimum_amount_of_damage_dealt_to_bob/python'))

import pytest

from Solution3273_MinimumAmountOfDamageDealtToBob import Solution3273_MinimumAmountOfDamageDealtToBob


def test_example1():
    assert Solution3273_MinimumAmountOfDamageDealtToBob().minDamage(4, [1, 2, 3, 4], [4, 5, 6, 8]) == 39


def test_example2():
    assert Solution3273_MinimumAmountOfDamageDealtToBob().minDamage(1, [1, 1, 1, 1], [1, 2, 3, 4]) == 20


def test_example3():
    assert Solution3273_MinimumAmountOfDamageDealtToBob().minDamage(8, [40], [59]) == 320
