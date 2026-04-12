package PracticaEnClase.Carrera;

public class Race {
    private String RaceId;
    private Runner[] runners;
    private float[] times;
    private Boolean isFinals;
    private int numRunners;
    private float classificationTime;

    //CONSTRUCTORES

    public String getRaceId() {
        return RaceId;
    }

    public void setRaceId(String raceId) {
        RaceId = raceId;
    }

    public Runner[] getRunners() {
        return runners;
    }

    public void setRunners(Runner[] runners) {
        this.runners = runners;
    }

    public float[] getTimes() {
        return times;
    }

    public void setTimes(float[] times) {
        this.times = times;
    }

    public Boolean getFinals() {
        return isFinals;
    }

    public void setFinals(Boolean finals) {
        isFinals = finals;
    }

    public int getNumRunners() {
        return numRunners;
    }

    public void setNumRunners(int numRunners) {
        this.numRunners = numRunners;
    }

    public float getClassificationTime() {
        return classificationTime;
    }

    public void setClassificationTime(float classificationTime) {
        this.classificationTime = classificationTime;
    }

    public void addRunner(Runner runner) {
        if (numRunners < runners.length) {
            runners[numRunners] = runner;
            numRunners++;
        } else {
            System.out.println("Máximo de runners en una carrera alcanzado");
        }
    }

    public void AddtimeToRunner(Runner runner, float time) {
        for (int i = 0; i <= numRunners; i++) {
            if (runners[i] == runner) {
                times[i] = time;
                break;
            }
        }
    }

    public float bestTime() {
        float x = 0;
        for (int i = 0; i <= numRunners; i++) {
            if (times[i] < x) {
                x = times[i];
            }
        }
        return x;
    }

    public String bestRunner() {
        String x = null;
        float minTiempo = Float.MAX_VALUE;
        for (int i = 0; i <= numRunners; i++) {
            if (times[i] < minTiempo) {
                minTiempo = times[i];
                x = runners[i].getName();
            }
        }
        return x;
    }

    public float averageTimes() {
        if (numRunners == 0) {
            return 0;
        } else {
            float x = 0;
            for (int i = 0; i <= numRunners; i++) {
                x = x + times[i];
            }

            return x / numRunners;
        }
    }

    public float diferenceBestFromWorst() {
        float worsTime = Float.MIN_VALUE;
        float besTime = Float.MAX_VALUE;
        for (int i = 0; i <= numRunners; i++) {
            if (times[i] > worsTime) {
                worsTime = times[i];
                if (times[i] < besTime) {
                    besTime = times[i];
                }
            }
        }
        return worsTime - besTime;
    }
}
