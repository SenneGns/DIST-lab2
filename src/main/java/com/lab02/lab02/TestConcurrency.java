package com.lab02.lab02;

import java.net.HttpURLConnection;
import java.net.URL;

public class TestConcurrency {

    public static void main(String[] args) {

        Runnable withdrawTask = () -> {
            try {
                URL url = new URL("http://localhost:8080/account/1/withdraw?amount=600");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");

                int responseCode = connection.getResponseCode();
                System.out.println(Thread.currentThread().getName() +
                        " finished with response code: " + responseCode);

            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        Thread t1 = new Thread(withdrawTask);
        Thread t2 = new Thread(withdrawTask);

        t1.start();
        t2.start();
    }
}