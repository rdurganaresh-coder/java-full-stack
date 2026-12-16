import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2468_split_message_based_on_limit/python'))

import pytest

from Solution2468_SplitMessageBasedOnLimit_Approach2 import Solution2468_SplitMessageBasedOnLimit_Approach2


def test_example1():
    assert Solution2468_SplitMessageBasedOnLimit_Approach2().splitMessage('this is really a very awesome message', 9) == ['thi<1/14>', 's i<2/14>', 's r<3/14>', 'eal<4/14>', 'ly <5/14>', 'a v<6/14>', 'ery<7/14>', ' aw<8/14>', 'eso<9/14>', 'me<10/14>', ' m<11/14>', 'es<12/14>', 'sa<13/14>', 'ge<14/14>']


def test_example2():
    assert Solution2468_SplitMessageBasedOnLimit_Approach2().splitMessage('short message', 15) == ['short mess<1/2>', 'age<2/2>']
