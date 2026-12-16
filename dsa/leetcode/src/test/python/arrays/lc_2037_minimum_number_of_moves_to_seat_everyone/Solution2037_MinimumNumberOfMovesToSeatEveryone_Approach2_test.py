import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2037_minimum_number_of_moves_to_seat_everyone/python'))

import pytest

from Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2 import Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2


def test_example1():
    assert Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2().minMovesToSeat([3, 1, 5], [2, 7, 4]) == 4


def test_example2():
    assert Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2().minMovesToSeat([4, 1, 5, 9], [1, 3, 2, 6]) == 7


def test_example3():
    assert Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2().minMovesToSeat([2, 2, 6, 6], [1, 3, 2, 6]) == 4
