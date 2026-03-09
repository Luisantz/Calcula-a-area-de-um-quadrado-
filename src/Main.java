
void main() {
    var scanner = new Scanner(System.in);

    //Solicita o tamanho do lado:
    System.out.println("Digite o tamanho do lado do quadrado:");
    double Lado = scanner.nextDouble();

    // Calcula a area total e exibe o resultado:
    double Area = Lado * Lado;
    System.out.printf("A area deste quadrado é: %s \n", Area);

}

