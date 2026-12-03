
public class Compte {

    private float saldo = 0.0f;
    private static Compte instancia;
  
    private Compte(){

    }

    public static synchronized  Compte getInstancia(){
        if(instancia == null){
            instancia = new Compte();
        }

        return instancia;
    }

    public synchronized  float getSaldo() {
        return saldo;
    }

    public synchronized  void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public synchronized void ingresar(float quantitat){

        if(quantitat <= 0){
            System.out.println("No es posible ingresar cantidades negativas");
            return;
        }

        this.saldo += quantitat;
    }

    public synchronized void retirar(float quantitat){

        if(quantitat <= 0){
            System.out.println("No es posbile retirar");
            return;
        }

        if(quantitat > saldo){
            System.out.println("No hay fondos suficientes");
            return;
        }

        this.saldo -= quantitat;


    }


}
