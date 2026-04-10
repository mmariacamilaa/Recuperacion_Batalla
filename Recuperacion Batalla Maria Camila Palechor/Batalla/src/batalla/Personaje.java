package batalla;

import java.util.Random;

abstract class Personaje {
    private final String nombre;
    private int vida;
    private final int minDaño;
    private final int maxDaño;
    private final double probEvasion;
    private boolean saltarTurno = false;

    public Personaje(String nombre, int vida, int minDaño, int maxDaño, double probEvasion) {
        this.nombre = nombre;
        this.vida = vida;
        this.minDaño= minDaño;
        this.maxDaño = maxDaño;
        this.probEvasion = probEvasion;
    }

    public boolean evadir() {
        return Math.random() < probEvasion;
    }

    public int atacar() {
        Random rand = new Random();
        int daño = rand.nextInt(maxDaño - minDaño + 1) + minDaño;
        if (daño == maxDaño) {
            saltarTurno = true; 
        }
        return daño;
    }

    public void recibirDaño(int daño) {
        vida -= daño;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    
    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public boolean isSaltarTurno() {
        return saltarTurno;
    }

    public void setSaltarTurno(boolean saltarTurno) {
        this.saltarTurno = saltarTurno;
    }
}

class Deadpool extends Personaje {
    public Deadpool(int vida) {
        super("Deadpool", vida, 10, 100, 0.25);
    }
}

class Wolverine extends Personaje {
    public Wolverine(int vida) {
        super("Wolverine", vida, 10, 120, 0.20);
    }
}
