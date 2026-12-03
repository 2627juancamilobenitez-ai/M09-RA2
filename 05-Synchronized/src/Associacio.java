public class Associacio {
    
    private int numSocis = 1000;
    private Soci[] socis = new Soci[numSocis];


    public Associacio(){
       Compte compte = Compte.getInstancia();
       for(int i = 0; i < numSocis; i++){
        socis [i] = new Soci(compte);
       }
    }

    public void iniciaCompteTempsSocis(){
        for(Soci membre : socis){
            membre.start();
        }
    }

    public void esperaPeriodeSocis(){
        try{
            for(Soci membre : socis){
                membre.join();
            }
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    public void mostraBalançComptes(){
        Compte compte = Compte.getInstancia();
        float saldo = compte.getSaldo();
        System.out.println("Saldo: " + saldo);
    }

    public static void main(String[] args) {
        Associacio associacio = new Associacio();

        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalançComptes();
    }

}
