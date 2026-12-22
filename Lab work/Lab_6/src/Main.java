import java.util.*;



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
        int num;

        System.out.println("Enter a number for fibnnonci series : ");
        num = sc.nextInt();

        for(int i = 0; i < num; i++){
            System.out.print(fibnnonci(i) + " ");
        }

    }

    public static int fibnnonci(int length){
        if(length < 0){
        throw new IllegalArgumentException("This number isnt valid for fibnnonci series : " + length);

    }
        if(length == 0){
        return 0;
    }

        if(length == 1){
            return 1;
        }
        return fibnnonci(length - 1) + fibnnonci(length - 2);




        // power of given number

        int base, exp;

        System.out.println("Enter base number  : ");
        base = sc.nextInt();

        System.out.println("Enter exponent number  : ");
        exp = sc.nextInt();

        System.out.println("Answer = " + power(base, exp));

    }
    public static int power(int base, int exp){
        if(exp == 0){
            return 1;
        }

        return base * power(base, exp-1);
    }
    */

        // string reverse

        String name;

        System.out.println("Enter a name for reverse : ");
        name = sc.nextLine();

        reverse(name, name.length() - 1);


    }

    public static int reverse(String name, int index) {

        if (index < 0) {
            return 0;
        }

        System.out.println(name.charAt(index));

        return reverse(name, index - 1);

    }
}

