package PracticaEnClase.AbstractaVSGenerica;

public class Generica1 {

    CocheGN1[] places;
    int numCoches = 0;

    Generica1(int numPlaces){
        this.places = new CocheGN1[numPlaces];
    }

    void entrada(CocheGN1 c){
        if (numCoches<places.length){
            for( int i = 0; i< places.length; i++) {
                if (places[i] == null) {
                    this.places[i] = c;
                    this.numCoches++;
                    break;
                }
            }
        }
    }

    void salida(CocheGN1 c){
        for( int i = 0; i< places.length; i++){
            if (places[i] == c){
                places[i] = null;
                numCoches--;
                break;
            }
        }
    }
    int getNumPlacesLibres(){
        return this.places.length - this.numCoches;
    }
    void print(){
        for (int i = 0; i<places.length; i++){
            if(places[i] == null){
                System.out.printf("Plaça %d : libre. \n", i);
            }
            else{
                System.out.printf("Plaça %d : ocupada (%s). \n", i, places[i].matricula);
            }
        }
    }
}
