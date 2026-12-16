import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0735_asteroid_collision/python'))

import pytest

from Solution0735_AsteroidCollision_Approach1 import Solution0735_AsteroidCollision_Approach1


def test_example1():
    assert Solution0735_AsteroidCollision_Approach1().asteroidCollision([5, 10, -5]) == [5, 10]


def test_example2():
    assert Solution0735_AsteroidCollision_Approach1().asteroidCollision([8, -8]) == []


def test_example3():
    assert Solution0735_AsteroidCollision_Approach1().asteroidCollision([10, 2, -5]) == [10]


def test_example4():
    assert Solution0735_AsteroidCollision_Approach1().asteroidCollision([3, 5, -6, 2, -1, 4]) == [-6, 2, 4]
