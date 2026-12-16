import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0881_boats_to_save_people/python'))

import pytest

from Solution0881_BoatsToSavePeople import Solution0881_BoatsToSavePeople


def test_example1():
    assert Solution0881_BoatsToSavePeople().numRescueBoats([1, 2], 3) == 1


def test_example2():
    assert Solution0881_BoatsToSavePeople().numRescueBoats([3, 2, 2, 1], 3) == 3


def test_example3():
    assert Solution0881_BoatsToSavePeople().numRescueBoats([3, 5, 3, 4], 5) == 4
