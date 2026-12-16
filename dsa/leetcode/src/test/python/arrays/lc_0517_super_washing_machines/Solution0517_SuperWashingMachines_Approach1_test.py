import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0517_super_washing_machines/python'))

import pytest

from Solution0517_SuperWashingMachines_Approach1 import Solution0517_SuperWashingMachines_Approach1


def test_example1():
    assert Solution0517_SuperWashingMachines_Approach1().findMinMoves([1, 0, 5]) == 3


def test_example2():
    assert Solution0517_SuperWashingMachines_Approach1().findMinMoves([0, 3, 0]) == 2


def test_example3():
    assert Solution0517_SuperWashingMachines_Approach1().findMinMoves([0, 2, 0]) == -1
