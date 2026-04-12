package ProyectoTresEnRalla.Tableros;

import ProyectoTresEnRalla.Casillas.Casilla;
import processing.core.PApplet;

public class Tablero {

    float medidaCasilla;
    Casilla[][] casillas;
    boolean hayGanador;
    char ganador;
    boolean finalPartida;
    int numTiradas;
    Casilla[] casillasVacías;
    Casilla[] valores;
    int numValores = 0;
    enum JUGADOR {HUMANO, ORDENADOR};

    public Tablero(int n, float w){
        casillas = new Casilla[n][n];
        this.medidaCasilla = w / n;
        hayGanador = false;
        for(int f = 0; f< casillas.length; f++){
            for(int c = 0; c< casillas[f].length; c++){
                casillas[f][c] = new Casilla(f, c, (int) (medidaCasilla *c), (int) (medidaCasilla *f), (int) medidaCasilla);
            }
        }

    valores = new Casilla[n*n];
    numValores = 0;
}

    public void display(PApplet p5){
        for(int f = 0; f< casillas.length; f++){
            for(int c = 0; c< casillas[f].length; c++){
                casillas[f][c].display(p5);
            }
        }
    }

    public void actualizaGanador(){
        hayGanador = compruebaGanador();
        if(hayGanador){
            ganador = numTiradas%2==0 ? 'X' : 'O';
        }
        if(numTiradas == casillas.length*casillas.length || hayGanador){
            finalPartida = true;
        }
    }

    public void casillaPresionada(PApplet p5){
        if (!finalPartida){
            for(int f = 0; f< casillas.length; f++){
                for(int c = 0; c< casillas[f].length; c++) {
                    if (casillas[f][c].estaDentro(p5.mouseX, p5.mouseY)) {
                        if (p5.mouseButton == p5.LEFT) {
                        casillas[f][c].setValor(Casilla.VALOR.CIRCULO);
                        } else if (p5.mouseButton == p5.RIGHT) {
                            casillas[f][c].setValor(Casilla.VALOR.CRUZ);
                        }
                        break;
                    }
                 }
             }
        }
    }

    public boolean filaIguales(int f){
        boolean b = true;
        for(int c = 0; c< casillas[0].length-1; c++){
            b = b && (casillas[f][c].valor == casillas[f][c+1].valor);
        }
        return (b && casillas[f][0].valor!= Casilla.VALOR.BLANCO);
    }

    public boolean columnaIguales(int c){
        boolean b = true;
        for(int f = 0; f< casillas.length-1; f++){
            b = b && (casillas[f][c].valor== casillas[f+1][c].valor);
        }
        return b && (casillas[0][c].valor!= Casilla.VALOR.BLANCO);
    }

    public boolean diagonalesAscendentesIguales(){
        boolean b = true;
        int nc = casillas.length-1;
        for(int d=0; d<nc; d++){
            b = b && (casillas[nc-d][d].valor== casillas[nc-d-1][d+1].valor);
        }
        return b && (casillas[nc][0].valor!= Casilla.VALOR.BLANCO);
    }

    public boolean diagonalesDescendentesIguals(){
        boolean b = true;
        for(int d = 0; d< casillas.length-1; d++) {
            b = b && (casillas[d][d].valor == casillas[d+1][d+1].valor);
        }
        return b && (casillas[0][0].valor!= Casilla.VALOR.BLANCO);
    }

    int numCasillas(){
        return casillas.length*casillas.length;
    }

    boolean enJuego() {
        if (ganaOrdenador() || ganaPersona()){
            return false;
        }
        else if (estaLleno()){
            return false;
        }
        else {
            return true;
        }
    }

    boolean ganaOrdenador(){
        hayGanador = compruebaGanador();
        return  hayGanador && numTiradas%2==0;
    }

    boolean ganaPersona(){
        hayGanador = compruebaGanador();
        return  hayGanador && numTiradas%2==1;
    }

