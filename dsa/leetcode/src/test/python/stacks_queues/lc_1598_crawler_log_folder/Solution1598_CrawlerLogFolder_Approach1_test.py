import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1598_crawler_log_folder/python'))

import pytest

from Solution1598_CrawlerLogFolder_Approach1 import Solution1598_CrawlerLogFolder_Approach1


def test_example1():
    assert Solution1598_CrawlerLogFolder_Approach1().minOperations(['d1/', 'd2/', '../', 'd21/', './']) == 2


def test_example2():
    assert Solution1598_CrawlerLogFolder_Approach1().minOperations(['d1/', 'd2/', './', 'd3/', '../', 'd31/']) == 3


def test_example3():
    assert Solution1598_CrawlerLogFolder_Approach1().minOperations(['d1/', '../', '../', '../']) == 0
