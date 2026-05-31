import java.util.Scanner;

import javax.security.sasl.SaslException;

public class main {
    public static void main(String[] args) {
    
     /// VARIAVEIS

     String nomeProduto;
     double protudo;
     double desconto;
     String pagamento;
     int vezes;
    

      ///FINAL
    
     Scanner ler = new Scanner(System.in);  
     
     /// nome do protudo
     System.out.print("Qual é o seu produto? ");
     nomeProduto = ler.nextLine();

      // O protudo e seu desconto
     System.out.print("Valor do protudo: "); /// se o produto for R$99,90
     protudo = ler.nextDouble(); 

     System.out.print("Valor do desconto: "); 
     desconto = ler.nextDouble();

     ler.nextLine(); // limpar enter
    
     double valorDesconto = protudo * desconto / 100;
     double preçoFinal = protudo - valorDesconto;
     
     System.out.printf ("Seu " + nomeProduto + " ficou R$%.2f%n", preçoFinal);
     
     // forma de pagamento
     System.out.print("Qual a forma de pagamento? (1= a vista ou 2= credito) ");
     pagamento = ler.nextLine();

     if (pagamento.equalsIgnoreCase("1")){
      
     System.out.print("pagamento a vísta");

     }
     else if (pagamento.equalsIgnoreCase("2")){

        System.out.print("Você escolheu crédito ");
        System.out.print("Quantas vezes quer parcelar? ");
        vezes = ler.nextInt();
        System.out.print ("Você escolheu parcelar em " + vezes + " vezes");
    }
     else{
        System.out.println("opção invalida");
     }
       
     


    }
}