    boolean estaLleno(){
        return numTiradas == numCasillas();
    }

    Casilla[] getCasillasVacías() {

        casillasVacías = new Casilla[numCasillas() - numTiradas];

        int numVacía = 0;
        for (int f = 0; f < casillas.length; f++) {
            for (int c = 0; c < casillas[f].length; c++) {
                if (casillas[f][c].valor == Casilla.VALOR.BLANCO){
                    casillasVacías[numVacía] = casillas[f][c];
                    numVacía++;
                }
            }
        }
        return casillasVacías;
    }

    public int retornaMin(int[] lista) {

        int min = Integer.MAX_VALUE;
        int index = Integer.MIN_VALUE;

        for (int i = 0; i < lista.length; ++i) {
            if (lista[i] < min) {
                min = lista[i];
                index = i;
            }
        }
        return lista[index];
    }

    int retornaMax(int[] lista) {
        int max = Integer.MIN_VALUE;
        int index = Integer.MIN_VALUE;
        for (int i = 0; i < lista.length; ++i) {
            if (lista[i] > max) {
                max = lista[i];
                index = i;
            }
        }

        return lista[index];
    }

    public void mueve(Casilla c, JUGADOR jugador) {
        if(jugador==JUGADOR.HUMANO) {
            casillas[c.fila][c.columna].valor = Casilla.VALOR.CIRCULO;
        }
        else if(jugador==JUGADOR.ORDENADOR) {
            casillas[c.fila][c.columna].valor = Casilla.VALOR.CRUZ;
        }
    }

    int minimax(int depth, JUGADOR player) {

        if (ganaOrdenador()){ return +1; }
        if (ganaPersona()){return -1; }

        Casilla[] casellesBuides = getCasillasVacías();

        if (casellesBuides.length==0){ return 0; }

        int[] marcadors = new int[casellesBuides.length];
        int numMarcadors = 0;

        for (int i = 0; i < casellesBuides.length; i++) {

            Casilla c = casellesBuides[i];

            if(c!=null) {

                if (player == JUGADOR.ORDENADOR) { //X's turn select the highest from below minimax() call
                    mueve(c, JUGADOR.ORDENADOR);
                    int currentScore = minimax(depth + 1, JUGADOR.HUMANO);
                    marcadors[numMarcadors] = currentScore;
                    numMarcadors++;

                    if (depth == 0) {
                        c.setValorMiniMax(currentScore);
                        valores[numValores] = c;
                        numValores++;
                    }

                } else if (player == JUGADOR.HUMANO) {//O's turn select the lowest from below minimax() call
                    mueve(c, JUGADOR.HUMANO);
                    marcadors[numMarcadors] = minimax(depth + 1, JUGADOR.ORDENADOR);
                    numMarcadors++;
                }

                casillas[c.fila][c.columna].valor = Casilla.VALOR.BLANCO; //Reset this point
            }
        }

        if( player == JUGADOR.ORDENADOR ){
            return retornaMax(marcadors);
        }
        else {
            return retornaMin(marcadors);
        }
    }

    Casilla getMejorMovimiento() {

        int max = Integer.MIN_VALUE;
        int best = Integer.MIN_VALUE;

        for (int i = 0; i < numValores; ++i) {
            if (max < valores[i].valorMiniMax) {
                max = valores[i].valorMiniMax;
                best = i;
            }
        }

        return valores[best];
    }

    void cridadaMinimax(int depth, JUGADOR player){
        valores = new Casilla[numCasillas()];
        numValores = 0;
        minimax(depth, player);
    }

    public boolean compruebaGanador(){

        for(int f = 0; f< casillas.length; f++){
            if(filaIguales(f)== true){
                return true;
            }
        }

        for(int c = 0; c< casillas[0].length; c++){
            if(columnaIguales(c)== true){
                return true;
            }
        }

        return diagonalesAscendentesIguales() || diagonalesDescendentesIguals();
    }
}
