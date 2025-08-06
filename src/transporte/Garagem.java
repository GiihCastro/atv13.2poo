package transporte;

public class Garagem {
    public static void main(String[] args) {
        Carro meuCarro = new Carro("Toyota", "Corolla", 2024, 4, "Híbrido Flex");
        Caminhao meuCaminhao = new Caminhao("Volvo", "FH 540", 2022, 29000.0, 6);

        System.out.println("--- Operações com o Carro ---");
        System.out.println("Marca: " + meuCarro.getMarca());
        System.out.println("Modelo: " + meuCarro.getModelo());
        meuCarro.ligar();
        meuCarro.ligar("Chave codificada");
        meuCarro.ligar(true);
        meuCarro.exibirInformacoes();

        System.out.println("\n--- Operações com o Caminhão ---");
        System.out.println("Marca: " + meuCaminhao.getMarca());
        System.out.println("Número de Eixos: " + meuCaminhao.getNumeroEixos());
        meuCaminhao.carregar(15000.50);
        meuCaminhao.carregar("Grãos de soja", 22300.75);
        meuCaminhao.carregar(18000.0, "Porto de Santos");
        meuCaminhao.exibirInformacoes();
    }
}