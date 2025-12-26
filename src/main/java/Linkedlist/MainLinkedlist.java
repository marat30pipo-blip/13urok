package Linkedlist;


public class MainLinkedlist {
    public static void main(String[] args) throws Exception {
        Linkedlist linkedlist = new Linkedlist();
        linkedlist.remove(0);
        linkedlist.append(1);
        linkedlist.append(2);
        linkedlist.append(3);
        linkedlist.append(4);
        linkedlist.append(5);
        System.out.println(linkedlist);
        linkedlist.add(10, 3);
        System.out.println(linkedlist);

        try {
            System.out.println(linkedlist.get(26));
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();

            System.out.println("Вы укаазали неверный индекс, повторите ввод!");
        } catch (NoNo13Exception e) {
            System.out.println("Только не 13");
            System.exit(13);
        }

        System.out.println("Продолжаем работу");
    }
}

