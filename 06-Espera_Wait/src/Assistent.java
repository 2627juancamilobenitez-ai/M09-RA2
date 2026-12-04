public class Assistent extends Thread {
    
    private Esdeveniment esdeveniment;

    public Assistent(Esdeveniment esdeveniment, String nom){
        super(nom);
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {
        while(true){
            if(Math.random() < 0.5f){

                esdeveniment.ferReserva(this);

            }else{

                esdeveniment.cancelaReserva(this);

            }

            long temps = (long)(Math.random() * 1000);

            try{
                Thread.sleep(temps);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }

        }
    }

    
}
