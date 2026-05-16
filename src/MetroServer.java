import java.io.*;
import java.net.*;
import java.util.HashMap;

public class MetroServer {

    private static final int PORT = 5000;
    private static HashMap<String, MetroCard> cards = new HashMap<>();

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server started on port " + PORT);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");

                new ClientHandler(socket).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static class ClientHandler extends Thread {

        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));

                    PrintWriter out = new PrintWriter(
                            socket.getOutputStream(), true)
            ) {
                String request;

                while ((request = in.readLine()) != null) {
                    String[] parts = request.split(" ");
                    String command = parts[0];

                    switch (command) {
                        case "CREATE":
                            String id = parts[1];
                            String name = parts[2];

                            if (!cards.containsKey(id)) {
                                cards.put(id, new MetroCard(id, name));
                                out.println("Card created");
                            } else {
                                out.println("Card already exists");
                            }
                            break;

                        case "INFO":
                            id = parts[1];

                            MetroCard infoCard = cards.get(id);

                            if (infoCard != null) {
                                out.println(infoCard);
                            } else {
                                out.println("Card not found");
                            }
                            break;

                        case "TOPUP":
                            id = parts[1];
                            double amount = Double.parseDouble(parts[2]);

                            MetroCard topupCard = cards.get(id);

                            if (topupCard != null) {
                                topupCard.topUp(amount);
                                out.println("Balance updated: " + topupCard.getBalance());
                            } else {
                                out.println("Card not found");
                            }
                            break;

                        case "PAY":
                            id = parts[1];
                            amount = Double.parseDouble(parts[2]);

                            MetroCard payCard = cards.get(id);

                            if (payCard != null) {
                                if (payCard.payFare(amount)) {
                                    out.println("Payment successful. Balance: " + payCard.getBalance());
                                } else {
                                    out.println("Not enough money");
                                }
                            } else {
                                out.println("Card not found");
                            }
                            break;

                        case "BALANCE":
                            id = parts[1];

                            MetroCard balanceCard = cards.get(id);

                            if (balanceCard != null) {
                                out.println("Balance: " + balanceCard.getBalance());
                            } else {
                                out.println("Card not found");
                            }
                            break;

                        default:
                            out.println("Unknown command");
                    }
                }

            } catch (IOException e) {
                System.out.println("Client disconnected");
            }
        }
    }
}