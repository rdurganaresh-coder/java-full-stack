import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1436_destination_city/python'))

import pytest

from Solution1436_DestinationCity_Approach1 import Solution1436_DestinationCity_Approach1


def test_example1():
    assert Solution1436_DestinationCity_Approach1().destCity([['London', 'New York'], ['New York', 'Lima'], ['Lima', 'Sao Paulo']]) == 'Sao Paulo'


def test_example2():
    assert Solution1436_DestinationCity_Approach1().destCity([['B', 'C'], ['D', 'B'], ['C', 'A']]) == 'A'


def test_example3():
    assert Solution1436_DestinationCity_Approach1().destCity([['A', 'Z']]) == 'Z'
