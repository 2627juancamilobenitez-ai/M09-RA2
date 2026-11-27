public class Administracio {
    
    private int num_poblacio_activa = 50;
    private Treballador[] poblacio_activa;

    public Administracio(){
        poblacio_activa = new Treballador[num_poblacio_activa];

        for(int i = 0; i < num_poblacio_activa; i++){
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000f, 20, 65);
        }

    }

    public void inicia(){

        for(int i = 0; i < num_poblacio_activa; i++){
            poblacio_activa[i].start();
        }

    }

    public void espera(){
        try{

            for(int i = 0; i < num_poblacio_activa; i++){
                poblacio_activa[i].join();
            }

        }catch(InterruptedException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public void mostraEstadistiques(){
        for(int i = 0; i < num_poblacio_activa; i++){
            System.out.println(poblacio_activa[i].getName() + " -> edat: " + poblacio_activa[i].getEdat() + " / total: " + poblacio_activa[i].getCobrat());
        }
    }    

    public static void main(String[] args) {
        
        Administracio admin = new Administracio();

        admin.inicia();
        admin.espera();
        admin.mostraEstadistiques();

    }
    

}
