public class Btree {
    private Bnode root;

    public void add(int value){
        if (root == null){
            root = new Bnode(value);
        }else{
            root.add(value );
        }
    }

    public void print(){
        if (root == null){
            System.out.println("Empty Tree");
        }else{
            root.print();
        }
    }

    public void printBackward(){
        if (root == null){
            System.out.println("Empty Tree");
        }else{
            root.printBackward();
        }
    }

    public int size(){
        if (root == null){
            return 0;
        }else{
            return root.size();
        }
    }

    public int sum(){
        if(root ==null){
            return 0;
        }else{
            return root.sum();
        }
    }
}
