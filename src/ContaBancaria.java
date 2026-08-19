public class ContaBancaria {

        private String titular;
        private double saldo;
        private double limite;

        public String getTitular() {
            return titular;
        }

        public void setTitular(String titular) {
            this.titular = titular;
        }

        public double getSaldo() {
            return saldo;
        }

        public double getLimite() {
            return limite;
        }

        public void setLimite(double limite) {
            this.limite = limite;
        }

        public ContaBancaria(String titular, double saldo, double limite) {
            this.titular = titular;
            this.saldo = saldo;
            this.limite = limite;
        }

        public ContaBancaria(String titular) {
            this.titular = titular;
            this.saldo = 0;
            this.limite = 200;
        }

        @Override
        public String toString() {
            return "ContaBancaria{" +
                    "titular='" + titular + '\'' +
                    ", saldo=" + saldo +
                    ", limite=" + limite +
                    '}';
        }

        public void depositar(double valor) {
            if (valor > 0) {

                saldo = saldo + valor;
                IO.println(" Seu Novo Saldo é: " + saldo);
            }
        }

        public void sacar(double valor) {
            if (valor <= saldo + limite) {
                saldo = saldo - valor;
                IO.println("Saldo Atual é:" + saldo);


            } else if (valor <= saldo + limite) {
                IO.println("Saque realizado com sucesso");

            } else
                IO.println("Saque invalido: limite insuficiente");
        }
    }



