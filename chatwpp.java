import java.awt.Robot;
import java.awt.event.KeyEvent;

public class chatwpp {
    public static void main(String[] args) {
        try {
            System.out.println("Pon el chat del wpp de la persona... Tienes 10 segundos.");
            
            // Espera inicial de 10 segundos
            Thread.sleep(10000); 

            Robot robot = new Robot();
            String mensaje = "Bombardeo cabron";

            // Bucle que se repite 20 veces
            for (int i = 0; i < 20; i++) {
                
                // Escribe el mensaje letra por letra
                for (char c : mensaje.toCharArray()) {
                    int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
                    if (keyCode != KeyEvent.VK_UNDEFINED) {
                        robot.keyPress(keyCode);
                        robot.keyRelease(keyCode);
                    }
                }

                // Presiona la tecla ENTER para enviar
                robot.keyPress(KeyEvent.VK_ENTER);
                robot.keyRelease(KeyEvent.VK_ENTER);

                // Espera de medio segundo (500 milisegundos) entre mensajes
                Thread.sleep(500); 
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
