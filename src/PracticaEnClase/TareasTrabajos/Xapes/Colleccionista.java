package PracticaEnClase.TareasTrabajos.Xapes;

public class Colleccionista {
    private Segell[] segells;
    private int numSegells;
    private String nom;
    private Xapa[] xapes;
    private int numXapes;
    private int anys;

    public Colleccionista(String nom, int anys){
        this.nom = nom; this.anys = anys; this.segells = new Segell[100];
        this.xapes = new Xapa[100]; this.numSegells = 0; this.numXapes = 0;
    }

    public void addSagell(Segell segell){
        if (numSegells < segells.length) {
            segells[numSegells] = segell;
            numSegells++;
        } else {System.out.println("Máximo de segells alcanzado");}

    }

    public int getNumXapes(){
    return numXapes;
    }

    public Xapa getXapaAt(int index){
        if (index >= 0 && index < numXapes) {
            return xapes[index];
        }
        return null;
    }

    public Segell segellMesActual(){
        if (numSegells == 0) return null;
        Segell mesActual = segells[0];
        for (int i = 1; i < numSegells; i++) {
            if (segells[i].getAnys() > mesActual.getAnys()) {
                mesActual = segells[i];
            }
        }
        return mesActual;
    }

    public void setNom(String nom) {this.nom = nom;}

    public Segell getSegellAt(int index){
        if (index >= 0 && index < numXapes) {
            return segells[index];
        }
        return null;
    }

    public Xapa xapaMesAntiga(){
        if (numXapes == 0) return null;
        Xapa mesAntiga = xapes[0];
        for (int i = 1; i < numXapes; i++) {
            if (xapes[i].getAnys() < mesAntiga.getAnys()) {
                mesAntiga = xapes[i];
            }
        }
        return mesAntiga;
    }

    public int getNumSegells() {return numSegells;}

    public String getNom() {return nom;}

    public void setAnys(int anys) {this.anys = anys;}

    public int getAnys() {return anys;}

    public double preuTotalCollecccio(){
        double total = 0;

        for (int i = 0; i < numSegells; i++) {
            total += segells[i].getPreu();
        }

        for (int i = 0; i < numXapes; i++) {
            total += xapes[i].getPreu();
        }

        return total;
    }

    public void addXapa(Xapa xapa){
        if (numXapes < xapes.length) {
            xapes[numXapes] = xapa;
            numXapes++;
        } else {System.out.println("Máximo de xapes alcanzado");}

    }
}
