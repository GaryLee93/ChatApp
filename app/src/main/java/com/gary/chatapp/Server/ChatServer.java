package com.gary.chatapp.Server;

import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer 
{
    private static List<ClientHandler> clients = new ArrayList<ClientHandler>();
    public static void main(String[] args) throws IOException
    {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server started, Waiting for clients...");
        while(true)
        {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket);

            ClientHandler clientThread = new ClientHandler(clientSocket, clients);
            clients.add(clientThread);
            new Thread(clientThread).start();
        }
    }
}

class ClientHandler implements Runnable
{
    private Socket clienSocket;
    private List<ClientHandler> clients;
    private PrintWriter out;
    private BufferedReader in;

    public ClientHandler(Socket socket, List<ClientHandler> clients) throws IOException
    {
        this.clienSocket = socket;
        this.clients = clients;
        this.out = new PrintWriter(clienSocket.getOutputStream(), true);
        this.in = new BufferedReader(new InputStreamReader(clienSocket.getInputStream()));
    }

    public void run()
    {
        try
        {
            String inputLine;
            while((inputLine = in.readLine()) != null)
            {
                for(ClientHandler ch: clients)
                {
                    ch.out.println(inputLine);
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("An error occured: " + e.getMessage());
        }
        finally
        {
            try
            {
                in.close();
                out.close();
                clienSocket.close();
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        }
    }   
}
