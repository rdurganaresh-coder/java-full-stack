import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../main/java/gfg/gfg_0012_add-two-numbers-represented-by-two-arrays/python'))

import Solution0012_AddTwoNumbersRepresentedByTwoArrays_Approach1


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
