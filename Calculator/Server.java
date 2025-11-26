package Calculator;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(9877);
        byte[] recv = new byte[1024];

        while (true) {
            DatagramPacket packet =
                    new DatagramPacket(recv, recv.length);
            socket.receive(packet);
            String data =
                    new String(packet.getData(), 0, packet.getLength());

            String[] parts = data.split(" ");
            String op = parts[0];
            double num = Double.parseDouble(parts[1]);
            double res;

            switch (op) {
                case "sin": res = Math.sin(Math.toRadians(num)); break;
                case "cos": res = Math.cos(Math.toRadians(num)); break;
                case "tan": res = Math.tan(Math.toRadians(num)); break;
                default: res = Double.NaN;
            }

            String out = "Result: " + res;
            byte[] send = out.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(send, send.length,
                            packet.getAddress(), packet.getPort());
            socket.send(sendPacket);
        }
    }
}