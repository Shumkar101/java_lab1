
public class ComplexMatrix {
    private final int rows;
    private final int cols;
    private final Complex[][] data;

    public ComplexMatrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Размеры матрицы должны быть больше нуля!");
        }
        this.rows = rows;
        this.cols = cols;
        this.data = new Complex[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.data[i][j] = new Complex();
            }
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public Complex get(int row, int col) {
        return data[row][col];
    }

    public void set(int row, int col, Complex value) {
        if (value == null) {
            throw new IllegalArgumentException("Элемент не может быть null!");
        }
        data[row][col] = value;
    }

    public ComplexMatrix add(ComplexMatrix other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Нельзя сложить матрицы разных размеров!");
        }

        ComplexMatrix result = new ComplexMatrix(this.rows, this.cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Complex sum = this.data[i][j].add(other.data[i][j]);
                result.set(i, j, sum);
            }
        }
        return result;
    }


    public ComplexMatrix transponce(){
        ComplexMatrix newMatrix = new ComplexMatrix(this.cols, this.rows);
        for (int i=0; i<this.cols; i++){
            for (int j=0; j<this.rows; j++){
                newMatrix.data[i][j] = this.data[j][i];  

            }
        }
        return newMatrix;
    }

    public ComplexMatrix multiply(ComplexMatrix other){
        if (this.cols != other.rows){
            throw new IllegalArgumentException("Нельзя перемножить!");
        }
        ComplexMatrix newMatix = new ComplexMatrix(this.rows, other.cols);
        
        for (int i = 0; i < this.rows; i++){
            for (int j = 0; j < other.cols; j++){
                Complex value = new Complex();
                for (int k = 0; k < this.cols; k++){
                    Complex sum = this.data[i][k].multiply(other.data[k][j]);
                    value = value.add(sum);
                }
                newMatix.data[i][j] = value;
            }
           
        }
        return newMatix;

    }

    private ComplexMatrix getMinor(int skipRow, int skipCol) {
        ComplexMatrix minor = new ComplexMatrix(this.rows - 1, this.cols - 1);
        int r = 0;
        for (int i = 0; i < this.rows; i++) {
            if (i == skipRow) {
                continue;
            }

            int c = 0;
            for (int j = 0; j < this.cols; j++) {
                if (j == skipCol) {
                    continue;
                }
                minor.data[r][c] = this.data[i][j];
                c++;
            }
            r++;
        }
        return minor;
    }

    public Complex determinant(){
        Complex determinant = new Complex();
        if (this.rows != this.cols){
            throw new IllegalArgumentException("Нельзя найти определитель");
        }
        if (this.rows == 1){
            determinant = this.data[0][0];
            return determinant;
        }
        if (this.rows == 2){
            determinant = (this.data[0][0].multiply(this.data[1][1])).subtract((this.data[0][1].multiply(this.data[1][0])));
            return determinant;
        }

        for (int j = 0; j < this.cols; j++){
            ComplexMatrix minor = this.getMinor(0, j);
            Complex term = this.data[0][j].multiply(minor.determinant());
            if (j % 2 == 0){
                determinant = determinant.add(term);

            }else{
                determinant = determinant.subtract(term);
            }
        }
        return determinant;
    }

    public ComplexMatrix inverse() {
        if (this.rows != this.cols) {
            throw new IllegalArgumentException("Обратная матрица существует только для квадратной!");
        }

        Complex det = this.determinant();
        if (det.isZero()) {
            throw new ArithmeticException("Определитель равен 0 — обратной матрицы не существует!");
        }
        if (this.rows == 1) {
            ComplexMatrix inv = new ComplexMatrix(1, 1);
            inv.data[0][0] = new Complex(1, 0).divide(this.data[0][0]);
            return inv;
        }

        ComplexMatrix cofactors = new ComplexMatrix(this.rows, this.cols);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                Complex minorDet = this.getMinor(i, j).determinant();

                if ((i + j) % 2 != 0) {
                    minorDet = new Complex().subtract(minorDet);
                }
                cofactors.data[i][j] = minorDet.divide(det);
            }
        }
        return cofactors.transponce();
    }

    public ComplexMatrix divide(ComplexMatrix other) {
        return this.multiply(other.inverse());
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            sb.append("| ");
            for (int j = 0; j < cols; j++) {
                sb.append(String.format("%-18s", data[i][j].toString()));
            }
            sb.append("|\n");
        }
        return sb.toString();
    }
}