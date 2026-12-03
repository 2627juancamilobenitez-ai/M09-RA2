import java.util.Random;

public class Soci extends Thread{
    
    private Compte compte;
    private float aportacio = 10f;
    private int esperaMax = 100;
    private Random rnd;
    private int maxAnys = 10;


    public Soci (Compte compte){
        this.compte = compte;
        rnd = new Random();
    }

    public Compte getCompte(){
        return compte;
    }

    @Override
    public void run() {
        try{    
            for(int i = 0; i < maxAnys * 12; i++){
                
                if(i % 2 == 0){
                    compte.ingresar(aportacio);
                }else{
                compte.retirar(aportacio);
                }

                Thread.sleep(rnd.nextInt(esperaMax));
            }
        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
