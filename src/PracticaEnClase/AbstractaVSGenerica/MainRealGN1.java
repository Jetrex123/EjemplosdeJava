package PracticaEnClase.AbstractaVSGenerica;

public class MainRealGN1 {
    public static void main(String[] args) {

        //Creamos parking generico de coches.
        RealGenerica1<CocheGN1> parkingCoches = new RealGenerica1<>(5);
        parkingCoches.entrada(new CocheGN1("12345XH"));

        //Creamos parking generico de bicicletas.
        RealGenerica1<BicicletaGN1> parkingBicicletas = new RealGenerica1<>(10);
        parkingBicicletas.entrada(new BicicletaGN1("8474HJK", "Orbea"));
    }
}
