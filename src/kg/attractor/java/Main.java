package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;

public class Main {

    public static void main(String[] args) {
        var ro = RestaurantOrders.read("orders_100.json");

        System.out.println("=== 1. Все заказы ===");
        ro.printOrders();

        System.out.println("\n=== 2. Топ-3 самых дорогих заказа ===");
        ro.getTopNOrdersByTotal(3).forEach(o ->
                System.out.printf("%s: %.2f%n", o.getCustomer().getFullName(), o.getTotal()));

        System.out.println("\n=== 3. Топ-3 самых дешёвых заказа ===");
        ro.getBottomNOrdersByTotal(3).forEach(o ->
                System.out.printf("%s: %.2f%n", o.getCustomer().getFullName(), o.getTotal()));

        System.out.println("\n=== 4. Количество заказов на дом ===");
        System.out.println(ro.getHomeDeliveryOrders().size());

        System.out.println("\n=== 5. Самый дорогой и дешёвый заказ на дом ===");
        ro.getMostProfitableHomeDeliveryOrder().ifPresent(o ->
                System.out.printf("Макс: %s -> %.2f%n", o.getCustomer().getFullName(), o.getTotal()));
        ro.getLeastProfitableHomeDeliveryOrder().ifPresent(o ->
                System.out.printf("Мин: %s -> %.2f%n", o.getCustomer().getFullName(), o.getTotal()));

        System.out.println("\n=== 6. Заказы в диапазоне от 50 до 100 ===");
        System.out.println("Найдено заказов: " + ro.getOrdersInTotalRange(50, 100).size());

        System.out.printf("%n=== 7. Общая сумма всех заказов: %.2f ===%n", ro.getTotalSumOfAllOrders());

        System.out.println("\n=== 8. Уникальные отсортированные email ===");
        System.out.println(ro.getSortedUniqueEmails());

        System.out.println("\n=== 9. Сумма заказов по каждому клиенту ===");
        ro.getTotalSpentByCustomerName().forEach((name, sum) ->
                System.out.printf("%s: %.2f%n", name, sum));

        System.out.println("\n=== 10. Клиент с макс. и мин. суммой заказов ===");
        ro.getCustomerWithMaxTotalSpent().ifPresent(name -> System.out.println("Макс: " + name));
        ro.getCustomerWithMinTotalSpent().ifPresent(name -> System.out.println("Мин: " + name));

        System.out.println("\n=== 11. Проданные товары (название -> количество) ===");
        ro.getTotalAmountSoldByItemName().forEach((item, count) ->
                System.out.printf("%s: %d шт.%n", item, count));
    }
}
