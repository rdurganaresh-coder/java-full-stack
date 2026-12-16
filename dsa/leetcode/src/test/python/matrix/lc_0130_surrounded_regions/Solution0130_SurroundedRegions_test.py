import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0130_surrounded_regions/python'))

import pytest

from Solution0130_SurroundedRegions import Solution0130_SurroundedRegions


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
