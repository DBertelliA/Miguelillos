public class Pastelero extends Thread{
    private final String nombre;
    private final Cocina cocina;

    public Pastelero(String nombre, Cocina cocina){
        this.nombre = nombre;
        this.cocina = cocina;
    }

    @Override
    public void run() {
        StringBuilder sb = new StringBuilder();

        while (!cocina.isInterruptorTerminado()){
            cocina.hacerMiguelillo();
        }

        sb.append("\n----Pastelero----\n")
                .append("Me llamo: ").append(nombre)
                .append("\n Y ya he terminado")
          .append("\n-----------------\n");

        System.out.println(sb.toString());
    }
}
