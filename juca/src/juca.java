// Interface para os estados
interface State {
    void tick(juca juca);
    void onEnter(juca juca);
}

// Estado: Trabalhando
class WorkingState implements State {
    @Override
    public void tick(juca juca) {
        juca.hunger += 2;
        juca.fatigue += 5;
        System.out.println("Trabalhando...");
        System.out.println("Fome: " + juca.hunger);
        System.out.println("Cansaço: " + juca.fatigue);

        if (juca.fatigue > 50) {
            juca.setState(new SleepingState());
            System.out.println("Bateu um sono...");
        } else if (juca.hunger > 10) {
            juca.setState(new EatingState());
            System.out.println("Bateu uma fome...");
        }
    }

    @Override
    public void onEnter(juca juca) {
        System.out.println("Hora de ir para o trabalho!");
    }
}

// Estado: Comendo
class EatingState implements State {
    @Override
    public void tick(juca juca) {
        juca.hunger -= 5;
        juca.hunger = Math.max(juca.hunger, 0);

        System.out.println("Comendo...");
        System.out.println("Fome: " + juca.hunger);
        System.out.println("Cansaço: " + juca.fatigue);

        if (juca.hunger <= 0) {
            System.out.println("Ufa! Já estou cheio...");
            juca.setState(new WorkingState());
        }
    }

    @Override
    public void onEnter(juca juca) {
        System.out.println("Bateu uma fome...");
    }
}

// Estado: Dormindo
class SleepingState implements State {
    @Override
    public void tick(juca juca) {
        juca.hunger += 1;
        juca.fatigue -= 10;
        juca.fatigue = Math.max(juca.fatigue, 0);

        System.out.println("Dormindo...");
        System.out.println("Fome: " + juca.hunger);
        System.out.println("Cansaço: " + juca.fatigue);

        if (juca.fatigue <= 0) {
            if (juca.hunger > 10) {
                juca.setState(new EatingState());
            } else {
                juca.setState(new WorkingState());
            }
        }
    }

    @Override
    public void onEnter(juca juca) {
        System.out.println("Bateu um sono...");
    }
}

// Classe principal do agente
public class juca {
    State currentState;
    int hunger;
    int fatigue;

    public juca() {
        this.hunger = 0;
        this.fatigue = 0;
        setState(new WorkingState()); // estado inicial
    }

    public void setState(State newState) {
        this.currentState = newState;
        this.currentState.onEnter(this);
    }

    public void tick() {
        currentState.tick(this);
    }

    public static void main(String[] args) {
        juca juca = new juca();
        int tickCount = 1;

        while (true) { // loop infinito
            System.out.println("----- Tick " + (tickCount++) + " -----");
            juca.tick();

            try {
                Thread.sleep(2000); // pausa de 2 segundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
