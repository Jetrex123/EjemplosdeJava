package PracticaEnClase.AbstractaVSGenerica;

public class SubABS1 extends ABS1{

    int y;

    SubABS1(int x, int y){
        super(x);
        this.y = y;
    }
    void print(){
        System.out.println(x + " " + y);
    }
}
