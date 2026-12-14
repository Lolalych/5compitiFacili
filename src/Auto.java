public class Auto extends Veicolo {
    protected int porte;
    public Auto(String marca, int porte){
        super(marca);
        this.porte = porte;
    }
    @Override
    public void describe(){
        System.out.printf("\nAuto marca: %s con %d porte\n", marca, porte);
    }

}
