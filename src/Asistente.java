public class Asistente extends Thread{
    private final int comprarAzucar = 100;
    private final int tiempoDeAzucar = 4;
    private Cocina cocina;
    private Thread jefe;

    public Asistente(Cocina cocina, Thread jefe){
        this.cocina = cocina;
        this.jefe = jefe;
    }

    public int getComprarAzucar() {
        return comprarAzucar;
    }

    public int getTiempoDeAzucar() {
        return tiempoDeAzucar;
    }

    @Override
    public void run() {
        while(!cocina.isInterruptorTerminado()){
            cocina.reponerAzucar(getComprarAzucar(), getTiempoDeAzucar());
        }
        System.out.println("Hostias, jefe, cabrón, despierta!!!");
        synchronized (jefe) {
            jefe.interrupt();
        }
    }
}
