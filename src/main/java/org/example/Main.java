package org.example;

public class Main {
    public static void main(String[] args) {

        NewsChannel channel = new NewsChannel();

        NewsSubscriber s1 = new NewsSubscriber("Jhonathan");
        NewsSubscriber s2 = new NewsSubscriber("Maria");
        NewsSubscriber s3 = new NewsSubscriber("Carlos");

        channel.addObserver(s1);
        channel.addObserver(s2);
        channel.addObserver(s3);

        channel.publishNews("Cyberpunk 2078 anunciado!");

        channel.removeObserver(s2);

        channel.publishNews("Novo evento de tecnologia amanhã!");
    }
}