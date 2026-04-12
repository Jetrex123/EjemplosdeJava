package PracticaEnClase.AbstractaVSGenerica;

public abstract class ABS1 {

    //no puede crear objetos, normalmente se utiliza para heredar

    int x;
    ABS1(int x){
        this.x = x;
    }
    void print(){
        System.out.print(x);
    }
}
