public class Main {
    public static void main(String[] args) {
        try {
            Cocina cocina = new Cocina();
            Jefe jefe = new Jefe(cocina);

            Thread thJefe = new Thread(jefe);
            Thread thAsistente = new Thread(new Asistente(cocina, thJefe));

            Thread[] listaH = new Thread[7];

            thJefe.start();
            thAsistente.start();

            for (int i = 0; i < 7; i++) {
                Thread thP = new Thread(new Pastelero("Empleado " + i, cocina));
                listaH[i] = thP;
                thP.start();
            }


            for (Thread th : listaH) {
                th.join();
            }
            thAsistente.join();
            thJefe.join();
        }catch (InterruptedException e){
            System.err.println(e);
        }

    }
}