import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../main/java/gfg/gfg_0011_sum-of-two-linked-lists/python'))

import Solution0011_SumOfTwoLinkedLists


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
