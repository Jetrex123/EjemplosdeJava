package PracticaEnClase.AbstractaVSGenerica;

public class RealGenerica1<E>{
    E[] places;
    int numVehiculos = 0;

    RealGenerica1(int numPlaces){

        this.places = ( E[]) new Object[numPlaces];
    }

    void entrada(E c){
        if (numVehiculos <places.length){
            for( int i = 0; i< places.length; i++) {
                if (places[i] == null) {
                    this.places[i] = c;
                    this.numVehiculos++;
                    break;
                }
            }
        }
    }

    void salida(E c){
        for( int i = 0; i< places.length; i++){
            if (places[i] == c){
                places[i] = null;
                numVehiculos--;
                break;
            }
        }
    }
    int getNumPlacesLibres(){
        return this.places.length - this.numVehiculos;
    }
    void print(){
        for (int i = 0; i<places.length; i++){
            if(places[i] == null){
                System.out.printf("Plaça %d : libre. \n", i);
            }
            else{
                System.out.printf("Plaça %d : ocupada (%s). \n", i, places[i].toString());
            }
        }
    }
}
