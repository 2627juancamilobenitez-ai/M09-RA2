import java.util.Random;


public class Treballador extends Thread{
    
    private float sou_anual_brut;
    private int edat_inici_treball;
    private int edat_fi_treball;
    private int edat_actual = 0;
    private float cobrat = 0.0f;

    private Random rnd;


    public Treballador(String nom, float sou_anual_brut, int edat_inici_treball, int edat_fi_treball){
        super(nom);
        this.sou_anual_brut = sou_anual_brut;
        this.edat_inici_treball = edat_inici_treball;
        this.edat_fi_treball = edat_fi_treball;
        rnd = new Random();
    }

    public void cobra(){
        float souMes = this.sou_anual_brut / 12.0f;

        cobrat += souMes;
    }

    public void pagaImpostos(){
        float souMes = this.sou_anual_brut /12.0f;
        
        float impostos = souMes * 0.24f;

        cobrat -= impostos;

    }

    @Override 
    public void run(){
        for(int i = edat_inici_treball; i <= edat_fi_treball; i++){
            edat_actual = i;

            for(int j = 0; j < 12; j++){
                cobra();
                pagaImpostos();
            }

        }
    }

    public int getEdat() {
        return edat_actual;
    }

    public float getCobrat() {
        return cobrat;
    }



    
}
