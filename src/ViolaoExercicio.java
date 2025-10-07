public class ViolaoExercicio extends InstrumentoMusical {
    private int numeroCordas;

    public ViolaoExercicio(String nome, String material, int numeroCordas) {
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando o violão " + getNome() + " com " + numeroCordas + " cordas.");
        System.out.println("Strum! pim!");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensão das " + numeroCordas + " cordas.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de cordas: " + numeroCordas);
    }


    public int getNumeroCordas() { return numeroCordas; }
}