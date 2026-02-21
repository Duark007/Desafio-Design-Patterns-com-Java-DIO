// 1. A Strategy: Interface que define o contrato para todos os cálculos
interface FreteStrategy {
    double calcular(double peso);
    String getDescricao();
}

// 2. Implementações Concretas (As Estratégias)
class FreteExpresso implements FreteStrategy {
    @Override
    public double calcular(double peso) {
        return (peso * 5.0) + 20.0; // R$ 5,00 por kg + taxa fixa
    }

    @Override
    public String getDescricao() { return "Sedex (Expresso)"; }
}

class FretePadrao implements FreteStrategy {
    @Override
    public double calcular(double peso) {
        return (peso * 2.5) + 10.0; // R$ 2,50 por kg + taxa fixa
    }

    @Override
    public String getDescricao() { return "PAC (Padrão)"; }
}

class FreteInternacional implements FreteStrategy {
    @Override
    public double calcular(double peso) {
        return (peso * 15.0) + 150.0; // Taxa de importação pesada
    }

    @Override
    public String getDescricao() { return "DHL (Internacional)"; }
}

// 3. O Contexto: Quem utiliza a estratégia
class CalculadoraFrete {
    private FreteStrategy estrategia;

    // Permite trocar a estratégia em tempo de execução
    public void setEstrategia(FreteStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void realizarCalculo(double peso) {
        if (estrategia == null) {
            System.err.println("Erro: Nenhuma transportadora selecionada!");
            return;
        }
        double valor = estrategia.calcular(peso);
        System.out.printf("Logística: %s | Peso: %.2fkg | Total: R$ %.2f%n",
                estrategia.getDescricao(), peso, valor);
    }
}

// 4. Classe Principal para Testar (Simulando a execução)
public class SistemaLogisticoApp {
    public static void main(String[] args) {
        CalculadoraFrete calculadora = new CalculadoraFrete();
        double pesoPacote = 12.5;

        System.out.println("--- Simulação de Cotação de Frete ---");

        // Simula o usuário escolhendo no Dropdown do site
        calculadora.setEstrategia(new FretePadrao());
        calculadora.realizarCalculo(pesoPacote);

        calculadora.setEstrategia(new FreteExpresso());
        calculadora.realizarCalculo(pesoPacote);

        calculadora.setEstrategia(new FreteInternacional());
        calculadora.realizarCalculo(pesoPacote);
    }
}