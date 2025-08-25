/* Exercicio 01 */

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner ler = new Scanner(System.in);
        
        int alunos = 10;
        int nota[] = new int [alunos];
        
        
        for ( int i = 0; i < alunos; i++){
            System.out.println("Digite a nota: " + (i + 1) );
            nota[i] = ler.nextInt();
        }
        
        int maior = nota[0];
        for (int i = 1; i < alunos; i++) {
            if (nota[i] > maior) {
            maior = nota[i];
            }
        }       
        System.out.println("O maior número é: " + maior);
        
    }
}

/* Exercicio 02 */

public class Main{
    public static void main(String[] args){
    
        int num[] = { 12,32,19,56,7,32,9,48,22,37 };
        
        for(int i = 0; i < 11; i++){
            if (num[i] % 2 == 0){
                System.out.println(num[i] + " esse numero é par");
            }
            
        }
    }
}

/* Exercicio 03 */

public class Main{
    public static void main(String[] args){
    
        int num[] = { 17,16,12,18,24,32,57,45,21,19};
        
        System.out.println("Essas idade são maiores ou igual a 18: ");
        
        for(int i = 0; i < 11; i++){
            if (num[i] >= 18){
                System.out.println(num[i]);
            }
        }
    }
}

/* Exercicio 04 */

public class Main{
    public static void main(String[] args){
    
        int num[] = { 7, 9, 8,9};
        
            double media = (num[0] + num[1] + num[2] + num[3]) / 4;
            System.out.printf("A media da sua nota é: %.2f", media);
    }
}
