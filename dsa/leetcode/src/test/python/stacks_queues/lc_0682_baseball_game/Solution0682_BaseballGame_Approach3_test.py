import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0682_baseball_game/python'))

import pytest

from Solution0682_BaseballGame_Approach3 import Solution0682_BaseballGame_Approach3


def test_example1():
    assert Solution0682_BaseballGame_Approach3().calPoints(['5', '2', 'C', 'D', '+']) == 30


def test_example2():
    assert Solution0682_BaseballGame_Approach3().calPoints(['5', '-2', '4', 'C', 'D', '9', '+', '+']) == 27


def test_example3():
    assert Solution0682_BaseballGame_Approach3().calPoints(['1', 'C']) == 0
