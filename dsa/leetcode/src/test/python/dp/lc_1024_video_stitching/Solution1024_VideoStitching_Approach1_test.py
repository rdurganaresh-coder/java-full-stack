import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1024_video_stitching/python'))

import pytest

from Solution1024_VideoStitching_Approach1 import Solution1024_VideoStitching_Approach1


def test_example1():
    assert Solution1024_VideoStitching_Approach1().videoStitching([[0, 2], [4, 6], [8, 10], [1, 9], [1, 5], [5, 9]], 10) == 3


def test_example2():
    assert Solution1024_VideoStitching_Approach1().videoStitching([[0, 1], [1, 2]], 5) == -1


def test_example3():
    assert Solution1024_VideoStitching_Approach1().videoStitching([[0, 1], [6, 8], [0, 2], [5, 6], [0, 4], [0, 3], [6, 7], [1, 3], [4, 7], [1, 4], [2, 5], [2, 6], [3, 4], [4, 5], [5, 7], [6, 9]], 9) == 3
