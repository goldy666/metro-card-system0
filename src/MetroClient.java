import java.io.*;
import java.net.*;
import java.util.Scanner;

public class MetroClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        try (
                Socket socket = new Socket(HOST, PORT);

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connected to server");

            while (true) {
                System.out.println();
                System.out.println("Commands:");
                System.out.println("CREATE id name");
                System.out.println("INFO id");
                System.out.println("TOPUP id amount");
                System.out.println("PAY id amount");
                System.out.println("BALANCE id");
                System.out.println("EXIT");

                System.out.print("Enter command: ");
                String command = scanner.nextLine();

                if (command.equalsIgnoreCase("EXIT")) {
                    break;
                }

                out.println(command);

                String response = in.readLine();
                System.out.println("Server: " + response);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}