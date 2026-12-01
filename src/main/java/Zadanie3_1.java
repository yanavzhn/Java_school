import java.util.Arrays;

public class Zadanie3_1 {
    public static void main (String[] args){
        String [] basketPetya = {"курица","бананы","творог"};
        String[] basketKolya = {"курица","бананы","творог"};
        String[] basketTerentiy = {"пиво","пельмени","ласка магия черного"};

        // 1. сравнение кол-ва товаров корзины Пети и Коли
        if (basketPetya.length > basketKolya.length) {
            System.out.println("У Пети больше товаров");
        } else if (basketPetya.length < basketKolya.length) {
            System.out.println("У Коли больше товаров");
        } else {
            System.out.println("У Пети и Коли одинаковое количество товаров в корзине");
        }
        // сравнение кол-ва товаров корзины Пети и Терентия
        if (basketPetya.length > basketTerentiy.length) {
            System.out.println("У Пети больше товаров");
        } else if (basketPetya.length < basketTerentiy.length) {
            System.out.println("У Терентия больше товаров");
        } else {
            System.out.println("У Пети и Терентия одинаковое количество товаров в корзине");
        }

        // 2. сравнение состава корзин
        // Петя и Коля
        if (Arrays.equals(basketPetya, basketKolya)) {
            System.out.println("Товары у Пети и Коли в корзинах одинаковые");
        } else {
            System.out.println("Товары У Пети и Коли в корзинах разные");
        }

        // Петя и Терентий
        if ( Arrays.equals(basketPetya, basketTerentiy)) {
            System.out.println("Товары у Пети и Терентия в корзинах одинаковые");
        } else {
            System.out.println("Товары у Пети и Терентия в корзинах разные");
        }

        // 3. Исследование названий

        String[][] allBaskets = {basketPetya, basketKolya, basketTerentiy};

        // Самое длинное название
        String longestName = "";
        int    longestLen  = 0;

        for (String[] basket : allBaskets) {
            for (String item : basket) {
                if (item.length() > longestLen) {
                    longestLen  = item.length();
                    longestName = item;
                }
            }
        }
        System.out.println("Самое длинное название товара: " + longestName);

        // Самое короткое название
        String shortestName = allBaskets[0][0];
        int shortestLen  = shortestName.length();

        for (String[] basket : allBaskets) {
            for (String item : basket) {
                if (item.length() < shortestLen) {
                    shortestLen  = item.length();
                    shortestName = item;
                }
            }
        }
        System.out.println("Самое короткое название товара: " + shortestName);

        // Средняя длина названия товара
        int totalLen  = 0;
        int quantity  = 0;

        for (String[] basket : allBaskets) {
            for (String item : basket) {
                totalLen  += item.length();
                quantity += 1;
            }
        }
        double averageLen  = (double) totalLen / quantity;
        System.out.println("Средняя длина названия товара " + String.format("%.2f", averageLen) + " символов");
    }
}
