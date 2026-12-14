public class Veicolo {
    protected String marca;
    public Veicolo (String marca){
        this.marca = marca;
    }
    public String getMarca(){
        return marca;
    }
    public void describe(){
        System.out.println("Veicolo marca:" + marca);
    }
}
