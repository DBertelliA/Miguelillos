import java.util.Random;

public class Cocina {
    Random random = new Random();

    private int depositoAguaCap = 1000;
    private int depositoHarinaCap = 1000;
    private int depositoAzucarCap = 200;

    //Agua
    private final int aguaMiguelMin = 50;
    private final int aguaMiguelMax = 80;

    //Harina
    private final int harinaMiguelMin = 70;
    private final int harinaMiguelMax = 90;

    //Azucar
    private final int azucarMiguelMin = 15;
    private final int azucarMiguelMax = 30;

    //TiempoHacerMiguel
    private final int hacerMiguelMin = 1;
    private final int hacerMiguelMax = 3;

    //Interruptor
    private boolean interruptorTerminado = false;

    //MiguellesHechos
    private int contadorMiguelillos = 0;

    public Cocina() {
    }

    public boolean isInterruptorTerminado() {
        return interruptorTerminado;
    }

    public void setInterruptorTerminado(boolean interruptorTerminado) {
        this.interruptorTerminado = interruptorTerminado;
    }

    public int getDepositoAguaCap() {
        return depositoAguaCap;
    }

    public void setDepositoAguaCap(int depositoAguaCap) {
        this.depositoAguaCap = depositoAguaCap;
    }

    public int getDepositoHarinaCap() {
        return depositoHarinaCap;
    }

    public void setDepositoHarinaCap(int depositoHarinaCap) {
        this.depositoHarinaCap = depositoHarinaCap;
    }

    public int getDepositoAzucarCap() {
        return depositoAzucarCap;
    }

    public void setDepositoAzucarCap(int depositoAzucarCap) {
        this.depositoAzucarCap = depositoAzucarCap;
    }

    public int getAguaMiguelMin() {
        return aguaMiguelMin;
    }

    public int getAguaMiguelMax() {
        return aguaMiguelMax;
    }

    public int getHarinaMiguelMin() {
        return harinaMiguelMin;
    }

    public int getHarinaMiguelMax() {
        return harinaMiguelMax;
    }

    public int getAzucarMiguelMin() {
        return azucarMiguelMin;
    }

    public int getAzucarMiguelMax() {
        return azucarMiguelMax;
    }

    public int getHacerMiguelMin() {
        return hacerMiguelMin;
    }

    public int getHacerMiguelMax() {
        return hacerMiguelMax;
    }

    public int getContadorMiguelillos() {
        return contadorMiguelillos;
    }

    public void setContadorMiguelillos(int contadorMiguelillos) {
        this.contadorMiguelillos = contadorMiguelillos;
    }
    final Object bloqueoAgua = new Object();
    final Object bloqueoHarina = new Object();


    final Object bloqueoAzucar = new Object();

    //Necesitamos pa reponer, esto lo cogerá el asistente
    public void reponerAzucar(int cantidad, int cantidadAEsperar){
        try {
            Thread.sleep(5 * 1000L);
            synchronized (bloqueoAzucar){
                if(!isInterruptorTerminado()) {
                    System.out.println("-----------Holii!! relleno en camino----------");
                    Thread.sleep(cantidadAEsperar * 1000L);
                    setDepositoAzucarCap(getDepositoAzucarCap() + cantidad);
                    System.out.println("**Ya rellené, buen dia!**");
                    Thread.sleep(1000);
                    bloqueoAzucar.notifyAll();
                }else {
                    System.out.println("GET OUT!!!!!");
                }
            }
        } catch (InterruptedException e) {
            System.err.println(e);
        }
    }

    //Luego la logica aqui
    public void hacerMiguelillo(){
        try {
            synchronized (bloqueoAgua) {
                synchronized (bloqueoHarina) {
                    synchronized (bloqueoAzucar) {
                        //Preseteando las cantidades
                        int cantidadAgua = random.nextInt(getAguaMiguelMin(),getAguaMiguelMax());
                        int cantidadHarina = random.nextInt(getHarinaMiguelMin(),getHarinaMiguelMax());
                        int cantidadAzucar = random.nextInt(getAzucarMiguelMin(),getAzucarMiguelMax());

                        //Hacer Miguel
                        int tiempoDeEsperaMiguel = random.nextInt(getHacerMiguelMin(),getHacerMiguelMax());

                        while (getDepositoAzucarCap() == 0) {
                            System.out.println("Damn, sin azucar, a esperar");
                            bloqueoAzucar.wait();
                        }

                        if ((getDepositoAguaCap() <= 0 || getDepositoHarinaCap() <= 0)) {
                            System.out.println("!!!Ya no hay ni agua y/o harina, me voy!!!");
                            setInterruptorTerminado(true);
                            return;
                        }

                        System.out.println("?¿?¿-Voy a hacer el miguelillo que pa eso me pagan-?¿?¿");

                        Thread.sleep(tiempoDeEsperaMiguel *1000L);
                        //Restar agua
                        if(!(getDepositoAguaCap()-cantidadAgua<=0)) {
                            setDepositoAguaCap(getDepositoAguaCap() - cantidadAgua);
                        }else {
                            System.out.println("?¿?¿Joder no me queda agua, usaré esto que queda?¿?¿");
                            setDepositoAguaCap(0);
                        }
                        //Restar Harina
                        if(!(getDepositoHarinaCap()-cantidadHarina <= 0)) {
                            setDepositoHarinaCap(getDepositoHarinaCap() - cantidadHarina);
                        }else{
                            System.out.println("?¿?¿Joder no me queda harina, usaré esta");
                            setDepositoHarinaCap(0);
                        }
                        //Restar azucar
                        if(!(getDepositoAzucarCap()-cantidadAzucar <= 0)) {
                            setDepositoAzucarCap(getDepositoAzucarCap() - cantidadAzucar);
                        }else {
                            System.out.println("?¿?¿Joder no me queda azucar, usaré esta");
                            setDepositoAzucarCap(0);
                        }
                        System.out.println("?¿?¿-Joder, ya lo hice-?¿?¿");

                        //Aumento del miguelillo
                        setContadorMiguelillos(getContadorMiguelillos()+1);
                        characts();

                    }
                }
            }
        } catch (InterruptedException e) {
            System.err.println(e);
        }
    }

    private void characts(){
        StringBuilder sb = new StringBuilder();

        sb.append("\n----------Caracteristicas----------\n")
                .append("Agua: ").append(getDepositoAguaCap())
                .append("\nHarina: ").append(getDepositoHarinaCap())
                .append("\nAzucar: ").append(getDepositoAzucarCap())
          .append("\n-------------------------------------\n");

        System.out.println(sb.toString());
    }
}
