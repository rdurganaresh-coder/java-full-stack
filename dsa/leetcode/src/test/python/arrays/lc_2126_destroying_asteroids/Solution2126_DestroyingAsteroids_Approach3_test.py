import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2126_destroying_asteroids/python'))

import pytest

from Solution2126_DestroyingAsteroids_Approach3 import Solution2126_DestroyingAsteroids_Approach3


def test_example1():
    assert Solution2126_DestroyingAsteroids_Approach3().asteroidsDestroyed(10, [3, 9, 19, 5, 21]) == True


def test_example2():
    assert Solution2126_DestroyingAsteroids_Approach3().asteroidsDestroyed(5, [4, 9, 23, 4]) == False
