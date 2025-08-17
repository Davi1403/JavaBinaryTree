public class Bnode {
    private int x;
    private Bnode esq, dir;

    public Bnode(int x){
        this.x = x;
        esq = dir = null;
    }

    public void add(int value){
        if (value > x){
            if (dir == null){
                dir = new Bnode(value);
            }else {
                dir.add(value);
            }
        }else {
            if (esq == null){
                esq = new Bnode(value);
            }else{
                esq.add(value);
            }
        }
    }

    public void print(){

        if (esq != null){
            esq.print();
        }
        System.out.println(x);
        if (dir != null){
            dir.print();
        }
    }

    public void printBackward(){
        if (dir != null){
            dir.printBackward();
        }
        System.out.println(x);
        if (esq != null){
            esq.printBackward();
        }
    }

    public int size(){
        int sumEsq = 0; int sumDir = 0;
        if (esq != null){
            sumEsq = esq.size();
        }

        if (dir != null){
            sumDir = dir.size();
        }

        return 1 + sumEsq + sumDir;
    }

    public int sum(){
        int sumEsq = 0; int sumDir = 0;
        if (esq != null){
            sumEsq = esq.sum();
        }
        if (dir!=null){
            sumDir = dir.sum();
        }
        return x + sumEsq + sumDir;
    }
}
