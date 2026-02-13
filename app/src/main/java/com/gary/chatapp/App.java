package com.gary.chatapp;

import java.io.IOException;

import com.gary.chatapp.Client.*;
import com.gary.chatapp.Server.*;


public class App 
{
    public static void main(String[] args) throws IOException
    {
        if(args.length != 1)
        {
            System.out.println("參數數量需為1(Server/Client)");
        }
        else if(args[0].equals("Server"))
        {
            System.out.println("正在啟動伺服器...");
            ChatServer.main(null);
        }
        else if(args[0].equals("Client"))
        {
            System.out.println("正在啟動客戶端...");
            ChatClient.main(null);
        }
        else 
        {
            System.out.println("未知的模式");
        }
    }
}