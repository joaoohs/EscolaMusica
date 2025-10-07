public class InstrumentoMusical {
    protected String nome;
    protected String material;


    public InstrumentoMusical(String nome, String material) {
        this.nome = nome;
        this.material = material;
    }


    public String getNome() { return nome; }
    public String getMaterial() { return material; }


    public void tocar() {
        System.out.println(getNome() + " está sendo tocado.");
    }


    public void afinar() {
        System.out.println("Afinando o instrumento: " + getNome());
    }


    public void mostrarInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.println("Material: " + getMaterial());
    }
}