package aula2poo;

public class Produto {

    public class formularioProduto {
        private String codigo;
        private String nome;
        private double peso;
        private double precoDeCusto;
        private double precoDeVenda;

        public void calcularPrecoDeVenda(){
            precoDeVenda = precoDeCusto * 1.3;
        }

        @Override
        public String toString() {
            return "formularioProduto{" +
                    "codigo='" + codigo + '\'' +
                    ", nome='" + nome + '\'' +
                    ", peso=" + peso +
                    ", precoDeCusto=" + precoDeCusto +
                    ", precoDeVenda=" + precoDeVenda +
                    '}';
        }
    }
}
