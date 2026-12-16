import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2517_maximum_tastiness_of_candy_basket/python'))

import pytest

from Solution2517_MaximumTastinessOfCandyBasket import Solution2517_MaximumTastinessOfCandyBasket


def test_example1():
    assert Solution2517_MaximumTastinessOfCandyBasket().maximumTastiness([13, 5, 1, 8, 21, 2], 3) == 8


def test_example2():
    assert Solution2517_MaximumTastinessOfCandyBasket().maximumTastiness([1, 3, 1], 2) == 2


def test_example3():
    assert Solution2517_MaximumTastinessOfCandyBasket().maximumTastiness([7, 7, 7, 7], 2) == 0
