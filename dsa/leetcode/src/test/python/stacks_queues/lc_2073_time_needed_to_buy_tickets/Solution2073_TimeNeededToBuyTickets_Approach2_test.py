import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2073_time_needed_to_buy_tickets/python'))

import pytest

from Solution2073_TimeNeededToBuyTickets_Approach2 import Solution2073_TimeNeededToBuyTickets_Approach2


def test_example1():
    assert Solution2073_TimeNeededToBuyTickets_Approach2().timeRequiredToBuy([2, 3, 2], 2) == 6


def test_example2():
    assert Solution2073_TimeNeededToBuyTickets_Approach2().timeRequiredToBuy([5, 1, 1, 1], 0) == 8
