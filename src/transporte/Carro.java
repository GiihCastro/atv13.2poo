package transporte;

public class Carro extends Veiculo {
    private int numeroPortas;
    private String tipoCombustivel;

    public Carro() {
        super();
    }

    public Carro(String marca, String modelo, int ano, int numeroPortas, String tipoCombustivel) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
        this.tipoCombustivel = tipoCombustivel;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public void ligar(String chave) {
        System.out.println("Carro ligado com a chave: " + chave);
    }

    public void ligar(boolean presenca) {
        if (presenca) {
            System.out.println("Carro ligado por botão de presença.");
        } else {
            System.out.println("Chave de presença não detectada.");
        }
    }

    public void ligar() {
        System.out.println("Tentando ligar o carro (método padrão).");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Detalhes do Carro: " + getMarca() + " " + getModelo() + " (" + getTipoCombustivel() + ")");
    }
}