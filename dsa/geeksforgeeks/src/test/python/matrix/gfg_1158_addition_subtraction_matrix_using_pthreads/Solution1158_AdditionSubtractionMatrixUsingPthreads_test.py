import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/gfg/matrix/gfg_1158_addition_subtraction_matrix_using_pthreads/python'))

import Solution1158_AdditionSubtractionMatrixUsingPthreads


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
