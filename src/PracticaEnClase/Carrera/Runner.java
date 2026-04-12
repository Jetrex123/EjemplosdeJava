package PracticaEnClase.Carrera;

public class Runner {

         private String name;
         private String team;
         private String[] raceIDs;
         private float[] times;
         private int numRaces;
         private Boolean professional;

    public Runner(String name){
        this.name = name; this.team = " ";this.raceIDs = new String[5];this.times = new float[5];this. numRaces = 0;this.professional = false;
    }
    public Runner(String name, String team, Boolean professional){
        this.name = name; this.team = " ";this.raceIDs = new String[5];this.times = new float[5];this. numRaces = 0;this.professional = false;
    }

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getTeam() {return team;}
    public void setTeam(String team) {this.team = team;}

    public String[] getRaceIDs() {return raceIDs;}
    public void setRaceIDs(String[] raceIDs) {this.raceIDs = raceIDs;}

    public float[] getTimes() {return times;}
    public void setTimes(float[] times) {this.times = times;}

    public int getNumRaces() {return numRaces;}
    public void setNumRaces(int numRaces) {this.numRaces = numRaces;}

    public Boolean getProfessional() {return professional;}
    public void setProfessional(Boolean professional) {this.professional = professional;}


    public void addRace(String raceIDs){
        if (numRaces<5){
            this.raceIDs[numRaces] = raceIDs;
                    numRaces++;
        }
        else{
            System.out.println("Máximo de carreras alcanzado");
        }
    }
    public void addTime(float time){
        if (numRaces<=5){
            this.times[numRaces-1] = time;
        }
        else{
            System.out.println("Máximo de carreras agotado");
        }
    }
    public float bestTime(){
        float x=0;
        for (int i=0; i<=numRaces;i++){
            if (times[i]< x){
                x = times[i];
            }
        }
        return x;
    }
    public float averageTimes() {
        if (numRaces == 0) {
            return 0;
        } else {
            float x = 0;
            for (int i = 0; i <= numRaces; i++) {
                x = x + times[i];
            }

            return x / numRaces;
        }
    }
    public String bestRace(){
            float x=0;
            String bestRaces=null;
            for (int i=0; i<=numRaces;i++) {
                if (times[i] < x) {
                    bestRaces = raceIDs[i];
                }
            }
        return bestRaces;
    }
}
