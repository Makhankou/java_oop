package ModArrayList;

public class Main {
    public static void main(String[] args) {
        ModArrayList list1 = new ModArrayList();
        list1.add(56);
        list1.add(342);
        list1.add(156);
        list1.add(515);

        System.out.println(list1.getUsingMod(4));
    }
}
