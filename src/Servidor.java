
import java.net.*;
import java.io.*;

public class Servidor {
    public static void main(String[] args) throws Exception {
        ServerSocket servidor = new ServerSocket(12346);
        System.out.println("Servidor aguardando 4 clientes...");

        // Conectar Cliente A
        Socket clienteA = servidor.accept();
        System.out.println("Cliente A conectado!");
        BufferedReader inA = new BufferedReader(new InputStreamReader(clienteA.getInputStream()));
        PrintWriter outA = new PrintWriter(clienteA.getOutputStream(), true);

        // Conectar Cliente B
        Socket clienteB = servidor.accept();
        System.out.println("Cliente B conectado!");
        BufferedReader inB = new BufferedReader(new InputStreamReader(clienteB.getInputStream()));
        PrintWriter outB = new PrintWriter(clienteB.getOutputStream(), true);

        // Conectar Cliente C
        Socket clienteC = servidor.accept();
        System.out.println("Cliente C conectado!");
        BufferedReader inC = new BufferedReader(new InputStreamReader(clienteC.getInputStream()));
        PrintWriter outC = new PrintWriter(clienteC.getOutputStream(), true);

        // Conectar Cliente D
        Socket clienteD = servidor.accept();
        System.out.println("Cliente D conectado!");
        BufferedReader inD = new BufferedReader(new InputStreamReader(clienteD.getInputStream()));
        PrintWriter outD = new PrintWriter(clienteD.getOutputStream(), true);

        String numA, numB, numC, numD;
        numA = inA.readLine();
        numB = inB.readLine();
        numC = inC.readLine();
        numD = inD.readLine();

        // Comparar e mandar resultado
        if (numA.equals ("Tesoura") && numB.equals ("Papel")) {
            outA.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numA.equals ("Papel") && numB.equals ("Pedra")) {
            outA.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numA.equals ("Pedra") && numB.equals ("Tesoura")) {
            outA.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Tesoura") && numA.equals ("Papel")) {
            outB.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Papel") && numA.equals ("Pedra")) {
            outB.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Pedra") && numA.equals ("Tesoura")) {
            outB.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Tesoura") && numA.equals ("Tesoura")) {
            outA.println("Empate!");
            outB.println("Empate!");

        } else if (numB.equals ("Papel") && numA.equals ("Papel")) {
            outA.println("Empate!");
            outB.println("Empate!");
        } else {
            outA.println("Empate!");
            outB.println("Empate!");

        }

        if (numC.equals ("Tesoura") && numD.equals ("Papel")) {
            outC.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numC.equals ("Papel") && numD.equals ("Pedra")) {
            outC.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numC.equals ("Pedra") && numD.equals ("Tesoura")) {
            outC.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Tesoura") && numC.equals ("Papel")) {
            outD.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Papel") && numC.equals ("Pedra")) {
            outD.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Pedra") && numC.equals ("Tesoura")) {
            outD.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Tesoura") && numC.equals ("Tesoura")) {
            outC.println("Empate!");
            outD.println("Empate!");

        } else if (numD.equals ("Papel") && numC.equals ("Papel")) {
            outC.println("Empate!");
            outD.println("Empate!");
        } else {
            outC.println("Empate!");
            outD.println("Empate!");

        }

        // Comparar e mandar resultado
        if (numA.equals ("Tesoura") && numC.equals ("Papel")) {
            outA.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numA.equals ("Papel") && numC.equals ("Pedra")) {
            outA.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numA.equals ("Pedra") && numC.equals ("Tesoura")) {
            outA.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numC.equals ("Tesoura") && numA.equals ("Papel")) {
            outC.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numC.equals ("Papel") && numA.equals ("Pedra")) {
            outC.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numC.equals ("Pedra") && numA.equals ("Tesoura")) {
            outC.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Tesoura") && numA.equals ("Tesoura")) {
            outA.println("Empate!");
            outB.println("Empate!");

        } else if (numC.equals ("Papel") && numA.equals ("Papel")) {
            outA.println("Empate!");
            outC.println("Empate!");
        } else {
            outA.println("Empate!");
            outB.println("Empate!");

        }

        if (numB.equals ("Tesoura") && numD.equals ("Papel")) {
            outB.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Papel") && numD.equals ("Pedra")) {
            outB.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Pedra") && numD.equals ("Tesoura")) {
            outB.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Tesoura") && numB.equals ("Papel")) {
            outD.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Papel") && numB.equals ("Pedra")) {
            outD.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Pedra") && numB.equals ("Tesoura")) {
            outD.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Tesoura") && numB.equals ("Tesoura")) {
            outB.println("Empate!");
            outD.println("Empate!");

        } else if (numD.equals ("Papel") && numB.equals ("Papel")) {
            outB.println("Empate!");
            outD.println("Empate!");
        } else {
            outB.println("Empate!");
            outD.println("Empate!");

        }

        // Comparar e mandar resultado
        if (numC.equals ("Tesoura") && numB.equals ("Papel")) {
            outC.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numC.equals ("Papel") && numB.equals ("Pedra")) {
            outC.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numC.equals ("Pedra") && numB.equals ("Tesoura")) {
            outC.println("Parabéns, você ganhou!");
            outB.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Tesoura") && numC.equals ("Papel")) {
            outB.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Papel") && numC.equals ("Pedra")) {
            outB.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Pedra") && numC.equals ("Tesoura")) {
            outB.println("Parabéns, você ganhou!");
            outC.println("Infelizmente você perdeu!");

        } else if (numB.equals ("Tesoura") && numC.equals ("Tesoura")) {
            outC.println("Empate!");
            outB.println("Empate!");

        } else if (numB.equals ("Papel") && numC.equals ("Papel")) {
            outC.println("Empate!");
            outB.println("Empate!");
        } else {
            outC.println("Empate!");
            outB.println("Empate!");

        }

        if (numA.equals ("Tesoura") && numD.equals ("Papel")) {
            outA.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numA.equals ("Papel") && numD.equals ("Pedra")) {
            outA.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numA.equals ("Pedra") && numD.equals ("Tesoura")) {
            outA.println("Parabéns, você ganhou!");
            outD.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Tesoura") && numA.equals ("Papel")) {
            outD.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Papel") && numA.equals ("Pedra")) {
            outD.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Pedra") && numA.equals ("Tesoura")) {
            outD.println("Parabéns, você ganhou!");
            outA.println("Infelizmente você perdeu!");

        } else if (numD.equals ("Tesoura") && numA.equals ("Tesoura")) {
            outA.println("Empate!");
            outD.println("Empate!");

        } else if (numD.equals ("Papel") && numA.equals ("Papel")) {
            outA.println("Empate!");
            outD.println("Empate!");
        } else {
            outA.println("Empate!");
            outD.println("Empate!");

        }

        // Fechar conexões
        clienteA.close();
        clienteB.close();
        clienteC.close();
        clienteD.close();
        servidor.close();
        }
    }