import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_0707_design_linked_list/python'))

import pytest

from Solution0707_DesignLinkedList import Solution0707_DesignLinkedList


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
