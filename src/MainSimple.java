public class MainSimple {
    public static void main(String[] args) {
        CacheSimple<String> cache = new CacheSimple<>(3);

        System.out.println("Добавляем A, B, C:");
        cache.add("A");
        cache.add("B");
        cache.add("C");
        System.out.println(cache);

        System.out.println("\nДобавляем D:");
        cache.add("D");
        System.out.println(cache);

        System.out.println("\nСуществует ли B? " + cache.exists("B"));
        System.out.println("Существует ли A? " + cache.exists("A"));

        System.out.println("\nПервый: " + cache.getFirst());
        System.out.println("Последний: " + cache.getLast());

        System.out.println("\nЭлемент по индексу 1: " + cache.getItemByIndex(1));
        System.out.println("Элемент по индексу 5: " + cache.getItemByIndex(5));

        System.out.println("\nУдаляем C: " + cache.remove("C"));
        System.out.println(cache);
    }
}
