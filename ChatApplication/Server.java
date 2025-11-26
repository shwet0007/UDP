package ChatApplication;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {
        try {
            DatagramSocket serverSocket = new DatagramSocket(9876);
            Scanner scanner = new Scanner(System.in);
            byte[] receiveData = new byte[1024];

            System.out.println("Server is running...");
            while (true) {
                DatagramPacket receivePacket =
                        new DatagramPacket(receiveData, receiveData.length);
                serverSocket.receive(receivePacket);

                String msg =
                        new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Client: " + msg);

                if (msg.equalsIgnoreCase("bye")) break;

                System.out.print("You (Server): ");
                String reply = scanner.nextLine();
                byte[] sendData = reply.getBytes();

                DatagramPacket sendPacket =
                        new DatagramPacket(sendData, sendData.length,
                                receivePacket.getAddress(), receivePacket.getPort());
                serverSocket.send(sendPacket);

                if (reply.equalsIgnoreCase("bye")) break;
            }
            serverSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}