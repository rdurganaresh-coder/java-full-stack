import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0385_mini_parser/python'))

import pytest

from Solution0385_MiniParser import Solution0385_MiniParser


def test_example1():
    assert Solution0385_MiniParser().deserialize('324') == 324


def test_example2():
    assert Solution0385_MiniParser().deserialize('[123,[456,[789]]]') == [123, [456, [789]]]
