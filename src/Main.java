public class Main {
    public static void main(String[] args) {

        // Задача 1: Совершеннолетие
        int age = 18; // можно менять значение для проверки
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }

        // Задача 2: Одежда по погоде
        int temperature = 3; // можно менять значение для проверки
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }

        // Задача 3: Штраф за превышение скорости
        int speed = 65; // можно менять значение для проверки
        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придётся заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }

        // Задача 4: Учреждение по возрасту
        int personAge = 25; // можно менять значение для проверки
        if (personAge >= 2 && personAge <= 6) {
            System.out.println("Если возраст человека равен " + personAge + ", то ему нужно ходить в детский сад");
        } else if (personAge >= 7 && personAge <= 17) {
            System.out.println("Если возраст человека равен " + personAge + ", то ему нужно ходить в школу");
        } else if (personAge >= 18 && personAge <= 24) {
            System.out.println("Если возраст человека равен " + personAge + ", то его место в университете");
        } else {
            System.out.println("Если возраст человека равен " + personAge + ", то ему пора ходить на работу");
        }

        // Задача 5: Аттракцион по возрасту
        int childAge = 10; // можно менять значение для проверки
        if (childAge < 5) {
            System.out.println("Если возраст ребёнка равен " + childAge + ", то ему нельзя кататься на аттракционе");
        } else if (childAge >= 5 && childAge <= 14) {
            System.out.println("Если возраст ребёнка равен " + childAge + ", то ему можно кататься на аттракционе в сопровождении взрослого");
        } else {
            System.out.println("Если возраст ребёнка равен " + childAge + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }

        // Задача 6: Места в вагоне
        int passengers = 90; // можно менять значение для проверки
        final int TOTAL_CAPACITY = 102;
        final int SEATED_CAPACITY = 60;

        if (passengers <= SEATED_CAPACITY) {
            System.out.println("Если в вагоне " + passengers + " пассажиров, то есть сидячие места");
        } else if (passengers <= TOTAL_CAPACITY) {
            System.out.println("Если в вагоне " + passengers + " пассажиров, то остались только стоячие места");
        } else {
            System.out.println("Если в вагоне " + passengers + " пассажиров, то вагон уже полностью забит");
        }

        // Задача 7: Наибольшее из трёх чисел
        int one = 10, two = 25, three = 15; // можно менять значения для проверки
        if (one >= two && one >= three) {
            System.out.println("Наибольшее число: " + one);
        } else if (two >= one && two >= three) {
            System.out.println("Наибольшее число: " + two);
        } else {
            System.out.println("Наибольшее число: " + three);
        }
    }
}