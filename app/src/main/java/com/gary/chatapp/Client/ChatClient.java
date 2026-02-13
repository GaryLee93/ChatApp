package com.gary.chatapp.Client;

import java.net.*;
import java.io.*;

public class ChatClient 
{
    private Socket socket;
    private BufferedReader inputConsole = null;
    private PrintWriter out;
    private BufferedReader in;

    public ChatClient(String address, int port)
    {
        try
        {
            socket = new Socket(address, port);
            System.out.println("Connect to the chat server");

            inputConsole = new BufferedReader(new InputStreamReader(System.in));
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
            String line = "";
            while(! line.equals("exit"))
            {
                line = inputConsole.readLine();
                out.println(line);
                System.out.println(in.readLine());
            }

            socket.close();
            out.close();
            in.close();
        }
        catch(UnknownHostException u)
        {
            System.out.println("Host unkonwn: " + u.getMessage());
        }
        catch(IOException e)
        {
            System.out.println("Unpexected error: " + e.getMessage());
        }

    }

    public static void main(String[] args)
    {
        ChatClient client = new ChatClient("127.0.0.1", 5000);
    }
}
