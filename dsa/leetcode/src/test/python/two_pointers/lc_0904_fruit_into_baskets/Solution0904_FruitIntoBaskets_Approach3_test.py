import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0904_fruit_into_baskets/python'))

import pytest

from Solution0904_FruitIntoBaskets_Approach3 import Solution0904_FruitIntoBaskets_Approach3


def test_example1():
    assert Solution0904_FruitIntoBaskets_Approach3().totalFruit([1, 2, 1]) == 3


def test_example2():
    assert Solution0904_FruitIntoBaskets_Approach3().totalFruit([0, 1, 2, 2]) == 3


def test_example3():
    assert Solution0904_FruitIntoBaskets_Approach3().totalFruit([1, 2, 3, 2, 2]) == 4
