//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        System.out.println("=== FOR SIMPLES ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteração: " + i);
        }

        System.out.println("\n=== IF / ELSE IF / ELSE ===");
        for (int i = 1; i <= 5; i++) {
            if (i == 1) {
                System.out.println(i + " → Primeiro!");
            } else if (i == 5) {
                System.out.println(i + " → Último!");
            } else {
                System.out.println(i + " → Meio");
            }
        }

        System.out.println("\n=== SWITCH ===");
        for (int i = 1; i <= 5; i++) {
            switch (i) {
                case 1: System.out.println(i + " → Um");    break;
                case 2: System.out.println(i + " → Dois");  break;
                case 3: System.out.println(i + " → Três");  break;
                case 4: System.out.println(i + " → Quatro"); break;
                case 5: System.out.println(i + " → Cinco"); break;
            }
        }

        System.out.println("\n=== BREAK e CONTINUE ===");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println(i + " → Pulado (continue)");
                continue;
            }
            if (i == 5) {
                System.out.println(i + " → Parou aqui (break)");
                break;
            }
            System.out.println(i + " → Normal");
        }

        System.out.println("\n=== WHILE dentro do FOR ===");
        for (int i = 1; i <= 3; i++) {
            int j = 1;
            while (j <= 2) {
                System.out.println("  for i=" + i + " | while j=" + j);
                j++;
            }
        }

        System.out.println("\n=== TERNÁRIO ===");
        for (int i = 1; i <= 5; i++) {
            String parOuImpar = (i % 2 == 0) ? "Par" : "Ímpar";
            System.out.println(i + " → " + parOuImpar);
        }
    }
}