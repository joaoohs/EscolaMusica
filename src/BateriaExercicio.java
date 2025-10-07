public class BateriaExercicio extends InstrumentoMusical {
    private  int numeroPecas;

    public BateriaExercicio(String nome, String material, int numeroPecas) {
        super(nome, material);
        this.numeroPecas = numeroPecas;
    }

    @Override
    public void tocar() {
        System.out.println("Marcando o ritmo da " + getNome() + " com " + this.getNumeroPecas() + " peças!");
        System.out.println("Boom! Tss! Boom! Tss! ");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensão das peles dos tambores.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("numero de peças " + getNumeroPecas());
    }
    public int getNumeroPecas() {return numeroPecas;}
}