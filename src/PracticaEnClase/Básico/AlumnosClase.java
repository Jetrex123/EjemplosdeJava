package PracticaEnClase.Básico;

public class AlumnosClase {
    static enum alumnos {Angela,Julia,Ulises,Jeremias};
    static enum Sexo {Hombre,Mujer}
    static enum EstadoCivil {Soltero,Casado,Divorciado}
    static enum Estadolaboral {Estudia,Trabaja}
    static enum Estudios {Ninguno,ESO,Bachiller,FP}
    public static void main(String[] args){
        String a = alumnos.Angela + "," + Sexo.Mujer + "," + EstadoCivil.Soltero + "," + Estadolaboral.Estudia + "," + Estudios.ESO;
        String b = alumnos.Julia + "," + Sexo.Mujer + "," + EstadoCivil.Soltero + "," + Estadolaboral.Estudia + "," + Estudios.ESO;
        String c = alumnos.Ulises + "," + Sexo.Hombre + "," + EstadoCivil.Soltero + "," + Estadolaboral.Estudia + "," + Estudios.ESO;
        String d = alumnos.Jeremias + "," + Sexo.Hombre + "," + EstadoCivil.Soltero + "," + Estadolaboral.Estudia + "," + Estudios.ESO;
               System.out.println(a+"\n"+b+"\n"+c+"\n"+d);


    }
}
