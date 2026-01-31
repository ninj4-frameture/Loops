class Main {
    // public method
    public static void main(String[] args) {
        // print a building
        System.out.println("Descending order using for loop");
        for (int i = 10; i >= 1; i--) {
            // print the numbers
            System.out.println(i);
        }
        // arrange the numbers in ascending order
        System.out.println("Ascending order using a while loop");
        int j = 1;
        // loop
        while (j <= 10) {
            System.out.println(j);
            // move to the next number
            j++;
        }
    }

}