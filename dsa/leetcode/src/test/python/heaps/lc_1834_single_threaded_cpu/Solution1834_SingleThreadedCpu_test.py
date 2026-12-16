import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1834_single_threaded_cpu/python'))

import pytest

from Solution1834_SingleThreadedCpu import Solution1834_SingleThreadedCpu


def test_example1():
    assert Solution1834_SingleThreadedCpu().getOrder([[1, 2], [2, 4], [3, 2], [4, 1]]) == [0, 2, 3, 1]


def test_example2():
    assert Solution1834_SingleThreadedCpu().getOrder([[7, 10], [7, 12], [7, 5], [7, 4], [7, 2]]) == [4, 3, 2, 0, 1]
