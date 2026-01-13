import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws NoSuchAlgorithmException {

        Scanner sn = new Scanner(System.in);
        System.out.println("Crea una contraseña: ");
        String texto = sn.nextLine();

        MessageDigest md = MessageDigest.getInstance("SHA-256");

        md.update(texto.getBytes());

        byte[] resumen = md.digest();

        String hex = HexFormat.of().formatHex(resumen);
        System.out.println("Usuario registrado. Inicie sesión para probar.");

        System.out.println("Introduce tu contraseña: ");
        String textoContrasena = sn.nextLine();

        md.update(textoContrasena.getBytes());

        byte[] resumenContrasena = md.digest();

        String hexContrasena = HexFormat.of().formatHex(resumenContrasena);

        if (Objects.equals(hex, hexContrasena)) {
            System.out.println("ACCESO CONCEDIDO");
        } else {
                System.out.println("ERROR: Credenciales inválidas.");
            }
        }
    }
