package lab;
public class LambdaDemo {

    public static void main(String[] args) {

        // Лямбда №1 — сложение
        Operation add = (x, y) -> x + y;

        // Лямбда №2 — вычитание
        Operation subtract = (x, y) -> x - y;

        // Лямбда №3 — умножение
        Operation multiply = (x, y) -> x * y;

        // Лямбда №4 — блочная лямбда (деление с проверкой)
        Operation divide = (x, y) -> {
            if (y == 0) {
                System.out.println("Деление на ноль!");
                return 0;
            }
            return x / y;
        };

        System.out.println("10 + 5 = " + add.execute(10, 5));
        System.out.println("10 - 5 = " + subtract.execute(10, 5));
        System.out.println("10 * 5 = " + multiply.execute(10, 5));
        System.out.println("10 / 5 = " + divide.execute(10, 5));

        // Передача лямбда-выражения в метод
        int result = applyOperation(7, 3, (a, b) -> a * b + 10);
        System.out.println("Результат кастомной операции: " + result);

        // Лямбда как результат метода
        Operation op = selectOperation(2);
        System.out.println("Результат операции №2: " + op.execute(8, 4));
    }

    // Метод, принимающий лямбду
    public static int applyOperation(int x, int y, Operation operation) {
        return operation.execute(x, y);
    }

    // Метод, возвращающий лямбда-выражение
    public static Operation selectOperation(int number) {
        return switch (number) {
            case 1 -> (x, y) -> x + y;
            case 2 -> (x, y) -> x - y;
            case 3 -> (x, y) -> x * y;
            default -> (x, y) -> 0;
        };
    }
}
