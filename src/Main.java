public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        byte clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else System.out.println("Введите правильное значение");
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
        int year = 2021;
        if (year >= 1584) {
            if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
                System.out.println("Год високосный");
            } else System.out.println("Год не високосный");
        } else System.out.println("Еще не был введен високосный год");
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
            case 1:
                System.out.println("Январь. Зима");
                break;
            case 2:
                System.out.println("Февраль. Зима");
                break;
            case 3:
                System.out.println("Март. Весна");
                break;
            case 4:
                System.out.println("Апрель. Весна");
                break;
            case 5:
                System.out.println("Май. Весна");
                break;
            case 6:
                System.out.println("Июнь. Лето");
                break;
            case 7:
                System.out.println("Июль. Лето");
                break;
            case 8:
                System.out.println("Август. Лето");
                break;
            case 9:
                System.out.println("Сентябрь. Осень");
                break;
            case 10:
                System.out.println("Октябрь. Осень");
                break;
            case 11:
                System.out.println("Ноябрь. Осень");
                break;
            case 12:
                System.out.println("Декабрь. Зима");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }
    }
}


