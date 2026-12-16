import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1311_get_watched_videos_by_your_friends/python'))

import pytest

from Solution1311_GetWatchedVideosByYourFriends_Approach2 import Solution1311_GetWatchedVideosByYourFriends_Approach2


def test_example1():
    assert Solution1311_GetWatchedVideosByYourFriends_Approach2().watchedVideosByFriends([['A', 'B'], ['C'], ['B', 'C'], ['D']], [[1, 2], [0, 3], [0, 3], [1, 2]], 0, 1) == ['B', 'C']


def test_example2():
    assert Solution1311_GetWatchedVideosByYourFriends_Approach2().watchedVideosByFriends([['A', 'B'], ['C'], ['B', 'C'], ['D']], [[1, 2], [0, 3], [0, 3], [1, 2]], 0, 2) == ['D']
