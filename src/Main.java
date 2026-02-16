void main() {

    System.out.println("Задание №1");


    int firstFriday = 5;
    for (int i = 0; i < 31; i++) {
        if (i % 7 == 0) {
            System.out.println("Сегодня пятница, " + firstFriday + " число. Необходимо подготовить отчет.");
        }
        firstFriday++;
        if (firstFriday == 31) {
            break;
        }
    }

    System.out.println("Задание №2");
    System.out.println("Версия do while");
    int distanceCovered = 0;
    int distance = 42_195;
    do {
        System.out.println("Держитесь! Осталось " + distance + " метров.");
        distanceCovered += 500;
        distance -= 500;
    } while (distanceCovered < 42_195);

    System.out.println("Версия for");
    distanceCovered = 0;
    distance = 42_195;
    for (; distanceCovered < 42_195; distance -= 500) {
        distanceCovered += 500;
        System.out.println("Держитесь! Осталось " + distance + " метров.");
    }

    System.out.println("Задание №3");
    System.out.println("Версия while");
    int cash = 500;
    int day = 1;
    while (cash >= 100) {
        day++;
        if (day % 5 == 0) {
            continue;
        }
        cash -= 100;

    }
    System.out.println("Вы можете оставить автомобиль на " + (day -= 1) + " дней.");

    System.out.println("Версия for");
    cash = 500;
    day = 1;
    for (; cash >= 100; day++) {
        if (day % 5 == 0) {
            continue;
        }
        cash -= 100;

    }
    System.out.println("Вы можете оставить автомобиль на " + (day -= 1) + " дней.");


    System.out.println("Задание №4");

    int month = 0;
    int total = 0;
    while (true) {
        month++;
        if (month % 6 == 0) {
            total *= 1.07;
        }
        total += 15_000;   //тк банк начисляет проценты на сумму, которая уже лежит на счете,
        // на зп полученную в месяц начисления проценты не накладываются.
        System.out.println("Месяц №" + month + ", на текущий момент сумма накоплений равна " + total + " рублей.");
        if (total >= 12_000_000) {
            break;
        }
    }

    System.out.println("Задание №5");

    int charge = 20;
    int minute = 0;
    int overheats = 0;
    while (charge < 100 && overheats <= 3) {  //по идее можно убрать "&& overheats <= 3",
        //но в условии сказано использовать цикл с таким условием,
        //хотя с break'ом, если я правильно понял, это не имеет смысла.
        minute++;
        if (minute % 10 == 0) {
            overheats++;
            minute += 2;
            continue;
        }
        charge += 2;

        if (overheats == 3) {
            System.out.println("Досрочное завершение зарядки");
            break;
        }

    }
    System.out.println("Время зарядки составило " + minute + " минут. Заряд равен " + charge + "%");


}
