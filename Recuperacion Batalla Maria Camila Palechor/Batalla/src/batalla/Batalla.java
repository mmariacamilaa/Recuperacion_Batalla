package batalla;


public class Batalla {
    public static void main(String[] args) throws InterruptedException {
        Deadpool dp = new Deadpool(500);
        Wolverine wl = new Wolverine(500);

        int turno = 1;
        while (dp.estaVivo() && wl.estaVivo()) {
            System.out.println("Turno " + turno);

            
            if (!dp.isSaltarTurno()) {
                if (!wl.evadir()) {
                    int daño = dp.atacar();
                    wl.recibirDaño(daño);
                    System.out.println(dp.getNombre() + " golpea con " + daño + " de daño.");
                } else {
                    System.out.println(wl.getNombre() + " esquiva el ataque.");
                }
            } else {
                System.out.println(dp.getNombre() + " pierde su turno por regeneracion.");
                dp.setSaltarTurno(false);
            }

            
            if (wl.estaVivo()) {
                if (!wl.isSaltarTurno()) {
                    if (!dp.evadir()) {
                        int daño = wl.atacar();
                        dp.recibirDaño(daño);
                        System.out.println(wl.getNombre() + " golpea con " + daño + " de daño.");
                    } else {
                        System.out.println(dp.getNombre() + " esquiva el ataque.");
                    }
                } else {
                    System.out.println(wl.getNombre() + " pierde su turno por regeneracion.");
                    wl.setSaltarTurno(false);
                }
            }

            System.out.println("Vida de Deadpool: " + dp.getVida());
            System.out.println("Vida de Wolverine: " + wl.getVida());
            System.out.println("----------------------------");

            turno++;
            Thread.sleep(1000);
        }

        if (dp.estaVivo()) {
            System.out.println("¡Deadpool gana la batalla!");
        } else {
            System.out.println("¡Wolverine gana la batalla!");
        }
    }
}

