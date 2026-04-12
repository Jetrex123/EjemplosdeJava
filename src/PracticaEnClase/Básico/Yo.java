package PracticaEnClase.Básico;

public class Yo {
    static enum Sexo {Masculino,Femenino};
    public static void main(String[] args){
        String nombre = "Jeremias";
        int edad = 16;
        float altura = 1.87f;
        char gruposanguineo = 'A';
        Sexo sexo = Sexo.Masculino;
        System.out.printf("Mi nombre es %s, mi sexo es %s, mi edad es %d, mi altura es %f y mi grupo sanguíneo es %c",nombre, sexo, edad, altura, gruposanguineo);
    }










}
