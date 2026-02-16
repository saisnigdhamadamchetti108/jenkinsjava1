class Biggest {
    public static void main(String args[]) {

        if (args.length < 3) {
            System.out.println("Please provide three numbers.");
            return;
        }

        int n1 = Integer.parseInt(args[0]);
        int n2 = Integer.parseInt(args[1]);
        int n3 = Integer.parseInt(args[2]);

        int biggest = n1;

        if (n2 > biggest) {
            biggest = n2;
        }
        if (n3 > biggest) {
            biggest = n3;
        }

        System.out.println(biggest + " is biggest");
    }
}


