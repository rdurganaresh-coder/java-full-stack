import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1705_maximum_number_of_eaten_apples/python'))

import pytest

from Solution1705_MaximumNumberOfEatenApples_Approach2 import Solution1705_MaximumNumberOfEatenApples_Approach2


def test_example1():
    assert Solution1705_MaximumNumberOfEatenApples_Approach2().eatenApples([1, 2, 3, 5, 2], [3, 2, 1, 4, 2]) == 7


def test_example2():
    assert Solution1705_MaximumNumberOfEatenApples_Approach2().eatenApples([3, 0, 0, 0, 0, 2], [3, 0, 0, 0, 0, 2]) == 5
