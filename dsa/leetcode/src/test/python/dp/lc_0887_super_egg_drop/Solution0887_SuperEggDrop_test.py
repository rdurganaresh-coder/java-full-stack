import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0887_super_egg_drop/python'))

import pytest

from Solution0887_SuperEggDrop import Solution0887_SuperEggDrop


def test_example1():
    assert Solution0887_SuperEggDrop().superEggDrop(1, 2) == 2


def test_example2():
    assert Solution0887_SuperEggDrop().superEggDrop(2, 6) == 3


def test_example3():
    assert Solution0887_SuperEggDrop().superEggDrop(3, 14) == 4
