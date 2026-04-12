package PracticaEnClase.Básico;

public class EcuacionesSegundoGrado {
    static void main(String[] args) {
        //Potencia (2 elevado a 4)
        double x = Math.pow(2, 4);
        int y = (int) Math.pow(2, 4);
        System.out.println("2 elevado a 4 es " + x);
        //Raíz cuadrada
        double a = Math.sqrt(16);
        System.out.println("La raíz cuadrada de 16 es " + a);

        //Área de un circulo
        double radio = 100;
        double ac = (int)Math.PI * Math.pow(radio, 2);
        System.out.println("El área de este circulo es " + ac);

        //Redondear al número más cercano
        int nota = (int)Math.round(4.7);
        System.out.println("La nota redondeada es " + nota);

        //Número ramdom entre 10 y 50
       double NR = 10 + Math.random()*40;
       System.out.println("Tu número ramdom es " + NR);
    }
}
