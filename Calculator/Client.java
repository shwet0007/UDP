package Calculator;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter operator (sin/cos/tan): ");
            String op = sc.next();
            System.out.print("Enter number: ");
            double num = sc.nextDouble();

            String msg = op + " " + num;
            byte[] send = msg.getBytes();

            DatagramPacket packet =
                    new DatagramPacket(send, send.length, ip, 9877);
            socket.send(packet);

            byte[] recv = new byte[1024];
            DatagramPacket receivePacket =
                    new DatagramPacket(recv, recv.length);
            socket.receive(receivePacket);

            System.out.println(new String(receivePacket.getData(),
                    0, receivePacket.getLength()));

            System.out.print("Continue? (yes/no): ");
            if (!sc.next().equalsIgnoreCase("yes")) break;
        }
        socket.close();
    }
}