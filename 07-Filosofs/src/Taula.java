public class Taula {
    
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numComensals){
        comensals = new Filosof[numComensals];
        forquilles = new Forquilla[numComensals];

        for(int i = 0; i < forquilles.length; i++){
            forquilles[i] = new Forquilla(i);
        }

        for(int i = 0; i < comensals.length; i++){
            comensals[i] = new Filosof("fil" + i);

            comensals[i].setForquillaEsquerra(forquilles[i]);

            comensals[i].setForquillaDreta(forquilles[(i + 1) % forquilles.length]);

        }
        

    }

    public void cridarATaula(){

        for(Filosof filo : comensals){
            filo.start();
        }

    }

    public void showTaula(){

        for(Filosof filo: comensals){
            System.out.println("Comensal:" + filo.getName() + " esq:" + filo.getForquillaEsquerra().getNumero() + " dret:" + filo.getForquillaDreta().getNumero());
        }

    }

    public static void main(String[] args) {
        
        Taula taula = new Taula(4);

        taula.showTaula();

        taula.cridarATaula();

    }


}
