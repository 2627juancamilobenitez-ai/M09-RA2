import java.util.ArrayList;
import java.util.List;

public class Esdeveniment{

    private List<Assistent> assistents;
    private int placesDisponibles;


    public Esdeveniment(int placesDisponibles){

        this.assistents = new ArrayList<>();
        this.placesDisponibles = placesDisponibles;
    }

    public synchronized void ferReserva(Assistent assistent){
        
        try{

            while(placesDisponibles == 0){
                wait();
            }

            assistents.add(assistent);
            --placesDisponibles;

        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }


    }

    public synchronized void cancelaReserva(Assistent assistent){
        if(assistents.contains(assistent)){
            assistents.remove(assistent);
            placesDisponibles++;
            notifyAll();
        }

     
    }    

}
