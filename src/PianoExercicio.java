public class PianoExercicio extends InstrumentoMusical {
    private int numeroTeclas;

    public PianoExercicio(String nome, String material, int numeroTeclas) {
        super(nome, material);
        this.numeroTeclas = numeroTeclas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando o piano " + getNome() + " com suas " + numeroTeclas + " teclas.");
        System.out.println("Notas profundas e brilhantes ecoam pela sala.");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Verificando a regulagem e a afinação das cordas internas do piano.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de teclas: " + numeroTeclas);
    }

    public int getNumeroTeclas() { return numeroTeclas; }
}