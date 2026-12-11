import java.util.Random;

public class Filosof extends Thread{

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana = 0;
    private Random rnd = new Random();

    

    public Filosof(String nom){
        super(nom);
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }


    public void pensar(){

        System.out.println("Filòsof: " + this.getName() + " Pensant");

        int temps = rnd.nextInt(1001) + 1000;

        try{
            Thread.sleep(temps);

        }catch(InterruptedException e ){
            Thread.currentThread().interrupt();
        }
       
    }

    public void menjar(){

        if(!forquillaEsquerra.isEnUS()){
            
            forquillaEsquerra.setEnUS(true);

            if(!forquillaDreta.isEnUS()){

                forquillaDreta.setEnUS(true);
                
                System.out.println("Filòsof: " + this.getName() + " Menja");

                int temps = rnd.nextInt(1001) + 1000;

                try{
                    Thread.sleep(temps);
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                }

                forquillaEsquerra.setEnUS(false);
                forquillaDreta.setEnUS(false);
                
                this.gana = 0;

            } else {

                forquillaEsquerra.setEnUS(false);
                gana++;

                int temps = rnd.nextInt(501) + 500;

                try{
                    Thread.sleep(temps);
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                }
                

            }

        }else{

            gana++;

            int temps = rnd.nextInt(501) + 500;

            try{
                Thread.sleep(temps);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }

        }

    }

    @Override
    public void run(){
        while(!isInterrupted()){

            if(gana == 0){
                pensar();
            }

            if(!isInterrupted()){
                menjar();
            }
            

        }
    }
    
}
