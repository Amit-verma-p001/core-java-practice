package projects;

public class Loader {

    public static void main(String[] args) throws Exception {

        char[] spinner = {'|', '/', '-', '\\'};

        for (int i = 0; i < 50; i++) {

            System.out.print("\rLoading " + spinner[i % 4]);

            Thread.sleep(100);
        }

        System.out.print("\rDone ✅");
    }
}