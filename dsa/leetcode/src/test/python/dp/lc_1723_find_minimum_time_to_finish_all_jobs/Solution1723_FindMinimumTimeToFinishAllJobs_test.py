import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1723_find_minimum_time_to_finish_all_jobs/python'))

import pytest

from Solution1723_FindMinimumTimeToFinishAllJobs import Solution1723_FindMinimumTimeToFinishAllJobs


def test_example1():
    assert Solution1723_FindMinimumTimeToFinishAllJobs().minimumTimeRequired([3, 2, 3], 3) == 3


def test_example2():
    assert Solution1723_FindMinimumTimeToFinishAllJobs().minimumTimeRequired([1, 2, 4, 7, 8], 2) == 11
