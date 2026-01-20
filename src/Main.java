import br.com.dio.calc.Operation;

import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            var scanner = new Scanner(System.in);

           System.out.println("Escolha a operação: ");
           for (int i = 0; i < Operation.values().length; i++) {
               System.out.printf("%d = %s%n", i + 1, Operation.values()[i].getDescription());
           }


           var operationOption = scanner.nextInt();
           while (operationOption < 1 || operationOption > Operation.values().length ) {
               System.out.println("Opção invalida, tente novamente: ");
               operationOption = scanner.nextInt();
           }

           var selectedOperation = Operation.values()[operationOption - 1];

           System.out.println("Informe os números que serão usados separados por virgula (ex: 1,2,3,4)");
           var numbers = scanner.next();

           var numberArray = Arrays.stream(numbers.split(","))
                   .filter(s -> !s.isBlank())
                   .mapToLong(Long::parseLong)
                   .toArray();

           var result = selectedOperation.getOperationCallback().exec(numberArray);
           System.out.printf("O resultado da operação %s é %s%n " , selectedOperation.getDescription(), result);

    }
}