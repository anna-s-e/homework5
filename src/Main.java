public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        byte clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else
            System.out.println("Установите версию приложения для Android по ссылке");
        System.out.println("Задание 2");
        clientOS = 1;
        int clientDeviceYear = 2013;
        if (clientOS == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else
            System.out.println("Введите правильные значение");
        System.out.println("Задание 3");
        int year = 2024;
        if (year >= 1584 && year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println("Год високосный");
        } else System.out.println("Год не високосный");
        System.out.println("Задание 4");
        int deliveryDistance = 95;
        if (deliveryDistance > 0 && deliveryDistance <= 20) {
            System.out.println("Доставка займет 1 день");
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            System.out.println("Доставка займет 2 дня");
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            System.out.println("Доставка займет 3 дня");
        } else System.out.println("Доставка не предусмотрена");
        System.out.println("Задание 5");
        int monthNumber = 12;
        switch (monthNumber) {
            case 1, 2, 12:
                System.out.println(" Зима");
                break;
            case 3, 4, 5:
                System.out.println(" Весна");
                break;
            case 6, 7, 8:
                System.out.println(" Лето");
                break;
            case 9, 10, 11:
                System.out.println(" Осень");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }
    }
}


