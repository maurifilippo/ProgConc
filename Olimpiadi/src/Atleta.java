public class Atleta extends Thread{


    private long tempoiniziale;
    private long tempofinale;
    private boolean squali;

    public Atleta(String name){
        super(name);
    }


    @Override
    // vuoto perche arriva da un interfaccia
    public void run(){

        // mi serve per calcolare il tempo da questo punto fino a quando non lo ripeto
        tempoiniziale = System.currentTimeMillis();

        for (int i= 0; i<10; i++){
         System.out.println(getName() + ": Step" + (i+1) );
            try {
                sleep(300 + (int) (Math.random() * 500));
            } catch (InterruptedException e) {
                // si fa quando qualcuno mi interrompe

                squali=true;
                System.out.println(getName()+"ritirato / qualificato");
                break;
            }

        }

        tempofinale= System.currentTimeMillis();

    }


    public long risultatoGara(){
        return tempofinale - tempoiniziale;
    }

    public boolean getDisqualified() {
        return squali;
    }


}
