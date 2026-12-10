import com.example.exception.NoSquareException;
import com.example.model.Matrix;
import com.example.service.MatrixMathematics;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class MatrixSteps {

    double det;
    Matrix mat;
    Matrix transposeMatrix;
    Matrix cofactorMatrix;
    Matrix inverseMatrix;

    private static double[][] toArray(DataTable table, int nrows, int ncols) {
        double[][] data = new double[nrows][ncols];
        List<Map<String, Double>> rows = table.asMaps(String.class, Double.class);
        int i = 0;
        for (Map<String, Double> columns : rows) {
            for (int j = 0; j < ncols; j++) {
                data[i][j] = columns.get("col" + (j + 1));
            }
            i++;
        }
        return data;
    }

    @Given("I have A Matrix")
    public void iHaveAMatrix() {
        mat = new Matrix();
    }

    // Determinant (Dev 1)
    @When("I compute determinant of")
    public void iComputeDeterminantOf(DataTable table) throws NoSquareException {
        mat.setData(toArray(table, 3, 3));
        det = MatrixMathematics.determinant(mat);
    }

    @Then("The result of determinant is {double}")
    public void iFindAsDeterminantResult(double arg0) {
        Assert.assertEquals(arg0, det, 0);
    }

    // Transpose (Dev 1)
    @When("I compute transpose of")
    public void iComputeTransposeOf(DataTable table) {
        mat.setData(toArray(table, 3, 2));
        transposeMatrix = MatrixMathematics.transpose(mat);
    }

    @Then("The result of transpose is")
    public void iFindAsTransposeResult(DataTable table) {
        Matrix result = new Matrix();
        result.setData(toArray(table, 2, 3));
        assertEquals(result, transposeMatrix);
    }

    // Cofactor (Dev 2)
    @When("I compute cofactor of")
    public void iComputeCofactorOf(DataTable table) throws NoSquareException {
        mat.setData(toArray(table, 2, 2));
        cofactorMatrix = MatrixMathematics.cofactor(mat);
    }

    @Then("The result of cofactor is")
    public void iFindAsCofactoreResult(DataTable table) {
        Matrix result = new Matrix();
        result.setData(toArray(table, 2, 2));
        assertEquals(result, cofactorMatrix);
    }

    // Inverse (Dev 2)
    @When("I compute inverse of")
    public void iComputeInverseOf(DataTable table) throws NoSquareException {
        mat.setData(toArray(table, 2, 2));
        inverseMatrix = MatrixMathematics.inverse(mat);
    }

    @Then("The result of inverse is")
    public void iFindAsInverseResult(DataTable table) {
        Matrix result = new Matrix();
        result.setData(toArray(table, 2, 2));
        assertEquals(result, inverseMatrix);
    }
}
