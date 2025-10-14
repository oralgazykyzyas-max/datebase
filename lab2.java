import java.util.Scanner;

/*public class lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Бірінші санды енгізіңіз: ");
        int a = input.nextInt();
        System.out.print("Екінші санды енгізіңіз: ");
        int b = input.nextInt();

        if (a < b) {
            System.out.println("Минимум: " + a);
        } else {
            System.out.println("Минимум: " + b);
        }
    }
}*/




/*public class lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Сан енгізіңіз: ");
        int n = input.nextInt();

        if (n % 2 == 0) {
            System.out.println("Сан жұп");
        } else {
            System.out.println("Сан тақ");
        }
    }
}*/





/*public class lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("N санын енгізіңіз: ");
        int n = input.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Қосынды: " + sum);
    }
}*/





/*public class lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("N санын енгізіңіз: ");
        int n = input.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + (n * i));
        }
    }
}*/





/*public class lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("N санын енгізіңіз: ");
        int n = input.nextInt();
        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        System.out.println("Факториал: " + factorial);
    }
}*/






/*public class lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Жол енгізіңіз: ");
        String str = input.nextLine().toLowerCase();

        int count = 0;
        for (char c : str.toCharArray()) {
            if ("aeiouаеёиоуыэюяі".indexOf(c) != -1) {
                count++;
            }
        }

        System.out.println("Дауысты әріптер саны: " + count);
    }
}*/



/*public class lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Жол енгізіңіз: ");
        String str = input.nextLine();

        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Кері жол: " + reversed);
    }
}*/







