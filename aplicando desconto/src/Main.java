class desconto {
    static void main(String[] args) {
        double valorOriginal = 150.00;

        double percentualDesconto = 10.0;
        double desconto = (percentualDesconto / 100) * valorOriginal;
        double valorFinal = valorOriginal - desconto;

        System.out.println("valor original: " + valorOriginal);
        System.out.println("desconto de: " + desconto);
        System.out.println("valor final com desconto: " + valorFinal);
    }
}