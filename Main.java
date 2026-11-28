import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        ComplexMatrix matrixA = null;
        ComplexMatrix matrixB = null;
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Выберите пункт: ");
            try {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        matrixA = readMatrix(sc, "A");
                        System.out.println("Матрица A сохранена:\n" + matrixA);
                        break;
                    case 2:
                        matrixB = readMatrix(sc, "B");
                        System.out.println("Матрица B сохранена:\n" + matrixB);
                        break;
                    case 3:
                        System.out.println("Матрица A:\n" + (matrixA != null ? matrixA : "не задана\n"));
                        System.out.println("Матрица B:\n" + (matrixB != null ? matrixB : "не задана\n"));
                        break;
                    case 4:
                        checkBothExist(matrixA, matrixB);
                        System.out.println("Результат A + B:\n" + matrixA.add(matrixB));
                        break;
                    case 5:
                        checkBothExist(matrixA, matrixB);
                        System.out.println("Результат A * B:\n" + matrixA.multiply(matrixB));
                        break;
                    case 6:
                        checkBothExist(matrixA, matrixB);
                        System.out.println("Результат A / B:\n" + matrixA.divide(matrixB));
                        break;
                    case 7:
                        ComplexMatrix toTranspose = pickMatrix(sc, matrixA, matrixB);
                        System.out.println("Транспонированная матрица:\n" + toTranspose.transponce());
                        break;
                    case 8:
                        ComplexMatrix forDet = pickMatrix(sc, matrixA, matrixB);
                        System.out.println("Определитель = " + forDet.determinant() + "\n");
                        break;
                    case 0:
                        running = false;
                        System.out.println("Выход из программы.");
                        break;
                    default:
                        System.out.println("Нет такого пункта меню. Введите число от 0 до 8.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка ввода: ожидалось число (дробная часть через точку, например 2.5).");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка размеров или состояния: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("Математическая ошибка: " + e.getMessage());
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("1. Создать матрицу A");
        System.out.println("2. Создать матрицу B");
        System.out.println("3. Показать текущие матрицы");
        System.out.println("4. Сложить (A + B)");
        System.out.println("5. Перемножить (A * B)");
        System.out.println("6. Разделить (A / B)");
        System.out.println("7. Транспонировать (A или B)");
        System.out.println("8. Вычислить определитель (A или B)");
        System.out.println("0. Выход");
    }

    private static ComplexMatrix readMatrix(Scanner sc, String name) {
        System.out.print("Введите количество строк матрицы " + name + ": ");
        int rows = sc.nextInt();
        System.out.print("Введите количество столбцов матрицы " + name + ": ");
        int cols = sc.nextInt();

        ComplexMatrix matrix = new ComplexMatrix(rows, cols);
        System.out.println("Вводите элементы как два числа через пробел: действительная и мнимая часть (например: 2 -3.5)");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("Элемент [%d][%d]: ", i, j);
                double re = sc.nextDouble();
                double im = sc.nextDouble();
                matrix.set(i, j, new Complex(re, im));
            }
        }
        return matrix;
    }

    private static void checkBothExist(ComplexMatrix a, ComplexMatrix b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Сначала создайте обе матрицы (пункты 1 и 2)!");
        }
    }

    private static ComplexMatrix pickMatrix(Scanner sc, ComplexMatrix a, ComplexMatrix b) {
        System.out.print("Выберите матрицу (1 - A, 2 - B): ");
        int pick = sc.nextInt();
        ComplexMatrix chosen = (pick == 1) ? a : (pick == 2) ? b : null;

        if (pick != 1 && pick != 2) {
            throw new IllegalArgumentException("Нужно ввести 1 или 2.");
        }
        if (chosen == null) {
            throw new IllegalArgumentException("Выбранная матрица ещё не создана!");
        }
        return chosen;
    }
}