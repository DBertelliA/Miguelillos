public class Jefe extends Thread {
    private int tiempoDormido = 1000000000;
    private Cocina cocina;

    public Jefe(Cocina cocina){
        this.cocina = cocina;
    }

    @Override
    public void run() {
        System.out.println("Jefe: ZZZZZzzz....");
        StringBuilder sb = new StringBuilder();

        try {
            Thread.sleep(tiempoDormido * 1000L);
            System.out.println("...eeh?");
            cocina.setInterruptorTerminado(true);

            sb.append("\n-----Jefe-----\n")
                    .append("Hostias, que me toca llevar la mierda esa.\n")
                    .append("Acabo de contar: ").append(cocina.getContadorMiguelillos()).append(" miguelillos, pa la feria")
                    .append("\n--------------\n");
            System.out.println(sb.toString());
        } catch (InterruptedException e) {
            System.err.println("--Espero que vaya bien--");

            sb.append("\n-----Jefe-----\n")
                    .append("Hostias, que me toca llevar la mierda esa.\n")
                    .append("Acabo de contar: ").append(cocina.getContadorMiguelillos()).append(" miguelillos\n")
                    .append("\n enga, pa la feria")
              .append("\n--------------\n");
            System.out.println(sb.toString());

        }
    }
}
