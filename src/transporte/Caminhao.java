package transporte;

public class Caminhao extends Veiculo {
    private double capacidadeCargaKg;
    private int numeroEixos;

    public Caminhao() {
        super();
    }

    public Caminhao(String marca, String modelo, int ano, double capacidadeCargaKg, int numeroEixos) {
        super(marca, modelo, ano);
        this.capacidadeCargaKg = capacidadeCargaKg;
        this.numeroEixos = numeroEixos;
    }

    public double getCapacidadeCargaKg() {
        return capacidadeCargaKg;
    }

    public void setCapacidadeCargaKg(double capacidadeCargaKg) {
        this.capacidadeCargaKg = capacidadeCargaKg;
    }

    public int getNumeroEixos() {
        return numeroEixos;
    }

    public void setNumeroEixos(int numeroEixos) {
        this.numeroEixos = numeroEixos;
    }

    public void carregar(double pesoEmKg) {
        System.out.printf("Carregando caminhão com %.2f kg.\n", pesoEmKg);
    }

    public void carregar(String tipoDeCarga, double pesoEmKg) {
        System.out.printf("Carregando %s com peso de %.2f kg.\n", tipoDeCarga, pesoEmKg);
    }

    public void carregar(double pesoEmKg, String destino) {
        System.out.printf("Carregando %.2f kg com destino para %s.\n", pesoEmKg, destino);
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Detalhes do Caminhão: " + getMarca() + " " + getModelo() + " | Carga: " + this.capacidadeCargaKg + "kg");
    }
}