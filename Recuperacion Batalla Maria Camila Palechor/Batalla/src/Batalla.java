import java.util.Random;

public class Batalla {
    public static void main(String[] args) throws InterruptedException {
        Random rand = new Random();

        
        int vidaDeadpool = 500;
        int vidaWolverine = 500;

        boolean skipDeadpool = false;
        boolean skipWolverine = false;

        int turno = 1;

        while (vidaDeadpool > 0 && vidaWolverine > 0) {
            System.out.println("=== Turno " + turno + " ===");

            
            if (!skipDeadpool) {
                if (rand.nextDouble() > 0.25) { 
                    int daño = rand.nextInt(91) + 10; 
                    vidaWolverine -= daño;
                    System.out.println("Deadpool golpea a Wolverine con " + daño + " de daño.");
                    if (daño == 100) {
                        skipWolverine = true;
                        System.out.println("Wolverine debe regenerarse y pierde su proximo turno.");
                    }
                } else {
                    System.out.println("Wolverine esquiva el ataque de Deadpool.");
                }
            } else {
                System.out.println("Deadpool se salta este turno por regeneracion.");
                skipDeadpool = false;
            }

            if (vidaWolverine <= 0) break;

            
            if (!skipWolverine) {
                if (rand.nextDouble() > 0.20) { 
                    int daño = rand.nextInt(111) + 10; 
                    vidaDeadpool -= daño;
                    System.out.println("Wolverine golpea a Deadpool con " + daño + " de daño.");
                    if (daño == 120) {
                        skipDeadpool = true;
                        System.out.println("¡Golpe critico! Deadpool debe regenerarse y pierde su proximo turno.");
                    }
                } else {
                    System.out.println("Deadpool esquiva el ataque de Wolverine.");
                }
            } else {
                System.out.println("Wolverine se salta este turno por regeneracion.");
                skipWolverine = false;
            }

            System.out.println("Vida Deadpool: " + vidaDeadpool);
            System.out.println("Vida Wolverine: " + vidaWolverine);
            System.out.println();

            Thread.sleep(1000); 
            turno++;
        }

        
        if (vidaDeadpool <= 0 && vidaWolverine <= 0) {
            System.out.println("¡Empate! Ambos cayeron al mismo tiempo.");
        } else if (vidaDeadpool <= 0) {
            System.out.println("¡Wolverine gana la batalla!");
        } else {
            System.out.println("¡Deadpool gana la batalla!");
        }
    }
}
