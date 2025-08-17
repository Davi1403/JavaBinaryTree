import java.lang.System;

public class Main {

    public static void main(String[] args) {
        Btree tree = new Btree();
        int[] v = {50, 20, 70, 10, 30, 60, 90, 25, 40, 80, 100};

        for (int i:v){
            tree.add(i);
        }

        tree.print();
        System.out.println("____________________");
        tree.printBackward();

        System.out.println("Number of nodes : " + tree.size());
        System.out.println("Sum : " + tree.sum());
    }

}
