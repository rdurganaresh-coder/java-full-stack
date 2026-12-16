import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2456_most_popular_video_creator/python'))

import pytest

from Solution2456_MostPopularVideoCreator_Approach3 import Solution2456_MostPopularVideoCreator_Approach3


def test_example1():
    assert sorted(map(repr, Solution2456_MostPopularVideoCreator_Approach3().mostPopularCreator(['alice', 'bob', 'alice', 'chris'], ['one', 'two', 'three', 'four'], [5, 10, 5, 4]))) == sorted(map(repr, [['alice', 'one'], ['bob', 'two']]))


def test_example2():
    assert sorted(map(repr, Solution2456_MostPopularVideoCreator_Approach3().mostPopularCreator(['alice', 'alice', 'alice'], ['a', 'b', 'c'], [1, 2, 2]))) == sorted(map(repr, [['alice', 'b']]))
