package ChatApplication;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");
            Scanner scanner = new Scanner(System.in);
            byte[] receiveData = new byte[1024];

            while (true) {
                System.out.print("You (Client): ");
                String message = scanner.nextLine();
                byte[] sendData = message.getBytes();

                DatagramPacket sendPacket =
                        new DatagramPacket(sendData, sendData.length, serverAddress, 9876);
                clientSocket.send(sendPacket);

                if (message.equalsIgnoreCase("bye")) break;

                DatagramPacket receivePacket =
                        new DatagramPacket(receiveData, receiveData.length);
                clientSocket.receive(receivePacket);

                String serverReply =
                        new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Server: " + serverReply);
                if (serverReply.equalsIgnoreCase("bye")) break;
            }
            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}